package keshav.in.polymorphism;

public class PassBy {
    public static void main(String[] args) {
        int x=5;
        int y= 6;
         int sum= add(x,y);
        System.out.printf("%d  %d %d  ");
    }
    public static int add(int a, int b){
        a=99;
        a+=b;
        return a;
    }
}
