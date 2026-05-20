package keshav.in.polymorphism;

public class TestTransport {
    public static void main(String[] args) {
        Car c =new Car();
       // Vechile v =new Vechile();
       // Vechile vCar=new Car();
        Plane p =new Plane();
        castTest(c);
        //c.start();
        //p.start();
    }
    public static void castTest(Vechile veh){
        veh.start();


    }
}
