import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class DeleteAccountFrame extends JFrame
        implements ActionListener {

    JLabel l1;
    JTextField t1;
    JButton delete;

    public DeleteAccountFrame() {

        setTitle("Delete Account");

        getContentPane().setBackground(
                new java.awt.Color(230,240,255));

        setLayout(null);

        l1 = new JLabel("Account Number");

        t1 = new JTextField();

        delete = new JButton("Delete Account");

        l1.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        t1.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        14));

        delete.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        l1.setBounds(40,50,150,30);
        t1.setBounds(180,50,150,30);

        delete.setBounds(100,130,170,35);

        add(l1);
        add(t1);
        add(delete);

        delete.addActionListener(this);

        setSize(400,250);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accNo =
                    Integer.parseInt(
                            t1.getText());

            int choice =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Delete Account ?",
                            "Confirm",
                            JOptionPane.YES_NO_OPTION);

            if(choice ==
                    JOptionPane.YES_OPTION) {

                boolean status =
                        BankData.bank.deleteAccount(
                                accNo);

                if(status) {

                    FileManager.saveAccounts(
                            BankData.bank.getAccounts());

                    JOptionPane.showMessageDialog(
                            this,
                            "Account Deleted");

                    dispose();
                }
                else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Account Not Found");
                }
            }

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input");
        }
    }
}