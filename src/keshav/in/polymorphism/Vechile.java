package keshav.in.polymorphism;

public  abstract class Vechile {

       private int noOftyres;
       Vechile(){
           this.noOftyres = 0;
       }
       Vechile(int noOftyres){
           this.noOftyres=noOftyres;
       }
       public int getNoOftyres(){
           return this.noOftyres;
       }
       public  void start(){
           System.out.println("vechile is starting");
       }
}
