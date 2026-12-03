public class dore{
    String name;
    int rate;
    dore(String Dname,int Drate){
        name = Dname;
        rate = Drate;
    }
    public void anime(){
        System.out.println(name+" "+"character");
    }
    public int rt(){
        return rate*10;
    }
}