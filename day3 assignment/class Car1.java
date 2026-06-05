class Car {
    String brand;
    double price;
    static String company = "ABC Motors";

    Car(String b, double p) {
        brand = b;
        price = p;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 800000);
        Car c2 = new Car("Honda", 900000);
        Car c3 = new Car("Hyundai", 750000);

        c1.display();
        c2.display();
        c3.display();
    }
}