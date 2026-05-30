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
        return "Товар[артикул=" + id + ", название=" + name +
                ", цена=" + price + ", категория=" + category + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Product product = (Product) obj;

        if (id != product.id) return false;
        if (!Objects.equals(category, product.category)) return false;

        return true;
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
        return "Заказ[клиент=" + customer + ", корзина=" +
                Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Order order = (Order) obj;

        if (!Objects.equals(customer, order.customer)) return false;

        if (basket == null && order.basket == null) return true;
        if (basket == null || order.basket == null) return false;

        if (basket.length != order.basket.length) return false;

        for (int i = 0; i < basket.length; i++) {
            Product p1 = basket[i];
            Product p2 = order.basket[i];

            if (p1 == null && p2 == null) continue;
            if (p1 == null || p2 == null) return false;
            if (!p1.equals(p2)) return false;
        }

        return true;
    }
}
public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Ноутбук", 50000, "Электроника");
        Product p2 = new Product(2, "Мышь", 1000, "Электроника");
        Product p3 = new Product(1, "Смартфон", 30000, "Телефоны");
        Product p4 = new Product(1, "Планшет", 25000, "Электроника");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        System.out.println("\nСравнение товаров:");
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        System.out.println("p1.equals(p3): " + p1.equals(p3));
        System.out.println("p1.equals(p4): " + p1.equals(p4));
        System.out.println("p4.equals(p1): " + p4.equals(p1));

        Product[] basket1 = {p1, p2};
        Product[] basket2 = {p1, p2};
        Product[] basket3 = {p1, p4};
        Product[] basket4 = {p2, p1};

        Order o1 = new Order("Иван", basket1);
        Order o2 = new Order("Иван", basket2);
        Order o3 = new Order("Иван", basket3);
        Order o4 = new Order("Петр", basket1);
        Order o5 = new Order("Иван", basket4);

        System.out.println("\n" + o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println(o4);
        System.out.println(o5);

        System.out.println("\nСравнение заказов:");
        System.out.println("o1.equals(o2): " + o1.equals(o2));
        System.out.println("o1.equals(o3): " + o1.equals(o3));
        System.out.println("o1.equals(o4): " + o1.equals(o4));
        System.out.println("o1.equals(o5): " + o1.equals(o5));
    }
}