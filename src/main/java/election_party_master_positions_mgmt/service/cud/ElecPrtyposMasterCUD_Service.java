package election_party_master_positions_mgmt.service.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;
import election_party_master_positions_mgmt.model.master.ElecPrtyposMaster;
import election_party_master_positions_mgmt.model.repo.cud.ElecPrtyposMasterCUD_Repo;

@Service("electionPrtyposMasterCUDServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecPrtyposMasterCUD_Service implements I_ElecPrtyposMasterCUD_Service {
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecPrtyposMasterService.class);

	@Autowired
	private ElecPrtyposMasterCUD_Repo electionPrtyposMasterCUDRepo;

	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<ElecPrtyposMaster_DTO> newPartyPosition(ElecPrtyposMaster_DTO cDTO) {
		CompletableFuture<ElecPrtyposMaster_DTO> future = CompletableFuture.supplyAsync(() -> {
			ElecPrtyposMaster_DTO eDTO = null;
			
			if (!electionPrtyposMasterCUDRepo.existsById(cDTO.getElecPosSeqNo())) 
			{
				ElecPrtyposMaster electionPrtyposMaster = electionPrtyposMasterCUDRepo.save(this.setElecPrtyposMaster(cDTO));
				eDTO = getElecPrtyposMaster_DTO(electionPrtyposMaster);
			}
			return eDTO;
		}, asyncExecutor);

		return future;
	}

	public CompletableFuture<Void> updPartyPosition(ElecPrtyposMaster_DTO eDTO) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			ElecPrtyposMaster elecMaster = null;
			if (electionPrtyposMasterCUDRepo.existsById(eDTO.getElecPosSeqNo())) 
			{
				elecMaster = this.setElecPrtyposMaster(eDTO);				
				elecMaster.setElecPosSeqNo(eDTO.getElecPosSeqNo()); 
				electionPrtyposMasterCUDRepo.save(elecMaster);
			}
			return;
			},asyncExecutor);
		
		return future;
	}
	
	public CompletableFuture<Void> delPartyPositionById(Long id) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			if(electionPrtyposMasterCUDRepo.existsById(id))
			{
				electionPrtyposMasterCUDRepo.deleteById(id);
			}
			return;
		},asyncExecutor);		
		return future;
	
	}

	public CompletableFuture<Void> delAllPartyPositions() 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			electionPrtyposMasterCUDRepo.deleteAll();
			return;
		},asyncExecutor);		
		return future;
	
	}

	public CompletableFuture<Void> delSelectPartyPositions(CopyOnWriteArrayList<Long> electionSeqNos) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			electionPrtyposMasterCUDRepo.deleteAllById(electionSeqNos);
			return;
		},asyncExecutor);		
		return future;
	}

	private synchronized ElecPrtyposMaster_DTO getElecPrtyposMaster_DTO(ElecPrtyposMaster cMaster) {
		ElecPrtyposMaster_DTO cDTO = null;
		cDTO = new ElecPrtyposMaster_DTO();
		cDTO.setElecPartySeqNo(cMaster.getElecPartySeqNo());
		cDTO.setElecPosSeqNo(cMaster.getElecPosSeqNo());
		cDTO.setPositionSeqNo(cMaster.getPositionSeqNo());
		return cDTO;
	}

	private synchronized ElecPrtyposMaster setElecPrtyposMaster(ElecPrtyposMaster_DTO cDTO) {
		ElecPrtyposMaster cMaster = new ElecPrtyposMaster();
		cMaster.setElecPartySeqNo(cDTO.getElecPartySeqNo());		
		cMaster.setPositionSeqNo(cDTO.getPositionSeqNo());
		return cMaster;
	}

}