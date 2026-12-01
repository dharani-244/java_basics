import java.util.Scanner;
public class productBill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.clothes");
        System.out.println("2.cosmatics");
        System.out.println("3.grocery");

        System.out.println("enter choice :");
        int c=sc.nextInt();
        System.out.println("enter amount");
        double amt=sc.nextDouble();
         double total;
         switch (c) {
            case 1:
                total=amt-(amt*0.10);
                System.out.println(total);
                break;
            case 2:
                total=amt-(amt*0.05);
                System.out.println("toal ;"+total);
         break;
         case 3:
            total=amt-(amt*0.50);
                System.out.println(total);
            default:
                System.out.println("invalid");
                break;
         }
    }
    
}
