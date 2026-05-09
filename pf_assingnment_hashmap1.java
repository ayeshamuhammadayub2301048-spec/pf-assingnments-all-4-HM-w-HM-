
import java.io.File;
import java.util.Scanner;

class pf_assingnment_hashmap1
{
    public static void main(String[] args)
    {
        File f1 = new File("c:\\temp\\SalesEVESession.txt");

        double totalA = 0;
        double totalB = 0;
        double totalC = 0;
        double totalD = 0;

        try
        {
            Scanner inp = new Scanner(f1);

            inp.nextLine();

            while (inp.hasNextLine())
            {
                String dl = inp.nextLine();

                String[] parts = dl.split("\t");

                String product = parts[1];
                double price = Double.parseDouble(parts[2]);
                double qty = Double.parseDouble(parts[3]);

                double amount = price * qty;

                if (product.equals("Product A"))
                {
                    totalA = totalA + amount;
                }
                else if (product.equals("Product B"))
                {
                    totalB = totalB + amount;
                }
                else if (product.equals("Product C"))
                {
                    totalC = totalC + amount;
                }
                else if (product.equals("Product D"))
                {
                    totalD = totalD + amount;
                }
            }

            System.out.println("Product A Total = " + totalA);
            System.out.println("Product B Total = " + totalB);
            System.out.println("Product C Total = " + totalC);
            System.out.println("Product D Total = " + totalD);
        }
        catch (Exception e)
        {
            System.out.println("Error");
        }
    }
}