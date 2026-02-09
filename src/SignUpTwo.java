import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpTwo extends JFrame implements ActionListener {

    JTextField panTextField, aadharTextField;
    JComboBox<String> religionCB, categoryCB, incomeCB, educationCB, occupationCB;
    JRadioButton syes, sno, eyes, eno;
    JButton next;
    String formno;

    public SignUpTwo(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        setLayout(null);
        getContentPane().setBackground(new Color(250, 250, 240));
        setSize(850, 800);
        setLocation(350, 10);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel formNo = new JLabel("APPLICATION FORM NO. : " + formno);
        formNo.setFont(new Font("Raleway", Font.BOLD, 38));
        formNo.setBounds(140, 20, 600, 40);
        add(formNo);

        JLabel additionalDetails = new JLabel("Page 2 : Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        JLabel religion = new JLabel("Religion : ");
        religion.setFont(new Font("Raleway", Font.BOLD, 20));
        religion.setBounds(100, 140, 100, 30);
        add(religion);

        String[] valReligion = {"Hindu", "Muslim", "Christian", "Sikh", "Other"};
        religionCB = new JComboBox<>(valReligion);
        religionCB.setBounds(300, 140, 400, 30);
        religionCB.setBackground(Color.WHITE);
        add(religionCB);

        JLabel category = new JLabel("Category : ");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(100, 190, 200, 30);
        add(category);

        String[] valCategory = {"General", "OBC", "SC", "ST", "BC", "Other"};
        categoryCB = new JComboBox<>(valCategory);
        categoryCB.setBounds(300, 190, 400, 30);
        categoryCB.setBackground(Color.WHITE);
        add(categoryCB);

        JLabel income = new JLabel("Income : ");
        income.setFont(new Font("Raleway", Font.BOLD, 20));
        income.setBounds(100, 240, 200, 30);
        add(income);

        String[] valIncome = {"Null", "< 2,00,000", "< 5,00,000", "< 8,00,000", "< 10,00,000", "Above 10,00,000"};
        incomeCB = new JComboBox<>(valIncome);
        incomeCB.setBounds(300, 240, 400, 30);
        incomeCB.setBackground(Color.WHITE);
        add(incomeCB);

        JLabel education = new JLabel("Educational");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 290, 200, 30);
        add(education);

        JLabel qualification = new JLabel("Qualification : ");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 315, 200, 30);
        add(qualification);

        String[] valEducational = {"Non-Graduation", "Graduate", "Post-Graduation", "Others"};
        educationCB = new JComboBox<>(valEducational);
        educationCB.setBounds(300, 315, 400, 30);
        educationCB.setBackground(Color.WHITE);
        add(educationCB);

        JLabel occupation = new JLabel("Occupation : ");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 390, 200, 30);
        add(occupation);

        String[] valOccupation = {"Salaried", "Self-Employed", "Business", "Others"};
        occupationCB = new JComboBox<>(valOccupation);
        occupationCB.setBounds(300, 390, 400, 30);
        occupationCB.setBackground(Color.WHITE);
        add(occupationCB);

        JLabel pan = new JLabel("Pan Number : ");
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        pan.setBounds(100, 440, 200, 30);
        add(pan);

        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        panTextField.setBounds(300, 440, 400, 30);
        add(panTextField);

        JLabel aadhar = new JLabel("Aadhar Number : ");
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        aadhar.setBounds(100, 490, 200, 30);
        add(aadhar);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 490, 400, 30);
        add(aadharTextField);

        JLabel seniorCitizen = new JLabel("Senior Citizen : ");
        seniorCitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorCitizen.setBounds(100, 540, 200, 30);
        add(seniorCitizen);

        syes = new JRadioButton("Yes");
        syes.setFont(new Font("Raleway", Font.BOLD, 14));
        syes.setBackground(Color.WHITE);
        syes.setBounds(300, 540, 100, 30);
        add(syes);

        sno = new JRadioButton("No");
        sno.setFont(new Font("Raleway", Font.BOLD, 14));
        sno.setBackground(Color.WHITE);
        sno.setBounds(450, 540, 100, 30);
        add(sno);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(syes);
        seniorGroup.add(sno);

        JLabel existingAcc = new JLabel("Existing Account : ");
        existingAcc.setFont(new Font("Raleway", Font.BOLD, 20));
        existingAcc.setBounds(100, 590, 200, 30);
        add(existingAcc);

        eyes = new JRadioButton("Yes");
        eyes.setFont(new Font("Raleway", Font.BOLD, 14));
        eyes.setBackground(Color.WHITE);
        eyes.setBounds(300, 590, 100, 30);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setFont(new Font("Raleway", Font.BOLD, 14));
        eno.setBackground(Color.WHITE);
        eno.setBounds(450, 590, 100, 30);
        add(eno);

        ButtonGroup existingAccGroup = new ButtonGroup();
        existingAccGroup.add(eyes);
        existingAccGroup.add(eno);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String s_religion = (String) religionCB.getSelectedItem();
        String s_category = (String) categoryCB.getSelectedItem();
        String s_income = (String) incomeCB.getSelectedItem();
        String s_education = (String) educationCB.getSelectedItem();
        String s_occupation = (String) occupationCB.getSelectedItem();
        String s_pan = panTextField.getText();
        String s_aadhar = aadharTextField.getText();

        String seniorCit = syes.isSelected() ? "Yes" : sno.isSelected() ? "No" : "";
        String existAcc = eyes.isSelected() ? "Yes" : eno.isSelected() ? "No" : "";

        try {
            Conn c = new Conn(); // make sure your 'Conn' class handles DB connection
            String query = "INSERT INTO signuptwo VALUES('" + formno + "', '" + s_religion + "', '" + s_category + "', '" + s_income + "', '" + s_education + "', '" + s_occupation + "', '" + s_pan + "', '" + s_aadhar + "', '" + seniorCit + "', '" + existAcc + "')";
            c.s.executeUpdate(query);

            // Move to the next form
            setVisible(false);
            new SignUpThree(formno).setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUpTwo(""); 
    }
}
