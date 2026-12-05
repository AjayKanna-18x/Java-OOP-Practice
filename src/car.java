public class car {
    private String make;
    private String model;
    private int year;

    car(String make,String model,int year){
        this.setmake(make);
        this.setmodel(model);
        this.setyear(year);
    }
    public String getMake(){
        return make;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }

    public void setmake(String make){
        this.make = make;
    }
    public void setmodel(String model){
        this.model = model;
    }
    public void setyear(int year){
        this.year = year;
    }



}
