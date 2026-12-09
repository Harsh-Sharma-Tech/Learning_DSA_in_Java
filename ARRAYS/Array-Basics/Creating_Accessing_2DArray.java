import java.util.Scanner;
public class Creating_Accessing_2DArray
{
    public static void main(String[] args)
    {
        // direct initialization
            int [][] matrix_1 = {
            {10,20},
            {30,40},
            {50,60}
        };
        for(int i = 0; i<matrix_1.length; i++)
        {
            System.out.print("[");
            for(int j = 0; j<matrix_1[i].length; j++)
            {
                if(j == matrix_1[i].length-1)
                {
                    System.out.printf("%d]",matrix_1[i][j]);
                    System.out.println();
                }
                else
                    System.out.printf("%d ",matrix_1[i][j]);
            }
        }   
        // declaring with size
        Scanner sc = new Scanner(System.in);
        int [][] matrix_2 = new int[3][2];
        for(int i = 0; i<3; i++)
        {
            for(int j = 0; j<2; j++)
            {
                System.out.printf("Enter element for row %d and column %d:",i+1,j+1);
                matrix_2[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i<matrix_2.length; i++)
        {
            System.out.print("[");
            for(int j = 0; j<matrix_2[i].length; j++)
            {
                if(j == matrix_2[i].length-1)
                {
                    System.out.printf("%d]",matrix_2[i][j]);
                    System.out.println();
                }
                else
                    System.out.printf("%d ",matrix_2[i][j]);
            }
        }   
    }
}
