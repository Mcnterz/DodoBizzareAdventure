package model;

public class HolidayPackage {

	private String pId, pName, pDesc, pDest; 
	private int pPrice;
	
	public HolidayPackage(String pId, String pName, String pDesc, String pDest, int pPrice) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pDesc = pDesc;
		this.pDest = pDest;
		this.pPrice = pPrice;
	}

	public String getPId() {
		return pId;
	}

	public void setPId(String pId) {
		this.pId = pId;
	}

	public String getPName() {
		return pName;
	}

	public void setPName(String pName) {
		this.pName = pName;
	}

	public String getPDesc() {
		return pDesc;
	}

	public void setPDesc(String pDesc) {
		this.pDesc = pDesc;
	}

	public String getPDest() {
		return pDest;
	}

	public void setPDest(String pDest) {
		this.pDest = pDest;
	}

	public int getPPrice() {
		return pPrice;
	}

	public void setPPrice(int pPrice) {
		this.pPrice = pPrice;
	}
	
	
	
	

}
