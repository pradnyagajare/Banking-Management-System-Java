import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class TransferFrame extends JFrame
        implements ActionListener {

    JLabel l1,l2,l3;

    JTextField t1,t2,t3;

    JButton transfer;

    public TransferFrame() {

        setTitle("Transfer Money");

        getContentPane().setBackground(
                new java.awt.Color(230,240,255));

        setLayout(null);

        l1 = new JLabel("From Account");
        l2 = new JLabel("To Account");
        l3 = new JLabel("Amount");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        transfer = new JButton("Transfer");

        Font f =
                new Font(
                        "Arial",
                        Font.BOLD,
                        14);

        l1.setFont(f);
        l2.setFont(f);
        l3.setFont(f);

        transfer.setFont(f);

        t1.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        t2.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        t3.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        l1.setBounds(40,50,120,30);
        t1.setBounds(180,50,150,30);

        l2.setBounds(40,100,120,30);
        t2.setBounds(180,100,150,30);

        l3.setBounds(40,150,120,30);
        t3.setBounds(180,150,150,30);

        transfer.setBounds(
                120,
                220,
                120,
                35);

        add(l1);
        add(l2);
        add(l3);

        add(t1);
        add(t2);
        add(t3);

        add(transfer);

        transfer.addActionListener(this);

        setSize(400,350);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int fromAcc =
                    Integer.parseInt(
                            t1.getText());

            int toAcc =
                    Integer.parseInt(
                            t2.getText());

            double amount =
                    Double.parseDouble(
                            t3.getText());

            if(amount <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Amount");

                return;
            }

            Account sender =
                    BankData.bank.searchAccount(
                            fromAcc);

            Account receiver =
                    BankData.bank.searchAccount(
                            toAcc);

            if(sender == null ||
                    receiver == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Account Not Found");

                return;
            }

            boolean status =
                    sender.withdraw(amount);

            if(status) {

                receiver.deposit(amount);


TransactionManager.addTransaction(

        "Transfer | From:"
                + fromAcc
                + " To:"
                + toAcc
                + " Amount:"
                + amount);



                FileManager.saveAccounts(
                        BankData.bank.getAccounts());

                JOptionPane.showMessageDialog(
                        this,
                        "Transfer Successful");

                dispose();
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Insufficient Balance");
            }

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input");
        }
    }
}