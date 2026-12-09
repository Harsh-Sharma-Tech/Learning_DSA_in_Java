import java.util.Scanner;
public class Creating_Accessing_Array
{
    public static void main(String[] args)
    {
        // direct initialization
        int[] arr = {10,20,30,40};
        for(int x: arr)// this is enhanced for loop
        {
            System.out.print(x+" ");
        }
        System.out.println();

        // declaration with size
        Scanner sc = new Scanner(System.in);
        int[] num = new int[5];
        int i = 0;
        while(i<num.length)
        {
            System.out.printf("Enter element number %d: ",i+1);
            num[i] = sc.nextInt();
            i++;
        }
        System.out.print("[");
        for(int x: num)
        {
            System.out.print(x+ " ");
        }
        System.out.print("]");
        sc.close();
    }
}