import java.util.Scanner;
public class Multiplying_All_Elements
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements: ");
        int arr_size = sc.nextInt();
        int[] arr = new int[arr_size];
        for(int i = 0; i<arr_size; i++)
        {
            System.out.printf("Enter the element %d: ",i+1);
            arr[i] = sc.nextInt();
        }
        int multiplication = 1;
        for(int x: arr)
        {
            multiplication *= x;
        }
        System.out.printf("Multiplication of all the elements in the array is: %d",multiplication);
        sc.close();
    }   
    }

