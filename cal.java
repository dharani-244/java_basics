import java.util.Scanner;

public class cal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("1.add");
        System.out.println("2.subtraction");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        System.out.println("enter choice");
        int c=sc.nextInt();
        switch(c){
            case 1:
              System.out.println(a+b);
              break;
            case 2:
                System.out.println(a-b);
                break;
            case 3:
                System.out.println(a*b);
                break;
            case 4:
                System.out.println(a/b);
                break;
                default:
                    System.out.println("invalid number");
                    break;
        }
    }
    
}
