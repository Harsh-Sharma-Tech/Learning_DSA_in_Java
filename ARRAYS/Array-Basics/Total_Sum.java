import java.util.Scanner;
public class Total_Sum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many elements: ");
        int arr_size = sc.nextInt();
        int[] arr = new int[arr_size];
        for(int i = 0; i<arr_size; i++)
        {
            System.out.printf("Enter the element %d: ",i+1);
            arr[i] = sc.nextInt();
        }
        int total = 0;
        for(int x: arr)
        {
            total += x;
        }
        System.out.printf("Sum of all the elements in the array is: %d",total);
        sc.close();
    }   
    }

