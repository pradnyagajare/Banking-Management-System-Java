import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveAccounts(ArrayList<Account> accounts) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter("accounts.txt"));

            for(Account acc : accounts) {

                bw.write(acc.toString());
                bw.newLine();
            }

            bw.close();

        } catch(Exception e) {

            System.out.println("Save Error");
        }
    }

    public static void loadAccounts() {

        try {

            File file = new File("accounts.txt");

            if(!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                int accNo =
                        Integer.parseInt(data[0]);

                String name =
                        data[1];

                double balance =
                        Double.parseDouble(data[2]);

                Account acc =
                        new Account(accNo,name,balance);

                BankData.bank.createAccount(acc);
            }

            br.close();

        } catch(Exception e) {

            System.out.println("Load Error");
        }
    }
}