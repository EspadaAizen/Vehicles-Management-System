public class car extends vehicle{
    public car (String brand, int year){
        super(brand, year);
    }
    @Override
    void start(){
        System.out.println(getBrand() + " Starting engine keyless");
    }
    void stop(){
        System.out.println(getBrand() + " Stopping engine");
    }

    @Override
    double calculateTax() {
        return price * 0.12;
    }
}
