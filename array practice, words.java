import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter height of array :");
        int n1 = scanner.nextInt();

        System.out.print("Enter width :");
        int n2 = scanner.nextInt();

        String[][] arr = new String[n1][n2];
        scanner.nextLine();

        for(int i = 0;i<n1;i++)
        {
            for(int j = 0;j<n2;j++)
            {
                System.out.print("Enter element ");
                String b = scanner.nextLine();
                arr[i][j] = b;
            }
            System.out.println();
        }

       for (String[] first : arr)
        {
            for(String second : first)
            {
                System.out.print(second + "   ");
           }
           System.out.println();
        }
    }
}
