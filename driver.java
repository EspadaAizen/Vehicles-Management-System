public class driver {
    private String name;
    private vehicle vehicle;

    public driver(String name, vehicle vehicle){
        this.name = name;
        this.vehicle = vehicle;
    }
    void drive(){
        System.out.println(name + " is driving a " + vehicle.getYear() +" "+ vehicle.getBrand());
        vehicle.start();
        vehicle.stop();
    }
}
