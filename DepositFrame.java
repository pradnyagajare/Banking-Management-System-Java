import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class DepositFrame extends JFrame
        implements ActionListener {

    JLabel l1,l2;
    JTextField t1,t2;
    JButton deposit;

    public DepositFrame() {

        setTitle("Deposit Money");

        getContentPane().setBackground(
                new java.awt.Color(230,240,255));

        setLayout(null);

        l1 = new JLabel("Account No");
        l2 = new JLabel("Amount");

        t1 = new JTextField();
        t2 = new JTextField();

        deposit = new JButton("Deposit");

        l1.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        l2.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        t1.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        14));

        t2.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        14));

        deposit.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        l1.setBounds(50,50,100,30);
        t1.setBounds(170,50,150,30);

        l2.setBounds(50,100,100,30);
        t2.setBounds(170,100,150,30);

        deposit.setBounds(120,180,120,30);

        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(deposit);

        deposit.addActionListener(this);

        setSize(400,300);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accNo =
                    Integer.parseInt(t1.getText());

            double amount =
                    Double.parseDouble(t2.getText());

            if(amount <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Amount must be greater than 0");

                return;
            }

            Account acc =
                    BankData.bank.searchAccount(accNo);

            if(acc != null) {

                acc.deposit(amount);

                  TransactionManager.addTransaction(

        "Deposit | Acc:"
                + accNo
                + " | Amount:"
                + amount);


TransactionManager.addTransaction(

        "Withdraw | Acc:"
                + accNo
                + " | Amount:"
                + amount);


                JOptionPane.showMessageDialog(
                        this,
                        "Deposit Successful");

                FileManager.saveAccounts(
                        BankData.bank.getAccounts());

                dispose();
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Account Not Found");
            }

        }
        catch(Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    ex.toString());
        }
    }
}