public class truck extends vehicle{
    public truck(String brand, int year){
        super(brand, year);
    }

    @Override
    void start() {
        System.out.println(getBrand() + " has started engine");
    }

    @Override
    void stop() {
        System.out.println(getBrand() + " has stopped engine");
    }
    double calculateTax(){
        return price * 0.13;
    }
}
