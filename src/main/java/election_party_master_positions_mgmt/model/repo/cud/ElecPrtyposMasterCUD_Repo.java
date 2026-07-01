package election_party_master_positions_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import election_party_master_positions_mgmt.model.master.ElecPrtyposMaster;

@Repository("elecPrtyposMasterCUDRepo")
public interface ElecPrtyposMasterCUD_Repo extends JpaRepository<ElecPrtyposMaster, Long> 
{}