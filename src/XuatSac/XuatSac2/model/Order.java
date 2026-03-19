package XuatSac.XuatSac2.model;

import java.util.HashMap;
import java.util.Map;

public class Order {
    private String orderId;

    private Map<Product, Integer> products;
    private double totalAmount;

    public Order(String orderId) {
        this.orderId = orderId;
        this.products = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        products.put(product, quantity);
    }

    public String getOrderId() { return orderId; }
    public Map<Product, Integer> getProducts() { return products; }
    public double getTotalAmount() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            total += product.getPrice() * quantity;
        }
        return total;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount; }


    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", productList=" + products +
                ", totalAmount=" + totalAmount +
                '}';
    }
}

