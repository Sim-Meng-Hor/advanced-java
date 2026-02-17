package OOP.Polymorphism;

public class Main {
    public static void main(String[] args) {
        ServiceImpl service = new ServiceImpl();
        service.get();
        ServiceImpl2 serviceImpl2 = new ServiceImpl2();
        serviceImpl2.get();
    }
}
