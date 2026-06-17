import javax.swing.*;
import java.io.*;

public class TransactionHistoryFrame
        extends JFrame {

    JTextArea area;

    public TransactionHistoryFrame() {

        setTitle("Transaction History");

        area = new JTextArea();

        area.setEditable(false);

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "transactions.txt"));

            String line;

            while((line =
                    br.readLine()) != null) {

                area.append(line + "\n");
            }

            br.close();
        }
        catch(Exception e) {

            area.setText(
                    "No Transactions Found");
        }

        add(
                new JScrollPane(area));

        setSize(500,400);

        setLocationRelativeTo(null);

        setVisible(true);
    }
}