package election_party_master_positions_mgmt.model.master;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

/**
 * The persistent class for the ELEC_PRTYPOS_MASTER database table.
 * 
 */
@Entity
@Table(name = "ELEC_PRTYPOS_MASTER")
public class ElecPrtyposMaster implements Serializable 
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6113013397091994486L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PARTYPOS_SEQUENCE")
	@SequenceGenerator(name = "PARTYPOS_SEQUENCE", sequenceName = "PARTYPOS_SEQUENCE", allocationSize = 1)
	@Column(name = "ELECTION_POS_SEQ_NO")
	private Long elecPosSeqNo;

	@Column(name = "POSITION_SEQ_NO")
	private Long positionSeqNo;

	@Column(name = "ELECTION_PARTY_SEQ_NO")
	private Long elecPartySeqNo;

	public Long getElecPosSeqNo() {
		return elecPosSeqNo;
	}

	public void setElecPosSeqNo(Long elecPosSeqNo) {
		this.elecPosSeqNo = elecPosSeqNo;
	}

	public Long getPositionSeqNo() {
		return positionSeqNo;
	}

	public void setPositionSeqNo(Long positionSeqNo) {
		this.positionSeqNo = positionSeqNo;
	}

	public Long getElecPartySeqNo() {
		return elecPartySeqNo;
	}

	public void setElecPartySeqNo(Long elecPartySeqNo) {
		this.elecPartySeqNo = elecPartySeqNo;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((elecPosSeqNo == null) ? 0 : elecPosSeqNo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ElecPrtyposMaster other = (ElecPrtyposMaster) obj;
		if (elecPosSeqNo == null) {
			if (other.elecPosSeqNo != null)
				return false;
		} else if (!elecPosSeqNo.equals(other.elecPosSeqNo))
			return false;
		return true;
	}

	public ElecPrtyposMaster(Long elecPosSeqNo, Long positionSeqNo, Long elecPartySeqNo) {
		super();
		this.elecPosSeqNo = elecPosSeqNo;
		this.positionSeqNo = positionSeqNo;
		this.elecPartySeqNo = elecPartySeqNo;
	}

	public ElecPrtyposMaster() {
		super();
	}

}