public class bike extends vehicle{
    public bike(String brand, int year){
        super(brand, year);
    }

    @Override
    void start() {
        System.out.println(getBrand() + " Starting engine keyless");
    }

    @Override
    void stop() {
        System.out.println(getBrand() + " stopping engine");
    }

    @Override
    double calculateTax() {
        return price * 0.08;
    }
}
