import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;

public class CreateAccountFrame extends JFrame
        implements ActionListener {

    JLabel l1,l2,l3;

    JTextField t1,t2,t3;

    JButton save;

    public CreateAccountFrame() {

       setTitle("Create Account");

getContentPane().setBackground(
        new java.awt.Color(230,240,255));



        setLayout(null);

        l1 = new JLabel("Account No");
        l2 = new JLabel("Customer Name");
        l3 = new JLabel("Balance");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();




t1.setFont(
        new Font("Arial",
                Font.PLAIN,
                14));

t2.setFont(
        new Font("Arial",
                Font.PLAIN,
                14));

t3.setFont(
        new Font("Arial",
                Font.PLAIN,
                14));












        save = new JButton("Save");


        l1.setFont(
        new Font("Arial",
                Font.BOLD,
                14));

l2.setFont(
        new Font("Arial",
                Font.BOLD,
                14));

                l3.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                14));





save.setFont(
        new Font("Arial",
                Font.BOLD,
                14));



        l1.setBounds(50,50,100,30);
        t1.setBounds(180,50,150,30);

        l2.setBounds(50,100,100,30);
        t2.setBounds(180,100,150,30);

        l3.setBounds(50,150,100,30);
        t3.setBounds(180,150,150,30);

        save.setBounds(120,220,100,30);

        add(l1);
        add(l2);
        add(l3);

        add(t1);
        add(t2);
        add(t3);

        add(save);

        save.addActionListener(this);

        setSize(450,350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            int accNo =
                    Integer.parseInt(t1.getText());

if(accNo <= 0)
{
    JOptionPane.showMessageDialog(this,
            "Invalid Account Number");
    return;
}




            String name =
        t2.getText();

if(name.trim().isEmpty())
{
    JOptionPane.showMessageDialog(this,
            "Enter Customer Name");
    return;
}

double balance =
        Double.parseDouble(t3.getText());

if(balance < 0)
{
    JOptionPane.showMessageDialog(this,
            "Balance Cannot Be Negative");
    return;
}

            Account acc =
                    new Account(accNo,name,balance);

            if(BankData.bank.searchAccount(accNo)!=null)
           {
               JOptionPane.showMessageDialog(this,
                   "Account Already Exists");
               return;
           }

            BankData.bank.createAccount(acc);

            FileManager.saveAccounts(
        BankData.bank.getAccounts());

            JOptionPane.showMessageDialog(this,
                    "Account Created");

            dispose();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input");

        }

    }
}