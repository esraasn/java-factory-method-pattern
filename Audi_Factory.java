public class Audi_Factory extends Car_Factory{
    
    @Override
    public void createCar(){
        getCarList().add(new AudiA4(190));
        getCarList().add(new AudiA42(230));
    }
    
}