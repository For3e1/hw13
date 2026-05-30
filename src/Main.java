import java.util.Arrays;
import java.util.Objects;

class Product {
    private int id;
    private String name;
    private int price;
    private String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price + ", category='" + category + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return id == product.id &&
                price == product.price &&
                Objects.equals(name, product.name) &&
                Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, category);
    }
}

class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Order{customer='" + customer + "', basket=" + Arrays.toString(basket) + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Order order = (Order) obj;

        if (!Objects.equals(customer, order.customer)) return false;

        return Arrays.equals(basket, order.basket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, Arrays.hashCode(basket));
    }
}

public class Main {
    public static void main(String[] args) {
        // Создаем товары
        Product product1 = new Product(1, "Laptop", 50000, "Electronics");
        Product product2 = new Product(2, "Mouse", 1000, "Electronics");
        Product product3 = new Product(3, "Keyboard", 2000, "Electronics");

        // Создаем корзины
        Product[] basket1 = {product1, product2};
        Product[] basket2 = {product1, product2};
        Product[] basket3 = {product1, product3};
        Product[] basket4 = {product2, product1}; // тот же состав, но другой порядок

        // Создаем заказы
        Order order1 = new Order("Alice", basket1);
        Order order2 = new Order("Alice", basket2);
        Order order3 = new Order("Bob", basket1);
        Order order4 = new Order("Alice", basket3);
        Order order5 = new Order("Alice", basket4);

        // Тестирование toString()
        System.out.println("=== Тестирование toString() ===");
        System.out.println("Order 1: " + order1);
        System.out.println("Order 2: " + order2);
        System.out.println("Order 3: " + order3);
        System.out.println("Order 4: " + order4);
        System.out.println("Order 5: " + order5);

        // Тестирование equals()
        System.out.println("\n=== Тестирование equals() ===");
        System.out.println("order1.equals(order2): " + order1.equals(order2) + " (должно быть true)");
        System.out.println("order1.equals(order3): " + order1.equals(order3) + " (должно быть false)");
        System.out.println("order1.equals(order4): " + order1.equals(order4) + " (должно быть false)");
        System.out.println("order1.equals(order5): " + order1.equals(order5) + " (должно быть false - разный порядок товаров)");
        System.out.println("order1.equals(order1): " + order1.equals(order1) + " (должно быть true)");

        // Дополнительные тесты
        System.out.println("\n=== Дополнительные тесты ===");
        System.out.println("order1.equals(null): " + order1.equals(null) + " (должно быть false)");

        Order order6 = new Order("Alice", new Product[]{product1, product2});
        System.out.println("order1.equals(order6): " + order1.equals(order6) + " (должно быть true)");
    }
}