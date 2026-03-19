package XuatSac;

import XuatSac.XuatSac2.OrderService;
import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.factory.KioskFactory;
import XuatSac.XuatSac2.factory.SalesChannelFactory;
import XuatSac.XuatSac2.model.Order;
import XuatSac.XuatSac2.model.Product;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.payment.PaymentMethod;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    static SalesChannelFactory factory;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Chọn kênh bán");
            System.out.println("2. Thêm sản phẩm");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem danh sách đơn");
            System.out.println("5. Tổng doanh thu");
            System.out.println("6. Tổng doanh thu");
            System.out.println("7. Thoát");

            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    chooseChannel();
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    createOrder();
                    break;
                case 4:
                    showOrders();
                    break;
                case 5:
                    totalRevenue();
                    break;
                case 6:
                    OrderService.registerFactory(4, new KioskFactory());
                    break;
                case 7:
                    System.out.println("Thoát chương trình...");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    static void chooseChannel() {

        System.out.println("\nChọn kênh bán:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. Store POS");

        System.out.print("Chọn: ");
        int channel = sc.nextInt();
        sc.nextLine();

        factory = OrderService.createFactory(channel);

        switch (channel) {
            case 1:
                System.out.println("Đã chọn Website");
                break;
            case 2:
                System.out.println("Đã chọn Mobile App");
                break;
            case 3:
                System.out.println("Đã chọn Store POS");
                break;
            default:
                System.out.println("Kênh không hợp lệ!");
                factory = null;
        }
    }

    static void addProduct() {

        System.out.print("Mã sản phẩm: ");
        String id = sc.nextLine();

        System.out.print("Tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Giá: ");
        double price = sc.nextDouble();
        sc.nextLine();

        products.add(new Product(id, name, price));

        System.out.println("Đã thêm sản phẩm thành công!");
    }

    static void createOrder() {

        if (factory == null) {
            System.out.println("Vui lòng chọn kênh bán trước!");
            return;
        }

        if (products.isEmpty()) {
            System.out.println("Chưa có sản phẩm!");
            return;
        }

        Order order = new Order("ORD" + (orders.size() + 1));

        while (true) {
            System.out.println("\n--- Chọn sản phẩm ---");

            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                System.out.println(i + ". " + p.getName() + " - " + p.getPrice());
            }

            System.out.print("Chọn sản phẩm (index): ");
            int index = sc.nextInt();

            if (index < 0 || index >= products.size()) {
                System.out.println("Sản phẩm không hợp lệ!");
                continue;
            }

            Product p = products.get(index);

            System.out.print("Số lượng: ");
            int quantity = sc.nextInt();

            order.addProduct(p, quantity);

            System.out.print("Thêm sản phẩm khác? (y/n): ");
            sc.nextLine();
            String cont = sc.nextLine();

            if (!cont.equalsIgnoreCase("y")) break;
        }

        orders.add(order);

        DiscountStrategy discount = factory.createDiscount();
        PaymentMethod payment = factory.createPayment();
        NotificationService notification = factory.createNotification();

        double original = order.getTotalAmount();
        double finalTotal = discount.disscount(original);

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.println("Mã đơn: " + order.getOrderId());
        System.out.println("Tổng tiền ban đầu: " + original);
        System.out.println("Sau giảm giá: " + finalTotal);

        System.out.println("\n--- Thanh toán ---");
        payment.payment(finalTotal);

        System.out.println("\n--- Gửi thông báo ---");
        notification.sendMessage(order.getOrderId());

        System.out.println("Tạo đơn hàng thành công!");
    }

    static void showOrders() {

        if (orders.isEmpty()) {
            System.out.println("Chưa có đơn hàng!");
            return;
        }

        System.out.println("\n===== DANH SÁCH ĐƠN =====");

        for (Order o : orders) {
            System.out.println(o.getOrderId() + " - " + o.getTotalAmount());
        }
    }

    static void totalRevenue() {

        double sum = 0;

        for (Order o : orders) {
            sum += o.getTotalAmount();
        }

        System.out.println("\n💰 Tổng doanh thu: " + sum);
    }
}
