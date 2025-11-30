package model;

public class CartDisplay {

    private String packageName;
    private int price;
    private int quantity;
    private int total;

    public CartDisplay(String packageName, int price, int quantity) {
        this.packageName = packageName;
        this.price = price;
        this.quantity = quantity;
        this.total = price * quantity;  // Calculated once
    }

    // Getters and setters

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
        this.total = this.price * this.quantity;  // Recalculate total
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.total = this.price * this.quantity;  // Recalculate total
    }

    public int getTotal() {
        return total;
    }
}
