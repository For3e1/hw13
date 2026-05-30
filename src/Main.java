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
        Product p1 = new Product(1, "Laptop", 50000, "Electronics");
        Product p2 = new Product(2, "Mouse", 1000, "Electronics");

        // Создаем корзины
        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p1};

        // Создаем заказы
        Order order1 = new Order("Alice", basket1);
        Order order2 = new Order("Alice", basket2);
        Order order3 = new Order("Bob", basket1);
        Order order4 = new Order("Alice", basket3);

        // Тестируем toString()
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);

        // Тестируем equals()
        System.out.println(order1.equals(order2));  // true
        System.out.println(order1.equals(order3));  // false
        System.out.println(order1.equals(order4));  // false
    }
}