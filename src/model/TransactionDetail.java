package model;

public class TransactionDetail {

	private String tId, pId; 
	private int qty;
	
	public TransactionDetail(String tId, String pId, int qty) {
		super();
		this.tId = tId;
		this.pId = pId;
		this.qty = qty;
	}
	public String gettId() {
		return tId;
	}
	public void settId(String tId) {
		this.tId = tId;
	}
	public String getpId() {
		return pId;
	}
	public void setpId(String pId) {
		this.pId = pId;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	} 
	
	

}
