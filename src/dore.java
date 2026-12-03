public class dore{
    String name;
    int rate;
    dore(String name,int rate){
        this.name = name;
        this.rate = rate;
    }
    public void anime(){
        System.out.println(name+" "+"character");
    }
    public int rt(){
        return rate*10;
    }
}