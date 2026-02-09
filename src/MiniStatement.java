import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.*;

public class MiniStatement extends JFrame {

    String pinnumber;

    MiniStatement(String pinnumber) {
        this.pinnumber = pinnumber;

        setLayout(null);
        setTitle("Mini Statement");

        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 200);
        add(mini);

        JLabel bank = new JLabel("SGB Bank");
        bank.setBounds(150, 20, 100, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 300, 20);
        add(balance);

        // Fetch and display masked card number
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            while (rs.next()) {
                String cardNumber = rs.getString("card_number");
                String maskedCard = cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12);
                card.setText("Card Number: " + maskedCard);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fetch transactions, display last 6, and calculate balance
        try {
            Conn conn = new Conn();
            int bal = 0;
            java.util.List<String> transactions = new ArrayList<>();

            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                String transaction = date + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + type +
                        "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
                        "Rs " + amount;
                transactions.add(transaction);

                if (type.equalsIgnoreCase("Deposit")) {
                    bal += Integer.parseInt(amount);
                } else {
                    bal -= Integer.parseInt(amount);
                }
            }

            // Build mini statement from last 6 transactions
            StringBuilder statement = new StringBuilder("<html>");
            int start = Math.max(transactions.size() - 6, 0);
            for (int i = start; i < transactions.size(); i++) {
                statement.append(transactions.get(i)).append("<br><br>");
            }
            statement.append("</html>");

            mini.setText(statement.toString());
            balance.setText("Your current account balance is Rs " + bal);

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(400, 600);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement(""); // You can pass a real PIN here
    }
}
