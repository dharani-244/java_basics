import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int arr[] = new int[10];

        System.out.println("Enter 10 Elements:");

        for(int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements:");

        for(int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    
}
