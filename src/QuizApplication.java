import javax.swing.*;
import java.awt.event.*;

public class QuizApplication extends JFrame implements ActionListener {

    // Login components
    JLabel userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    // Quiz components
    JLabel questionLabel;
    JRadioButton option1, option2, option3, option4;
    ButtonGroup group;
    JButton nextButton;

    // Data
    String username;
    String questions[] = {
            "1. Java is a ____ ?",
            "2. Which keyword is used to inherit a class?",
            "3. Which method is entry point of Java?",
            "4. Which company developed Java?",
            "5. Which is not OOP concept?"
    };

    String options[][] = {
            {"Programming Language", "OS", "Browser", "Compiler"},
            {"this", "super", "extends", "implements"},
            {"start()", "main()", "run()", "init()"},
            {"Microsoft", "Google", "Sun Microsystems", "Apple"},
            {"Inheritance", "Polymorphism", "Encapsulation", "Compilation"}
    };

    int answers[] = {1, 3, 2, 3, 4};

    int count = 0;
    int score = 0;

    public QuizApplication() {
        createLogin();
    }

    void createLogin() {
        setTitle("Login Page");
        setSize(400,300);
        setLayout(null);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(50,50,100,30);

        userField = new JTextField();
        userField.setBounds(150,50,150,30);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50,100,100,30);

        passField = new JPasswordField();
        passField.setBounds(150,100,150,30);

        loginButton = new JButton("Login");
        loginButton.setBounds(150,150,100,30);
        loginButton.addActionListener(this);

        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void startQuiz() {
        getContentPane().removeAll();
        repaint();

        setTitle("Quiz Application");
        setSize(500,400);
        setLayout(null);

        questionLabel = new JLabel();
        questionLabel.setBounds(50,50,400,30);

        option1 = new JRadioButton();
        option1.setBounds(50,100,200,30);

        option2 = new JRadioButton();
        option2.setBounds(50,140,200,30);

        option3 = new JRadioButton();
        option3.setBounds(50,180,200,30);

        option4 = new JRadioButton();
        option4.setBounds(50,220,200,30);

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        nextButton = new JButton("Next");
        nextButton.setBounds(200,270,100,30);
        nextButton.addActionListener(this);

        add(questionLabel);
        add(option1);
        add(option2);
        add(option3);
        add(option4);
        add(nextButton);

        loadQuestion();
    }

    void loadQuestion() {
        questionLabel.setText(questions[count]);
        option1.setText(options[count][0]);
        option2.setText(options[count][1]);
        option3.setText(options[count][2]);
        option4.setText(options[count][3]);
        group.clearSelection();
    }

    void checkAnswer() {
        if(option1.isSelected() && answers[count] == 1) score++;
        if(option2.isSelected() && answers[count] == 2) score++;
        if(option3.isSelected() && answers[count] == 3) score++;
        if(option4.isSelected() && answers[count] == 4) score++;
    }

    void showScoreCard() {
        JFrame scoreFrame = new JFrame("Score Card");
        scoreFrame.setSize(400,350);
        scoreFrame.setLayout(null);

        int total = questions.length;
        int wrong = total - score;
        double percent = (score * 100.0) / total;

        String grade;
        if(percent >= 80) grade = "A";
        else if(percent >= 60) grade = "B";
        else if(percent >= 40) grade = "C";
        else grade = "Fail";

        JLabel title = new JLabel("===== SCORE CARD =====");
        title.setBounds(100,20,250,30);

        JLabel nameLabel = new JLabel("Name: " + username);
        nameLabel.setBounds(50,60,250,30);

        JLabel totalLabel = new JLabel("Total Questions: " + total);
        totalLabel.setBounds(50,100,250,30);

        JLabel correctLabel = new JLabel("Correct Answers: " + score);
        correctLabel.setBounds(50,140,250,30);

        JLabel wrongLabel = new JLabel("Wrong Answers: " + wrong);
        wrongLabel.setBounds(50,180,250,30);

        JLabel percentLabel = new JLabel("Percentage: " + percent + "%");
        percentLabel.setBounds(50,220,250,30);

        JLabel gradeLabel = new JLabel("Grade: " + grade);
        gradeLabel.setBounds(50,260,250,30);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(150,290,100,30);
        exitButton.addActionListener(e -> System.exit(0));

        scoreFrame.add(title);
        scoreFrame.add(nameLabel);
        scoreFrame.add(totalLabel);
        scoreFrame.add(correctLabel);
        scoreFrame.add(wrongLabel);
        scoreFrame.add(percentLabel);
        scoreFrame.add(gradeLabel);
        scoreFrame.add(exitButton);

        scoreFrame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == loginButton) {
            username = userField.getText();
            String pass = new String(passField.getPassword());

            if(username.equals("Piyush") && pass.equals("P@1234")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                startQuiz();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        }

        if(e.getSource() == nextButton) {
            checkAnswer();
            count++;

            if(count == questions.length) {
                showScoreCard();
                dispose();
            } else {
                loadQuestion();
            }
        }
    }

    public static void main(String[] args) {
        new QuizApplication();
    }
}