package keshav.in.polymorphism;

public class overloding {

    overloding(){
        System.out.println("default");
    }
    overloding(String opp){
        System.out.println("string");
    }
    public int sum(int a, int b){
        return a+b;
    }
    public int sum(int a, int b,int c,int d){
        return a+b+c+d;
    }

    public static void main(String[] args) {
        overloding over =new overloding();
        int sum= over.sum(3,5);
        System.out.println(over.sum(5,sum));
        System.out.println(over.sum(4,5,6,7));
    }
}
