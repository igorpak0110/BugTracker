import javax.swing.*; // no installation required for making the GUI
import java.awt.*;
import java.awt.event.*; // import features of the GUI
import java.util.HashMap;
import java.util.Iterator;
public class Main {
    public static JFrame gui = new JFrame("Bug Tracker"); // creates a new window
    public static JFrame userLoginPage = new JFrame("User Login");
    public static JFrame adminLoginPage = new JFrame("Admin Login");
    public static JFrame adminPage = new JFrame("Admin Page");
    private static HashMap<String, Account> mapOfAccounts = new HashMap<>();

    static void createNewGUI(int width, int height){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - width)/2;
        int y = (screenSize.height - height)/2;
        gui.setBounds(x, y, width, height); // size of gui
        gui.setLayout(null); // no layout
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closes program once window closes
    }

    static void switchGUI(JFrame from, JFrame to){
        to.setBounds(from.getX(), from.getY(), from.getWidth(), from.getHeight());
        to.setLayout(null);
        to.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        to.setVisible(true);
        from.setVisible(false);
        CenterElements.center(to.getWidth(), to.getHeight());
        to.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                CenterElements.center(to.getWidth(), to.getHeight());
            }
        });
    }

    static void addBackButton(JFrame from, JFrame to){
        JButton backButton = new JButton("⬅");
        backButton.setBounds(20, 20, 60, 40);
        from.add(backButton);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (to == userLoginPage) {
                    CenterElements.usernameLoginTextField.setText("");
                    CenterElements.passwordLoginTextField.setText("");
                }
                switchGUI(from, to);
            }
        });
    }

    public static void main(String[] args) {
       createNewGUI(960, 540);

       gui.add(CenterElements.adminLoginButton);
       gui.add(CenterElements.userLoginButton);
       gui.add(CenterElements.newUserButton);

       CenterElements.center(gui.getWidth(), gui.getHeight()); // center elements by default

       // center elements of the gui when resizing
       gui.addComponentListener(new ComponentAdapter(){
           @Override
           public void componentResized(ComponentEvent e){
               CenterElements.center(gui.getWidth(), gui.getHeight());
           }
       });

       // usage of admin login button
        CenterElements.adminLoginButton.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e) {
               switchGUI(gui, adminLoginPage);

               adminLoginPage.add(CenterElements.usernameLabel);
               adminLoginPage.add(CenterElements.passwordLabel);
               adminLoginPage.add(CenterElements.adminUsernameTextField);
               adminLoginPage.add(CenterElements.adminPasswordTextField);
               adminLoginPage.add(CenterElements.adminSubmitButton);

               CenterElements.adminUsernameTextField.setText("");
               CenterElements.adminPasswordTextField.setText("");
               addBackButton(adminLoginPage, gui);
           }
       });

                    // usage of admin submit button
                    CenterElements.adminSubmitButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            String adminUsername = CenterElements.adminUsernameTextField.getText();
                            String adminPassword = CenterElements.adminPasswordTextField.getText();
                            if (adminUsername.equals("impak") && adminPassword.equals("Ip288355")){
                                // bring to admin page
                                switchGUI(adminLoginPage, adminPage);
                                CenterElements.adminUsernameTextField.setText("");
                                CenterElements.adminPasswordTextField.setText("");
                                addBackButton(adminPage, adminLoginPage);
                            }
                            else System.out.println("Username or password is incorrect");
                        }
                    });

        // usage of user login button
        CenterElements.userLoginButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                switchGUI(gui, userLoginPage);

                // create the username and the password text field and the login button
                // if account exists inside of hash set, create new jframe if parent == null and switch user login page to the associated, individual account page
                userLoginPage.add(CenterElements.usernameLabel);
                userLoginPage.add(CenterElements.passwordLabel);
                userLoginPage.add(CenterElements.usernameLoginTextField);
                userLoginPage.add(CenterElements.passwordLoginTextField);
                userLoginPage.add(CenterElements.userSubmitButton);

                CenterElements.usernameLoginTextField.setText("");
                CenterElements.passwordLoginTextField.setText("");
                addBackButton(userLoginPage, gui);
            }
        });

                    CenterElements.userSubmitButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            String username = CenterElements.usernameLoginTextField.getText();
                            String password = CenterElements.passwordLoginTextField.getText();
                            Account account = mapOfAccounts.get(username);
                            if (account != null && account.getPassword().equals(password)){
                                JFrame accountFrame = account.getFrame();
                                switchGUI(userLoginPage, accountFrame);
                                accountFrame.repaint();
                            } else {
                                System.out.println("Username or password is incorrect");
                            }
                        }
                    });

        // usage of new user account button
        JFrame newUserPage = new JFrame("New User Account");
        CenterElements.newUserButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                switchGUI(gui, newUserPage);

                newUserPage.add(CenterElements.usernameLabel);
                newUserPage.add(CenterElements.passwordLabel);
                newUserPage.add(CenterElements.newUsernameTextField);
                newUserPage.add(CenterElements.newPasswordTextField);
                newUserPage.add(CenterElements.createNewAccountButton);

                CenterElements.newUsernameTextField.setText("");
                CenterElements.newPasswordTextField.setText("");
                addBackButton(newUserPage, gui);
            }
        });

                    CenterElements.createNewAccountButton.addActionListener(new ActionListener(){
                        @Override
                        public void actionPerformed(ActionEvent e){
                            String newUsername = CenterElements.newUsernameTextField.getText();
                            String newPassword = CenterElements.newPasswordTextField.getText();

                            // check if text fields are empty
                            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                                CenterElements.usernameTakenLabel.setText("Username and password cannot be empty.");
                                CenterElements.usernameTakenLabel.setForeground(Color.RED);
                                if (CenterElements.usernameTakenLabel.getParent() == null) { // if text label is not added
                                    newUserPage.add(CenterElements.usernameTakenLabel); // then add it
                                }
                                CenterElements.usernameTakenLabel.setVisible(true);
                                newUserPage.repaint();
                                return;
                            }

                            // check if username already exists
                            if (mapOfAccounts.containsKey(newUsername)) {
                                CenterElements.usernameTakenLabel.setText("Username already exists.");
                                CenterElements.usernameTakenLabel.setForeground(Color.RED);
                                if (CenterElements.usernameTakenLabel.getParent() == null) {
                                    newUserPage.add(CenterElements.usernameTakenLabel);
                                }
                                CenterElements.usernameTakenLabel.setVisible(true);
                                return;
                            }
                            // to clear text fields
                            CenterElements.newUsernameTextField.setText("");
                            CenterElements.newPasswordTextField.setText("");

                            switchGUI(newUserPage, gui);

                            Account user = new Account(newUsername, newPassword);
                            mapOfAccounts.put(user.getUsername(), user);

                            CenterElements.usernameTakenLabel.setVisible(false);

                            System.out.println("Account added: " + user.getUsername());
                            System.out.print("Existing accounts = [");
                            Iterator<String> it = mapOfAccounts.keySet().iterator();
                            while (it.hasNext()) {
                                System.out.print(it.next());
                                if (it.hasNext()) System.out.print(", ");
                            }
                            System.out.println("]");
                        }
                    });

       gui.setVisible(true);
    }
}