package election_party_master_positions_mgmt.service.read;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;
import election_party_master_positions_mgmt.model.master.ElecPrtyposMaster;
import election_party_master_positions_mgmt.model.repo.read.ElecPrtyposMasterRead_Repo;

@Service("electionPrtyposMasterReadServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecPrtyposMasterRead_Service implements I_ElecPrtyposMasterRead_Service 
{
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecPrtyposMasterService.class);

	@Autowired
	private ElecPrtyposMasterRead_Repo electionPrtyposMasterReadRepo;
	
	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<ConcurrentHashMap<String, Object>> getAllPartyPositions(Pageable paging) 
	{
		CompletableFuture<ConcurrentHashMap<String, Object>> future = CompletableFuture.supplyAsync(() -> {
			Page<ElecPrtyposMaster> partypositions =  null;
			ConcurrentHashMap<String, Object> pageMap = new ConcurrentHashMap<String, Object>();
				partypositions =  electionPrtyposMasterReadRepo.getAllPartyPositions(paging);				
				pageMap.put("partypositions", partypositions.getContent());
				pageMap.put("currentPage", partypositions.getNumber());
				pageMap.put("totalItems", partypositions.getTotalElements());
				pageMap.put("totalPages", partypositions.getTotalPages());
			return pageMap;
		}, asyncExecutor);

		return future;
	}
	
	public CompletableFuture<ElecPrtyposMaster_DTO> getPartyPositionById(Long partypositionSeqNo) 
	{
		CompletableFuture<ElecPrtyposMaster_DTO> future = CompletableFuture.supplyAsync(() -> {
			ElecPrtyposMaster_DTO cDTO = new ElecPrtyposMaster_DTO();
			Optional<ElecPrtyposMaster> partypositionMaster = electionPrtyposMasterReadRepo.findById(partypositionSeqNo);

			if (partypositionMaster.isPresent()) 
			{
				cDTO = this.getElecPrtyposMaster_DTO(partypositionMaster.get());
			}
			return cDTO;
		}, asyncExecutor);
		return future;
	}
	
	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getFullPartyPositions() 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = CompletableFuture.supplyAsync(() -> 
		{
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPrtyposMaster_DTO>();
		CopyOnWriteArrayList<ElecPrtyposMaster> partyposMasters = (CopyOnWriteArrayList<ElecPrtyposMaster>) electionPrtyposMasterReadRepo.getAllPartyPositions();
		cDTOs = partyposMasters != null ? this.getElecPrtyposMasterDtos(partyposMasters) : null;
		return cDTOs;
		},asyncExecutor);		
		return future;
	}

	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getSelectPartyPositions(CopyOnWriteArrayList<Long> prtyPosSeqNos) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = CompletableFuture.supplyAsync(() -> 
		{
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPrtyposMaster_DTO>();
		CopyOnWriteArrayList<ElecPrtyposMaster> partyposMasters = (CopyOnWriteArrayList<ElecPrtyposMaster>) electionPrtyposMasterReadRepo.getSelectPartyPositions(prtyPosSeqNos);
		cDTOs = partyposMasters != null ? this.getElecPrtyposMasterDtos(partyposMasters) : null;
		return cDTOs;
		},asyncExecutor);		
		return future;
	}
	
	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getPartyPositionsByParty(Long partySeqNo)
	{
		CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> future = CompletableFuture.supplyAsync(() -> 
		{
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPrtyposMaster_DTO>();
		CopyOnWriteArrayList<ElecPrtyposMaster> partyposMasters = electionPrtyposMasterReadRepo.getPartyPositionsByParty(partySeqNo);
		cDTOs = partyposMasters != null ? this.getElecPrtyposMasterDtos(partyposMasters) : null;
		return cDTOs;
		},asyncExecutor);		
		return future;
	}
	
	private CopyOnWriteArrayList<ElecPrtyposMaster_DTO> getElecPrtyposMasterDtos(CopyOnWriteArrayList<ElecPrtyposMaster> cMasters) {
		ElecPrtyposMaster_DTO cDTO = null;
		CopyOnWriteArrayList<ElecPrtyposMaster_DTO> cDTOs = new CopyOnWriteArrayList<ElecPrtyposMaster_DTO>();

		for (int i = 0; i < cMasters.size(); i++) {
			cDTO = this.getElecPrtyposMaster_DTO(cMasters.get(i));
			cDTOs.add(cDTO);
		}
		return cDTOs;
	}

	private ElecPrtyposMaster_DTO getElecPrtyposMaster_DTO(ElecPrtyposMaster cMaster) {
		ElecPrtyposMaster_DTO cDTO = null;
		cDTO = new ElecPrtyposMaster_DTO();
		cDTO.setPositionSeqNo(cMaster.getPositionSeqNo());
		cDTO.setElecPartySeqNo(cMaster.getElecPartySeqNo());
		cDTO.setElecPosSeqNo(cMaster.getElecPosSeqNo());
		return cDTO;
	}


}