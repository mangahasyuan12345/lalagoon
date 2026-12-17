
package mypack;

public class cartitem {

    private String foodName;
    private double price;
    private int quantity;
    private String canteenName;
    private String studentId;
    private String sellerId;

    // Existing constructor
    public cartitem(String foodName, double price, int quantity,
                    String canteenName, String studentId) {

        this(foodName, price, quantity, canteenName, studentId, null);
    }

    // New constructor with seller ID
    public cartitem(String foodName, double price, int quantity,
                    String canteenName, String studentId, String sellerId) {

        this.foodName = foodName;
        this.price = price;
        this.quantity = quantity;
        this.canteenName = canteenName;
        this.studentId = studentId;
        this.sellerId = sellerId;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCanteenName() {
        return canteenName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }
}
