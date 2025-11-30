package model;

public class TransactionDisplay {

    private String tId;
    private String uId;
    private String pId;
    private int qty;

    public TransactionDisplay(String tId, String uId, String pId, int qty) {
        this.tId = tId;
        this.uId = uId;
        this.pId = pId;
        this.qty = qty;
    }

    // Getters and setters

    public String getTId() {
        return tId;
    }

    public void setTId(String tId) {
        this.tId = tId;
    }

    public String getUId() {
        return uId;
    }

    public void setUId(String uId) {
        this.uId = uId;
    }

    public String getPId() {
        return pId;
    }

    public void setPId(String pId) {
        this.pId = pId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
