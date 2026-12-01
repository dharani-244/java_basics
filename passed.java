import java.util.Scanner;

public class passed {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=35){
            System.out.println("passed");
            return;
        }
        System.out.println("fail");
    }
    
}
