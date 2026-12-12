import java.util.ArrayList;

public abstract class Car_Factory{
    
    private ArrayList<Car> carList = new ArrayList<Car>();
    
    public Car_Factory(){
        createCar();
    }
    public ArrayList<Car> getCarList(){
        return carList;
    }
    
    public void setCarList(ArrayList<Car> carList){
        this.carList = carList;
    }
    public abstract void createCar();
}