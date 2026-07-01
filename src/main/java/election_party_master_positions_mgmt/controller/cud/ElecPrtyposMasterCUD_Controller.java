package election_party_master_positions_mgmt.controller.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;
import election_party_master_positions_mgmt.service.cud.I_ElecPrtyposMasterCUD_Service;

@CrossOrigin
@RestController
@RequestMapping("/electionPrtyposMasterCUDMgmt")
public class ElecPrtyposMasterCUD_Controller 
{

	private static final Logger logger = LoggerFactory.getLogger(ElecPrtyposMasterCUD_Controller.class);

	@Autowired
	private I_ElecPrtyposMasterCUD_Service electionPrtyposMasterCUDServ;

	@PostMapping("/new")
	public ResponseEntity<ElecPrtyposMaster_DTO> newPosition(@RequestBody ElecPrtyposMaster_DTO elecPrtyposDTO) 
	{
		CompletableFuture<ElecPrtyposMaster_DTO> future = electionPrtyposMasterCUDServ.newPartyPosition(elecPrtyposDTO);
		ElecPrtyposMaster_DTO srvRequestDTO = null;		
		srvRequestDTO = future.join();		
		HttpHeaders httpHeaders = new HttpHeaders();
		return new ResponseEntity<>(srvRequestDTO, httpHeaders, HttpStatus.CREATED);
	}

	@PutMapping("/updPartyPosition")
	public void updPosition(@RequestBody ElecPrtyposMaster_DTO electionPartyDTO) 
	{
		CompletableFuture<Void> future = electionPrtyposMasterCUDServ.updPartyPosition(electionPartyDTO);				
		future.join();
	}
	
	@DeleteMapping("/delSelectPartyPositions")
	public void delSelectPartyPositions(@RequestBody CopyOnWriteArrayList<Long> cList) 
	{
		CompletableFuture<Void> future = electionPrtyposMasterCUDServ.delSelectPartyPositions(cList);
		future.join();
	}
	
	@DeleteMapping("/delPartyPositionById/{id}")
	public void delPartyPositionById(@PathVariable Long id) 
	{
		CompletableFuture<Void> future = electionPrtyposMasterCUDServ.delPartyPositionById(id);
		future.join();
	}


	@DeleteMapping("/delAllPartyPositions")
	public void deleteAllElecParties() 
	{
		CompletableFuture<Void> future = electionPrtyposMasterCUDServ.delAllPartyPositions();
		future.join();
	
	}

}