import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;

public class DashboardFrame extends JFrame implements ActionListener {

    JButton btnCreate;
    JButton btnDeposit;
    JButton btnWithdraw;
    JButton btnSearch;
    JButton btnView;
    JButton btnTransfer;
    JButton btnHistory;
    JButton btnDelete;
    JButton btnExit;

    JLabel title;
    JLabel totalAccounts;

    public DashboardFrame() {

        setTitle("Bank Dashboard");

        getContentPane().setBackground(
                new Color(220,235,255));

        setLayout(null);

        title = new JLabel(
                "BANK MANAGEMENT SYSTEM");

        title.setBounds(
                20,
                10,
                350,
                35);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20));

        add(title);

        totalAccounts = new JLabel(
                "Total Accounts : "
                        + BankData.bank.getAccounts().size());

        totalAccounts.setBounds(
                20,
                45,
                250,
                20);

        totalAccounts.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12));

        add(totalAccounts);

        btnCreate = new JButton("Create Account");
        btnDeposit = new JButton("Deposit Money");
        btnWithdraw = new JButton("Withdraw Money");
        btnSearch = new JButton("Search Account");
        btnView = new JButton("View Accounts");
        btnTransfer = new JButton("Transfer Money");
        btnHistory = new JButton("Transaction History");
        btnDelete = new JButton("Delete Account");
        btnExit = new JButton("Exit");

        Font buttonFont =
                new Font(
                        "Arial",
                        Font.BOLD,
                        14);

        btnCreate.setFont(buttonFont);
        btnDeposit.setFont(buttonFont);
        btnWithdraw.setFont(buttonFont);
        btnSearch.setFont(buttonFont);
        btnView.setFont(buttonFont);
        btnTransfer.setFont(buttonFont);
        btnHistory.setFont(buttonFont);
        btnDelete.setFont(buttonFont);
        btnExit.setFont(buttonFont);

        btnCreate.setBounds(90,80,200,35);
        btnDeposit.setBounds(90,130,200,35);
        btnWithdraw.setBounds(90,180,200,35);
        btnSearch.setBounds(90,230,200,35);
        btnView.setBounds(90,280,200,35);
        btnTransfer.setBounds(90,330,200,35);
        btnHistory.setBounds(90,380,200,35);
        btnDelete.setBounds(90,430,200,35);
        btnExit.setBounds(90,480,200,35);

        add(btnCreate);
        add(btnDeposit);
        add(btnWithdraw);
        add(btnSearch);
        add(btnView);
        add(btnTransfer);
        add(btnHistory);
        add(btnDelete);
        add(btnExit);

        btnCreate.addActionListener(this);
        btnDeposit.addActionListener(this);
        btnWithdraw.addActionListener(this);
        btnSearch.addActionListener(this);
        btnView.addActionListener(this);
        btnTransfer.addActionListener(this);
        btnHistory.addActionListener(this);
        btnDelete.addActionListener(this);
        btnExit.addActionListener(this);

        setSize(400,600);

        setLocationRelativeTo(null);

        setVisible(true);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==btnCreate) {
            new CreateAccountFrame();
        }

        if(e.getSource()==btnDeposit) {
            new DepositFrame();
        }

        if(e.getSource()==btnWithdraw) {
            new WithdrawFrame();
        }

        if(e.getSource()==btnSearch) {
            new SearchAccountFrame();
        }

        if(e.getSource()==btnView) {
            new ViewAccountsFrame();
        }

        if(e.getSource()==btnTransfer) {
            new TransferFrame();
        }

        if(e.getSource()==btnHistory) {
            new TransactionHistoryFrame();
        }

        if(e.getSource()==btnDelete) {
            new DeleteAccountFrame();
        }

        if(e.getSource()==btnExit) {
            System.exit(0);
        }
    }
}