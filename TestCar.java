public class TestCar {
    public static void main(String[] args) {
        Car_Factory factory = new Audi_Factory();
        System.out.println("Audi Factory");
        features_of_Cars(factory);

        System.out.println();

        factory = new BMW_Factory();
        System.out.println("BMW Factory");
        features_of_Cars(factory);
    }

    public static void features_of_Cars(Car_Factory factory) {
        for (Car car : factory.getCarList()) {
            System.out.println("-------------");
            System.out.println("Mark : " + car.getMark()
                    + "\nModel : " + car.getModel()
                    + "\nHorsePower : " + car.getHorsePower());
        }
    }
}