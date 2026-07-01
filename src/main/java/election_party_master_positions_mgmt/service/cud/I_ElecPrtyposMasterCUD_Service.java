package election_party_master_positions_mgmt.service.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

import election_party_master_positions_mgmt.model.dto.ElecPrtyposMaster_DTO;

public interface I_ElecPrtyposMasterCUD_Service 
{
	public CompletableFuture<ElecPrtyposMaster_DTO> newPartyPosition(ElecPrtyposMaster_DTO prtypositionDTO);
	public CompletableFuture<Void> updPartyPosition(ElecPrtyposMaster_DTO prtypositionDTO);	
	public CompletableFuture<Void> delAllPartyPositions();
	public CompletableFuture<Void> delPartyPositionById(Long id);
	public CompletableFuture<Void> delSelectPartyPositions(CopyOnWriteArrayList<Long> prtypositionSeqNos);
}