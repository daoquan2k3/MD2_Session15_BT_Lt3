package ss15;

import java.util.*;

public class ss15_lt3 {
    public static List<Product> products = new ArrayList<>();
    public static Map<String, Order> orders = new HashMap<>();
    public static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId() { return id; }
        public double getPrice() { return price; }
        public String getName() { return name; }

        @Override
        public String toString() {
            return String.format("ID: %d | Tên: %-10s | Giá: %.2f", id, name, price);
        }
    }

    public static class Order {
        private String orderId;
        private List<Product> products = new ArrayList<>();

        public Order(String orderId) { this.orderId = orderId; }

        public void addProduct(Product p) { products.add(p); }

        public double calculateTotal() {
            return products.stream().mapToDouble(Product::getPrice).sum();
        }

        public List<Product> getProducts() { return products; }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("================== MENU ===================");
                System.out.println("1. Thêm sản phẩm");
                System.out.println("2. Xóa sản phẩm");
                System.out.println("3. Hiển thị sản phẩm");
                System.out.println("4. Tạo đơn hàng");
                System.out.println("5. Thêm sản phẩm vào đơn hàng");
                System.out.println("6. Hiển thị đơn hàng");
                System.out.println("0. Thoát");
                System.out.println("============================================");
                System.out.println("Nhập lựa chọn: ");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 0: System.exit(0);
                    case 1: inputProduct(sc); break;
                    case 2: removeProduct(sc); break;
                    case 3: displayProducts(); break;
                    case 4: inputOrders(sc); break;
                    case 5: addProductsToOrder(sc); break;
                    case 6: displayOrders(sc); break;
                    default:
                        System.out.printf("Lựa chọn không hợp lệ");
                }
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void inputProduct(Scanner sc) {
        System.out.print("Nhập ID sản phẩm: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());

        products.add(new Product(id, name, price));
        System.out.println("Thêm sản phẩm thành công!");
    }

    public static void removeProduct(Scanner sc) {
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean removed = products.removeIf(p -> p.getId() == id);
        if (removed) {
            System.out.println("Đã xóa sản phẩm.");
        } else {
            System.out.println("Không tìm thấy sản phẩm với ID này.");
        }
    }

    public static void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
        products.forEach(System.out::println);
    }
    public static void inputOrders(Scanner sc) {
        System.out.print("Nhập mã đơn hàng mới (VD: HD01): ");
        String orderId = sc.nextLine();
        if (orders.containsKey(orderId)) {
            System.out.println("Mã đơn hàng này đã tồn tại!");
        } else {
            orders.put(orderId, new Order(orderId));
            System.out.println("Đã tạo đơn hàng " + orderId);
        }
    }

    public static void addProductsToOrder(Scanner sc) {
        System.out.print("Nhập mã đơn hàng: ");
        String orderId = sc.nextLine();
        Order order = orders.get(orderId);

        if (order == null) {
            System.out.println("Không tìm thấy đơn hàng!");
            return;
        }

        displayProducts();
        System.out.print("Nhập ID sản phẩm muốn thêm vào đơn hàng: ");
        int productId = Integer.parseInt(sc.nextLine());

        Product foundProduct = products.stream()
                .filter(p -> p.getId() == productId)
                .findFirst()
                .orElse(null);

        if (foundProduct != null) {
            order.addProduct(foundProduct);
            System.out.println("Đã thêm " + foundProduct.getName() + " vào đơn hàng " + orderId);
        } else {
            System.out.println("Sản phẩm không tồn tại trong hệ thống!");
        }
    }
    public static void displayOrders(Scanner sc) {
        System.out.print("Nhập mã đơn hàng cần xem: ");
        String orderId = sc.nextLine();
        Order order = orders.get(orderId);

        if (order == null) {
            System.out.println("Không tìm thấy đơn hàng!");
            return;
        }

        System.out.println("--- CHI TIẾT ĐƠN HÀNG: " + orderId + " ---");
        if (order.getProducts().isEmpty()) {
            System.out.println("Đơn hàng này chưa có sản phẩm nào.");
        } else {
            order.getProducts().forEach(System.out::println);
            System.out.println("--------------------------------------------");
            System.out.printf("TỔNG CỘNG: %.2f\n", order.calculateTotal());
        }
    }
}
