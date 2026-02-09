import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amount;
    JPasswordField pinField;
    JButton withdraw, back;
    String pinnumber;

    Withdrawl(String pinnumber) {
        this.pinnumber = pinnumber;

        setLayout(null);

        // Load and set background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter amount you want to withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(170, 330, 320, 25);
        image.add(amount);

        // New label: Enter valid PIN
        JLabel pinLabel = new JLabel("Enter valid PIN:");
        pinLabel.setForeground(Color.WHITE);
        pinLabel.setFont(new Font("System", Font.BOLD, 16));
        pinLabel.setBounds(170, 360, 200, 20);
        image.add(pinLabel);

        // Password field for PIN entry
        pinField = new JPasswordField();
        pinField.setFont(new Font("Raleway", Font.BOLD, 22));
        pinField.setBounds(170, 390, 320, 25);
        image.add(pinField);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 480, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText().trim();
            String enteredPin = new String(pinField.getPassword()).trim();
            Date date = new Date();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
                return;
            }

            if (!enteredPin.equals(pinnumber)) {
                JOptionPane.showMessageDialog(null, "PIN is invalid");
                return;
            }

            try {
                Conn conn = new Conn();

                // 1. Calculate current balance
                String query = "SELECT * FROM bank WHERE pin = '" + pinnumber + "'";
                ResultSet rs = conn.s.executeQuery(query);

                int balance = 0;
                while (rs.next()) {
                    String type = rs.getString("type");
                    int amt = Integer.parseInt(rs.getString("amount"));

                    if (type.equals("Deposit")) {
                        balance += amt;
                    } else if (type.equals("Withdrawal")) {
                        balance -= amt;
                    }
                }

                int withdrawAmount = Integer.parseInt(number);

                // 2. Check for sufficient balance
                if (withdrawAmount > balance) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                } else {
                    // 3. Proceed with withdrawal
                    String query2 = "INSERT INTO bank VALUES('" + pinnumber + "','" + date + "','Withdrawal','" + number + "')";
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null, "Rs " + number + " withdrawn successfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdrawl(""); // example PIN
    }
}
