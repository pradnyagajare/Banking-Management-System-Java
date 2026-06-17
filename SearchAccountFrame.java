import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class SearchAccountFrame extends JFrame
        implements ActionListener {

    JLabel l1;
    JTextField t1;
    JButton search;

    public SearchAccountFrame() {

        setTitle("Search Account");

        getContentPane().setBackground(
                new java.awt.Color(230,240,255));

        setLayout(null);

        l1 = new JLabel("Account Number");

        t1 = new JTextField();

        search = new JButton("Search");

        l1.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        t1.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        14));

        search.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        l1.setBounds(40,50,150,30);
        t1.setBounds(180,50,150,30);

        search.setBounds(120,130,120,35);

        add(l1);
        add(t1);
        add(search);

        search.addActionListener(this);

        setSize(400,250);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accNo =
                    Integer.parseInt(t1.getText());

            Account acc =
                    BankData.bank.searchAccount(accNo);

            if(acc != null) {

                JOptionPane.showMessageDialog(
                        this,

                        "Account Found\n\n" +

                        "Account No : "
                                + acc.getAccountNo()

                                + "\nName : "
                                + acc.getName()

                                + "\nBalance : "
                                + acc.getBalance()
                );
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Account Not Found");
            }

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input");
        }
    }
}