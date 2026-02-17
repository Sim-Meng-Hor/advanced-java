package OOP.Encapsulation;

public class Main {
    public static void main(String[] args) {
        Product product = new Product();
        product.setId(12);
        product.setName("Home");
        product.setPrice(1234.0);

        System.out.println(product);
    }
}
