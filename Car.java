public abstract class Car {
    private int horsePower;
    private String mark;
    private String model;
    
    public Car(int horsePower, String mark, String model) {
        
        this.horsePower = horsePower;
        this.mark = mark;
        this.model = model;
    }
    
    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }
    
    public int getHorsePower(){
        return horsePower;
    }
    
    public void setMark(String mark) {
        this.mark = mark;
    }
    
    public String getMark() {
     return mark;   
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public String getModel(){
        return model;
    }
        
} //end of Car