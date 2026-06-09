import java.util.Scanner;

public class ComissionCalculator
{
    public static void main (String [ ] args)
    {
      Scanner put = new Scanner(System.in);
        System.out.print("Enter your sales: ");
        double  sales;
        sales = put.nextDouble();
        double comision;
        String res = "Your comision for a sale of: $ ";

        if (sales > 1000 && sales < 5000)
        {
            comision = sales * 0.10;
            System.out.printf(res + " %.2f es: $ %.2f", sales, comision);
        }
        else if (sales > 5000 && sales < 10000)
            {
                comision = sales *0.20;
                System.out.printf(res + " %.2f es: $ %.2f", sales, comision);
            }
        else if (sales > 10000)
                {
                    comision = sales *0.30;
                    System.out.printf(res + " %.2f es: $ %.2f", sales, comision);
                }
        else
        {
            System.out.println("No comision available");
        }

    }
}
