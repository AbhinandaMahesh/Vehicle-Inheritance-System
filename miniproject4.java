class vehicle{
    String brand;
    final int wheels;

    vehicle(String brand, int wheels){
        this.brand = brand;
        this.wheels = wheels;
        System.out.println(" vehicle constructor called ");
    }

    void start(){
        System.out.println(" vehicle is starting ");
    }

    final void horn(){
        System.out.println(" beep beep ");
    }
}


class car extends vehicle{
    int seats;
    car(String brand, int wheels, int seats) {
        super(brand, 4);
        this.seats = seats;
        System.out.println("=======================================================");
        System.out.println(" Car constructor called..... ");
    }

    void start(){
        super.start();
        System.out.println(brand+" car with "+seats+" seats is starting... ");
    }
    
}

class bike extends vehicle{
    boolean hasgear;
    bike(String brand, boolean hasgear){
        super(brand, 2);
        this.hasgear = hasgear;
        System.out.println("=======================================================");
        System.out.println("bike constructor called....");
    }

    void start(){
        System.out.println(brand+" bike "+(hasgear ? " with gear " : " without gear "));
    }
}

final class truck extends vehicle{
    int loadcapacity;

    truck(String brand, int loadcapacity){
        super(brand, 6);
        this.loadcapacity = loadcapacity;
        System.out.println("=======================================================");
        System.out.println("truck constructor startes");
    }
    void start(){
        System.out.println(brand+ " truck carrying capacity: "+loadcapacity+" tons is starting.... ");
    }
}

public class miniproject4 {
    public static void main(String[] args) {
        System.out.println("=======================================================");


        car c1 = new car("BMW", 5, 4);
        c1.start();
        c1.horn();

        bike b1 = new bike("yamaha", true);
        b1.start();

        truck t1 = new truck("volvo", 1000);
        t1.start();

        System.out.println("\n--- dynamic method dispatch ---");

        vehicle ref;

        ref = c1;
        ref.start();

        System.out.println("=======================================================");

        ref = b1;
        ref.start();

        System.out.println("=======================================================");

        ref = t1;
        ref.start();

        System.out.println("=======================================================");
    }
}
