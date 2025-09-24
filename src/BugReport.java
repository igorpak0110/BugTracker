import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;

public class BugReport{
    private String bugTitle;
    private String bugDescription;
    private Account account;
    private boolean isInAdmin;
    private JPanel bugPanel;
    private JButton edit = new JButton("✏︎");
    private JButton delete = new JButton("🗑");
    private JButton fixedButton = new JButton("Fixed");
    private JButton inProgressButton = new JButton("In Progress");
    private JButton declinedButton = new JButton("Declined");
    private JLabel fixedLabel = new JLabel("Fixed");
    private JLabel inProgressLabel = new JLabel("In Progress");
    private JLabel declinedLabel = new JLabel("Declined");

    public BugReport(String bugTitle, String bugDescription, Account account, boolean isInAdmin){
        this.bugTitle = bugTitle;
        this.bugDescription = bugDescription;
        this.account = account;
        this.isInAdmin = isInAdmin;
        setUpBugReport();
    }

    public String getTitle(){ return bugTitle; }
    public String getDescription(){ return bugDescription; }
    public Account getAccount(){ return account; }
    public JPanel getPanel() { return bugPanel; }

    void setUpBugReport(){
        bugPanel = new JPanel();
        bugPanel.setLayout(new BoxLayout(bugPanel, BoxLayout.Y_AXIS));
        Border roundedBorder = new LineBorder(Color.BLACK, 3, true); // true = rounded corners
        bugPanel.setBorder(roundedBorder);

        JLabel titleLabel = new JLabel("Title: " + bugTitle);
        JLabel descriptionLabel = new JLabel("Description: " + bugDescription);

        bugPanel.add(titleLabel);
        bugPanel.add(descriptionLabel);

        // in admin
        if (isInAdmin){
            bugPanel.add(fixedButton);
            bugPanel.add(inProgressButton);
            bugPanel.add(declinedButton);
        }

        // in user account
        else {
            bugPanel.add(edit);
            bugPanel.add(delete);
            bugPanel.add(fixedLabel);
            bugPanel.add(inProgressLabel);
            bugPanel.add(declinedLabel);
        }
    }
}
