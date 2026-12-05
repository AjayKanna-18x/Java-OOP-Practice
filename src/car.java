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

    public void setmake(){
        this.make = make;
    }
    public void setmodel(){
        this.model = model;
    }
    public void setyear(){
        this.year = year;
    }



}
