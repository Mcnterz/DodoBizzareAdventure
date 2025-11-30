package model;

public class TransactionHeader {

	private String tId; 
	private String uId;
	
	public TransactionHeader(String tId, String uId) {
		super();
		this.tId = tId;
		this.uId = uId;
	}
	public String gettId() {
		return tId;
	}
	public void settId(String tId) {
		this.tId = tId;
	}
	public String getuId() {
		return uId;
	}
	public void setuId(String uId) {
		this.uId = uId;
	} 
	
	

}
