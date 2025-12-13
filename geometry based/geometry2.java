import java.util.*;
public class aa {
    public static void main(String[] args){
    Scanner sc =new Scanner (System.in);
    int a=sc .nextInt();
    int b=sc .nextInt();
    int c=sc .nextInt();
    int q=a*a+b*b;
    int w=c*c;
        if(q==w){
            System.out.print("Right Angle");
        }
        else{
            System.out.print("Not Rigth Angle");
        }
    }