package election_party_master_positions_mgmt.model.dto;

import java.io.Serializable;

public class ElecPrtyposMaster_DTO implements Serializable 
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -29026508424699873L;
	private Long elecPosSeqNo;
	private Long positionSeqNo;
	private Long elecPartySeqNo;

	public Long getElecPosSeqNo() 
	{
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
	
	
	public ElecPrtyposMaster_DTO(Long elecPosSeqNo, Long positionSeqNo, Long elecPartySeqNo) {
		super();
		this.elecPosSeqNo = elecPosSeqNo;
		this.positionSeqNo = positionSeqNo;
		this.elecPartySeqNo = elecPartySeqNo;
	}

	public ElecPrtyposMaster_DTO() {
		super();
	}

}