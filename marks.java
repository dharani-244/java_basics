import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=100 && a<=90){
            System.out.println("A");
        }
        else if(a>=75 && a<=89){
            System.out.println("B");
        }
        else if(a>=60 && a>=74){
            System.out.println("C");
        }
        else if(a>=35 & a<=59){
            System.out.println("D");
        }
        else{
            System.out.println("Fail");
        }
    }
    
}
