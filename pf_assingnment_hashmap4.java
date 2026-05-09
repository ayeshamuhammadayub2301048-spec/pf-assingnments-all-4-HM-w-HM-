
import java.io.File;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

class pf_assingnment_hashmap4
{
    public static void main(String[] args)
    {
        File f1 = new File("c:\\temp\\SalesEVESession.txt");

        HashMap<String, Double> hm = new HashMap<>();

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

                if (hm.containsKey(repID))
                {
                    double oldAmount = hm.get(repID);

                    amount = amount + oldAmount;

                    hm.put(repID, amount);
                }
                else
                {
                    hm.put(repID, amount);
                }
            }

            for (Map.Entry<String, Double> me : hm.entrySet())
            {
                System.out.println(me.getKey() + " = " + me.getValue());
            }
        }
        catch (Exception e)
        {
            System.out.println("Error");
        }
    }
}
