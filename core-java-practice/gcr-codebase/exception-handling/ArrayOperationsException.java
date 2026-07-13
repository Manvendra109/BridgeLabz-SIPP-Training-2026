import java.util.Scanner;

public class ArrayOperationsException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.print("Enter array size: ");
            int size = sc.nextInt();
            
            if (size <= 0) {
                throw new IllegalArgumentException("Array size must be positive");
            }
            
            int[] arr = new int[size];
            
            for (int i = 0; i < size; i++) {
                System.out.print("Enter element " + i + ": ");
                arr[i] = sc.nextInt();
            }
            
            System.out.print("Enter index to retrieve: ");
            int index = sc.nextInt();
            
            System.out.println("Value at index " + index + ": " + arr[index]);
        } catch (NullPointerException e) {
            System.out.println("Array is not initialized!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index!");
        }
        sc.close();
    }
}
