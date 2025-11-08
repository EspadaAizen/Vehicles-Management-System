public class Main {
    public static void main(String[] args){
        vehicle[] vehicles = {
                new car("Nissan",1998),
                new bike("BMW",2001),
                new truck("Tata", 1994)
        };
        for (vehicle v: vehicles){
            v.price = 500000;
            System.out.println(v.getClass().getSimpleName()+ " Tax "+ v.calculateTax());
        }

        vehicle car = new car("Nissan",1998);
        vehicle bike = new bike("BMW",2001);
        vehicle truck = new truck("Tata", 1994);

        driver d1 = new driver("MJ", car);
        driver d2 = new driver("MADDY",bike);
        driver d3 = new driver("Ichigo", truck);



        d1.drive();
        d2.drive();
        d3.drive();
    }
}
