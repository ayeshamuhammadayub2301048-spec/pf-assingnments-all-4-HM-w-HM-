
import java.io.File;
import java.util.Scanner;

class pf_assingnment_hashmap2
{
    public static void main(String[] args)
    {
        File f1 = new File("c:\\temp\\SalesEVESession.txt");

        double totalE011 = 0;
        double totalE012 = 0;
        double totalE013 = 0;
        double totalE014 = 0;

        try
        {
            Scanner inp = new Scanner(f1);

            inp.nextLine();

            while (inp.hasNextLine())
            {
                String dl = inp.nextLine();

                String[] parts = dl.split("\t");

                String repID = parts[5];
                double price = Double.parseDouble(parts[2]);
                double qty = Double.parseDouble(parts[3]);

                double amount = price * qty;

                if (repID.equals("E011"))
                {
                    totalE011 = totalE011 + amount;
                }
                else if (repID.equals("E012"))
                {
                    totalE012 = totalE012 + amount;
                }
                else if (repID.equals("E013"))
                {
                    totalE013 = totalE013 + amount;
                }
                else if (repID.equals("E014"))
                {
                    totalE014 = totalE014 + amount;
                }
            }

            System.out.println("E011 Total = " + totalE011);
            System.out.println("E012 Total = " + totalE012);
            System.out.println("E013 Total = " + totalE013);
            System.out.println("E014 Total = " + totalE014);
        }
        catch (Exception e)
        {
            System.out.println("Error");
        }
    }
}