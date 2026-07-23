class Car {
    public void wheel() {
        System.out.println("Have Four wheel");
    }
}

class BMW extends Car {
    public void price() {
        System.out.println("very expensive car");
    }

}

public class Inheritance {
    public static void main(String[] args) {
        BMW b = new BMW();
        b.wheel();
        b.price();
    }
}
