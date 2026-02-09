
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.net.URL;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JButton login, signUp, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login() {
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        // Logo
        URL imageUrl = getClass().getResource("icons/logo.jpg");
        if (imageUrl != null) {
            ImageIcon i1 = new ImageIcon(imageUrl);
            Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            JLabel label = new JLabel(new ImageIcon(i2));
            label.setBounds(250, 10, 100, 100);
            add(label);
        }

        JLabel heading = new JLabel("Welcome to ATM");
        heading.setFont(new Font("Georgia", Font.BOLD, 30));
        heading.setForeground(new Color(10, 30, 80)); // Dark Blue
        heading.setBounds(180, 100, 400, 40);
        add(heading);

        JLabel cardno = new JLabel("Card No.");
        cardno.setFont(new Font("Georgia", Font.PLAIN, 20));
        cardno.setBounds(100, 170, 150, 25);
        add(cardno);

        cardTextField = new JTextField();
        cardTextField.setFont(new Font("Georgia", Font.PLAIN, 18));
        cardTextField.setBounds(220, 170, 250, 30);
        add(cardTextField);

        JLabel pin = new JLabel("PIN");
        pin.setFont(new Font("Georgia", Font.PLAIN, 20));
        pin.setBounds(100, 220, 150, 25);
        add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setFont(new Font("Georgia", Font.PLAIN, 18));
        pinTextField.setBounds(220, 220, 250, 30);
        add(pinTextField);

        login = new JButton("SIGN IN");
        login.setBounds(220, 280, 250, 35);
        login.setBackground(new Color(10, 30, 80)); // Dark Blue
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Georgia", Font.BOLD, 16));
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(220, 330, 250, 35);
        clear.setBackground(new Color(10, 30, 80));
        clear.setForeground(Color.WHITE);
        clear.setFont(new Font("Georgia", Font.BOLD, 16));
        clear.addActionListener(this);
        add(clear);

        signUp = new JButton("SIGN UP");
        signUp.setBounds(220, 380, 250, 35);
        signUp.setBackground(new Color(230, 184, 0)); // Gold
        signUp.setForeground(Color.BLACK);
        signUp.setFont(new Font("Georgia", Font.BOLD, 16));
        signUp.addActionListener(this);
        add(signUp);

        getContentPane().setBackground(new Color(250, 250, 240)); // Light beige
        setSize(600, 500);
        setLocation(400, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        } else if (ae.getSource() == login) {
            String cardNumber = cardTextField.getText();
            String pinNumber = new String(pinTextField.getPassword());

            String query = "SELECT * FROM login WHERE card_number = '" + cardNumber + "' AND pin = '" + pinNumber + "'";
            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pinNumber).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        } else if (ae.getSource() == signUp) {
            setVisible(false);
            new SignUpOne().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}