public abstract class vehicle {
    private String brand;
    private int year;
    double price;

    public vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }
    abstract void start();
    abstract void stop();
    abstract double calculateTax();

    public String getBrand(){
        return brand;
    }
    public int getYear(){
        return year;
    }
}
