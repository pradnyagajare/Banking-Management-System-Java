import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Color;

public class ViewAccountsFrame extends JFrame {

    JTable table;

    public ViewAccountsFrame() {

        setTitle("All Accounts");

        getContentPane().setBackground(
                new Color(230,240,255));

        String columns[] = {
                "Account No",
                "Customer Name",
                "Balance"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns,0);

        for(Account acc :
                BankData.bank.getAccounts()) {

            Object row[] = {

                    acc.getAccountNo(),
                    acc.getName(),
                    acc.getBalance()
            };

            model.addRow(row);
        }

        table = new JTable(model);

table.setRowHeight(25);

table.setFont(
        new Font(
                "Arial",
                Font.PLAIN,
                14));

table.getTableHeader().setFont(
        new Font(
                "Arial",
                Font.BOLD,
                14));




        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        table.setRowHeight(25);

        table.getTableHeader().setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));

        JScrollPane sp =
                new JScrollPane(table);

        add(sp);

        setSize(600,350);

        setLocationRelativeTo(null);

        setVisible(true);
    }
}