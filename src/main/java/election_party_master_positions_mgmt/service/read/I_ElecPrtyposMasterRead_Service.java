package election_party_master_positions_mgmt.service.read;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Pageable;
import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;

public interface I_ElecPrtyposMasterRead_Service 
{
	public CompletableFuture<ConcurrentHashMap<String, Object>> getAllPartyPositions(Pageable paging);
	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getFullPartyPositions();
	public CompletableFuture<ElecPrtyposMaster_DTO> getPartyPositionById(Long partyPositionSeqNo);
	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getSelectPartyPositions(CopyOnWriteArrayList<Long> electionPrtyPosSeqNos);
	public CompletableFuture<CopyOnWriteArrayList<ElecPrtyposMaster_DTO>> getPartyPositionsByParty(Long partySeqNo);
}