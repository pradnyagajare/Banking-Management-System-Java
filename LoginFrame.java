import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;

public class LoginFrame extends JFrame implements ActionListener {

    JLabel title, lblUser, lblPass;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    public LoginFrame() {

        setTitle("Bank Login");

        getContentPane().setBackground(
                new Color(220, 235, 255));

        setLayout(null);

        // Title
        title = new JLabel("BANK LOGIN");

        title.setBounds(
                100,
                15,
                250,
                40);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22));

        add(title);

        // Username Label
        lblUser = new JLabel("Username:");

        lblUser.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));

        lblUser.setBounds(
                50,
                80,
                100,
                30);

        // Username TextField
        txtUser = new JTextField();

        txtUser.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        txtUser.setBounds(
                150,
                80,
                170,
                30);

        // Password Label
        lblPass = new JLabel("Password:");

        lblPass.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));

        lblPass.setBounds(
                50,
                130,
                100,
                30);

        // Password Field
        txtPass = new JPasswordField();

        txtPass.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        txtPass.setBounds(
                150,
                130,
                170,
                30);

        // Login Button
        btnLogin = new JButton("Login");

        btnLogin.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));

        btnLogin.setBounds(
                130,
                200,
                120,
                35);

        btnLogin.addActionListener(this);

        add(lblUser);
        add(txtUser);
        add(lblPass);
        add(txtPass);
        add(btnLogin);

        setSize(420, 320);

        setLocationRelativeTo(null);

        setVisible(true);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        String username = txtUser.getText();

        String password =
                new String(
                        txtPass.getPassword());

        if (username.equals("admin")
                && password.equals("123")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful");

            new DashboardFrame();

            dispose();
        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password");
        }
    }
}