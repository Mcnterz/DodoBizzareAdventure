package model;

public class Cart {

	private String uId; 
	private String pId; 
	private int qty;
	
	public Cart(String uId, String pId, int qty) {
		super();
		this.uId = uId;
		this.pId = pId;
		this.qty = qty;
	}
	public String getuId() {
		return uId;
	}
	public void setuId(String uId) {
		this.uId = uId;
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
