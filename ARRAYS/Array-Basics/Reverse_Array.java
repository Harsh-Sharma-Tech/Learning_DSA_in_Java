import java.util.Scanner;
public class Reverse_Array
{
    public int[] reverseArray(int[] array)
    {
        int start = 0;
        int end = array.length-1;
        int temp;
        while(start<end)
        {
            temp = array[start];
            array[start]=array[end];
            array[end]=temp;
            start++;
            end--;
        }
        return array;
    }
    public void displayArray(int[] array)
    {
        for(int x: array)
        {
            System.out.printf("%d ",x);
        }
    }
}
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i =0; i<size; i++)
        {
            System.out.printf("Enter the element %d: ",i+1);
            arr[i] = sc.nextInt();
        }
        Reverse_Array obj = new Reverse_Array();
        obj.displayArray(obj.reverseArray(arr));
    }   
}