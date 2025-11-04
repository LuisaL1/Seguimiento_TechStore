package entitites;

public class Order {
    private String orderId;
    private String productId;
    private int quantity;
    private String customerEmail;
    private String status;

    public Order(String orderId, String productId, int quantity, String customerEmail) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.customerEmail = customerEmail;
        this.status = "PENDIENTE";
    }

    public void confirm() {
        this.status = "CONFIRMADA";
    }

    public String getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public String getCustomerEmail() { return customerEmail; }
    public String getStatus() { return status; }
}
