package election_party_master_positions_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import election_party_master_positions_mgmt.model.master.ElecPrtyposMaster;

@Repository("elecPrtyposMasterReadRepo")
public interface ElecPrtyposMasterRead_Repo extends JpaRepository<ElecPrtyposMaster, Long> 
{
	@Query(value = "select * FROM ELEC_PRTYPOS_MASTER WHERE ELECTION_POS_SEQ_NO IN :eposSeqNos", nativeQuery = true)
	CopyOnWriteArrayList<ElecPrtyposMaster> getSelectPartyPositions(@Param("eposSeqNos") CopyOnWriteArrayList<Long> eposSeqNos);

	@Query(value = "select * FROM ELEC_PRTYPOS_MASTER WHERE ELECTION_PARTY_SEQ_NO = :partySeqNo", nativeQuery = true)
	CopyOnWriteArrayList<ElecPrtyposMaster> getPartyPositionsByParty(@Param("partySeqNo") Long partySeqNo);
	
	@Query(value = "select * FROM ELEC_PRTYPOS_MASTER order by ELECTION_POS_SEQ_NO", nativeQuery = true)
	CopyOnWriteArrayList<ElecPrtyposMaster> getAllPartyPositions();

	@Query(value = "select * FROM ELEC_PRTYPOS_MASTER order by ELECTION_POS_SEQ_NO",nativeQuery = true)
	Page<ElecPrtyposMaster> getAllPartyPositions(Pageable pageable);

	
}