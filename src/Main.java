public class Main {
    public static void main(String[] args) {
        // Тестирование Product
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

        // Тестирование Order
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