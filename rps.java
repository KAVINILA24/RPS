import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class rps {

    public static void main(String[] args) {
        new LoginPage();
    }
}

// =======================
// LOGIN PAGE
// =======================
class LoginPage extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn;

    LoginPage() {
        setTitle("Login Page");
        setSize(300,200);
        setLayout(new GridLayout(3,2,10,10));
        setLocationRelativeTo(null);

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        loginBtn = new JButton("Login");
        loginBtn.addActionListener(this);
        add(new JLabel());
        add(loginBtn);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(!userField.getText().isEmpty()) {
            new GamePage();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,"Enter username");
        }
    }
}


// =======================
// GAME PAGE
// =======================
class GamePage extends JFrame implements ActionListener {

    JButton stoneBtn, paperBtn, scissorBtn;
    JLabel resultLabel;

    String[] choices = {"stone","paper","scissor"};
    Random rand = new Random();

    GamePage() {
        setTitle("Stone Paper Scissor Game");
        setSize(400,250);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        resultLabel = new JLabel("Choose your move", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(resultLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        stoneBtn = new JButton("Stone");
        paperBtn = new JButton("Paper");
        scissorBtn = new JButton("Scissor");

        panel.add(stoneBtn);
        panel.add(paperBtn);
        panel.add(scissorBtn);

        add(panel, BorderLayout.CENTER);

        stoneBtn.addActionListener(this);
        paperBtn.addActionListener(this);
        scissorBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String userChoice = e.getActionCommand().toLowerCase();
        String compChoice = choices[rand.nextInt(3)];

        resultLabel.setText("You: " + userChoice + " | Computer: " + compChoice);

        // ===== GAME LOGIC (JAVA BACKEND) =====
        if(userChoice.equals(compChoice)) {
            JOptionPane.showMessageDialog(this,"🤝 It's a Tie");
        }
        else if(
            (userChoice.equals("stone") && compChoice.equals("scissor")) ||
            (userChoice.equals("paper") && compChoice.equals("stone")) ||
            (userChoice.equals("scissor") && compChoice.equals("paper"))
        ) {
            JOptionPane.showMessageDialog(this,"🎉 Cheers! You Win!");
        }
        else {
            JOptionPane.showMessageDialog(this,"❌ You Lose! Computer Wins");
        }
    }
}
