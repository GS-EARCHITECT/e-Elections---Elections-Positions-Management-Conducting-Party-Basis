package election_party_master_positions_mgmt.controller.read;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;
import election_party_master_positions_mgmt.service.read.I_ElecPrtyposMasterRead_Service;

@CrossOrigin
@RestController
@RequestMapping("/electionPositionPartyMasterReadMgmt")
public class ElecPrtyposMasterRead_Controller 
{

	private static final Logger logger = LoggerFactory.getLogger(ElecPrtyposMasterRead_Controller.class);

	@Autowired
	private I_ElecPrtyposMasterRead_Service electionPrtyposMasterReadServ;

	@GetMapping(value = "/getAllPartyPositions", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<Map<String, Object>> getAllPartyPositions(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title) 
	{
		Pageable paging = PageRequest.of(page, size);
		CompletableFuture<ConcurrentHashMap<String, Object>> future = electionPrtyposMasterReadServ.getAllPartyPositions(paging);
		ConcurrentHashMap<String, Object> pageMap = null;
	    
		try {
			pageMap = future.get();			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return new ResponseEntity<>(pageMap, HttpStatus.OK);
	}

	@GetMapping(value = "/getSelectPartyPositions", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getSelectPartyPositions(@RequestBody CopyOnWriteArrayList<Long> elecPartyPosSeqNos ) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = electionPrtyposMasterReadServ.getSelectPartyPositions(elecPartyPosSeqNos);
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> elecPrtyposMaster_DTOs = null;		
		elecPrtyposMaster_DTOs = future.join();
		return new ResponseEntity<>(elecPrtyposMaster_DTOs, HttpStatus.CREATED);
	}	

	@GetMapping(value = "/getPartyPositionsByParty/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getSelectPartyPositionsByParty(@PathVariable Long partySeqNo ) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = electionPrtyposMasterReadServ.getPartyPositionsByParty(partySeqNo);
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> elecPrtyposMaster_DTOs = null;		
		elecPrtyposMaster_DTOs = future.join();
		return new ResponseEntity<>(elecPrtyposMaster_DTOs, HttpStatus.CREATED);
	}	

	
	@GetMapping(value = "/getFullPartyPositions", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getFullPartyPositions() 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = electionPrtyposMasterReadServ.getFullPartyPositions();
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> elecPrtyposMaster_DTOs = null;		
		elecPrtyposMaster_DTOs = future.join();
		logger.info("list size is : "+elecPrtyposMaster_DTOs.size());
		return new ResponseEntity<>(elecPrtyposMaster_DTOs, HttpStatus.CREATED);
	}	

	
	
	@GetMapping(value = "/getPartyPositionById/{prtyposiSeqNo}", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<ElecPrtyposMaster_DTO> getPartyPositionById(@PathVariable Long prtyposiSeqNo ) 
	{
		CompletableFuture<ElecPrtyposMaster_DTO> future = electionPrtyposMasterReadServ.getPartyPositionById(prtyposiSeqNo);
		ElecPrtyposMaster_DTO prtyposiMaster_DTO = null;		
		prtyposiMaster_DTO = future.join();
		return new ResponseEntity<>(prtyposiMaster_DTO, HttpStatus.CREATED);
	}
	
}