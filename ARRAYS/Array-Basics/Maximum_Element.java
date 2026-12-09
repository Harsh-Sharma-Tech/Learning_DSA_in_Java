import java.util.Scanner;
public class Maximum_Element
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
        int index_max = 0;
        int max = arr[0];
        for(int j = 1; j<arr_size; j++)
        {
            if(arr[j]>max)
            {
                max = arr[j];
                index_max = j;
            }
        }
        System.out.printf("Maximum element in the given array is %d at index %d",max,index_max);
        sc.close();
    }  
}