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

    public String setmake(){
        this.make = make;
    }
    public String setmodel(){
        this.model = model;
    }
    public int setyear(){
        this.year = year;
    }



}
