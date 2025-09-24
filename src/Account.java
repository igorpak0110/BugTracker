import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Dimension;
public class Account {
    private String username;
    private String password;
    private JFrame userFrame;
    private int userShift = 50;
    private JTextField bugTitle = new JTextField();
    private JTextField bugDescription = new JTextField();
    private JButton reportBugButton = new JButton("Report Bug");
    private ArrayList<JPanel> listOfBugsInUser = new ArrayList<>();
    private static ArrayList<JPanel> listOfBugsInAdmin = new ArrayList<>();
    private JPanel bugContainer = new JPanel(null);
    private JScrollPane scrollPane;
    public Account(String username, String password){
        this.username = username;
        this.password = password;
        this.userFrame = new JFrame(username + "'s Page");
        setUpFrame();
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    public JFrame getFrame(){
        return userFrame;
    }
    private void setUpFrame(){
        bugTitle.setBounds(20, 60, 200, 30);
        bugDescription.setBounds(20, 100, 200, 30);
        reportBugButton.setBounds(20, 140, 200, 30);

        userFrame.add(bugTitle);
        userFrame.add(bugDescription);
        userFrame.add(reportBugButton);

        CenterElements.usernameLoginTextField.setText("");
        CenterElements.passwordLoginTextField.setText("");
        Main.addBackButton(userFrame, Main.userLoginPage);

        scrollPane = new JScrollPane(bugContainer);
        scrollPane.setBounds(250, 50, 500, 600); // adjust size and position as needed
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        userFrame.setLayout(null);
        bugContainer.setPreferredSize(new Dimension(500, 1000));  // this will grow as needed
        userFrame.add(scrollPane);

        Main.adminPage.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int currentShift = 50;
                for (JPanel bugReport : listOfBugsInAdmin){
                    bugReport.setBounds(Main.adminPage.getWidth() - bugReport.getWidth() - 50,
                            currentShift,
                            400, 180);
                    currentShift += 200;
                }
            }
        });

        reportBugButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String title = bugTitle.getText();
                String description = bugDescription.getText();

                BugReport bugReportInUser = new BugReport(title, description, Account.this, false);
                BugReport bugReportInAdmin = new BugReport(title, description, Account.this, true);

                JPanel adminBugPanel = bugReportInAdmin.getPanel();
                JPanel userBugPanel = bugReportInUser.getPanel();
                int panelWidth = 400;

                userBugPanel.setBounds(userFrame.getWidth() - panelWidth - 50, userShift, panelWidth, 180);
                adminBugPanel.setBounds(Main.adminPage.getWidth() - panelWidth - 50, 50, panelWidth, 180);
                userBugPanel.setBounds(0, userShift, panelWidth, 180);

                bugContainer.add(userBugPanel);
                listOfBugsInUser.add(userBugPanel);

                Main.adminPage.add(adminBugPanel);
                listOfBugsInAdmin.add(adminBugPanel);

                userShift += 200;

                userFrame.revalidate();
                userFrame.repaint();
                Main.adminPage.revalidate();
                Main.adminPage.repaint();
                bugContainer.revalidate();
                bugContainer.repaint();
            }
        });
    }
}
