import java.io.FileWriter;

public class TransactionManager {

    public static void addTransaction(
            String text) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "transactions.txt",
                            true);

            String date =
        java.time.LocalDateTime.now()
                .toString();

fw.write(date + " | " + text);
            fw.write("\n");

            fw.close();
        }
        catch(Exception e) {

            e.printStackTrace();
        }
    }
}