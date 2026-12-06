package Polymorshism;

public class Main{
    public static void main(String[] args){
//        dore Dor = new dore("doramon",100);
//        System.out.println(Dor.name+" "+Dor.rate);
//        Dor.anime();
//        System.out.println(Dor.rt());
//        box b1 = new box();
//        box b2 = new box();
//        b1.get(10.5,20.34);
//        b2.get(15.24,30.54);
//        System.out.println(b1.area(b1.len,b1.wid));
//        System.out.println(b2.area(b2.len,b2.wid));

        vehicle v;
        v = new car();
        v.start("BMW");
        v = new bike();
        v.start("Ronin");
        v = new flight();
        v.start("XMA7");
    }
}