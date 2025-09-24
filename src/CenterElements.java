import javax.swing.*;

public class CenterElements {
    // admin button
    public static JButton adminLoginButton = new JButton("Admin Login");
    public static JTextField adminUsernameTextField = new JTextField();
    public static JPasswordField adminPasswordTextField = new JPasswordField();
    public static JButton adminSubmitButton = new JButton("Login");

    // user login button
    public static JButton userLoginButton = new JButton("User Login");
    public static JTextField usernameLoginTextField = new JTextField();
    public static JPasswordField passwordLoginTextField = new JPasswordField();
    public static JButton userSubmitButton = new JButton("Login");
    public static JLabel noAccountExistsLabel = new JLabel("Username or password is incorrect.");

    // create new user account button
    public static JButton newUserButton = new JButton("Create New User Account");
    public static JLabel usernameTakenLabel = new JLabel("Username already taken.");
    public static JLabel usernameLabel = new JLabel("Username: ");
    public static JLabel passwordLabel = new JLabel("Password: ");
    public static JTextField newUsernameTextField = new JTextField();
    public static JPasswordField newPasswordTextField = new JPasswordField();
    public static JButton createNewAccountButton = new JButton("Create New Account");

    private static int buttonHeight = 40, buttonWidth = 200;
    private static int textFieldWidth = 360, textFieldHeight = 40;
    private static int labelWidth = 300, labelHeight = 30;
    public static void center(int guiWidth, int guiHeight){

        // Admin Login
        adminLoginButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2 - 60,
                buttonWidth, buttonHeight);

        // User Login
        userLoginButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2,
                buttonWidth, buttonHeight);

        // Create New User Account
        newUserButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2 + 60,
                buttonWidth, buttonHeight);

        adminUsernameTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2 - 60,
                textFieldWidth, textFieldHeight);

        adminPasswordTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2,
                textFieldWidth, textFieldHeight);

        adminSubmitButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2 + 60,
                buttonWidth, buttonHeight);

        usernameTakenLabel.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2 - 120,
                labelWidth, labelHeight);

        usernameLoginTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2 - 60,
                textFieldWidth, textFieldHeight);

        passwordLoginTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2,
                textFieldWidth, textFieldHeight);

        userSubmitButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2 + 60,
                buttonWidth, buttonHeight);

        newUsernameTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2 - 60,
                textFieldWidth, textFieldHeight);

        newPasswordTextField.setBounds(
                guiWidth/2 - textFieldWidth/2,
                guiHeight/2 - textFieldHeight/2,
                textFieldWidth, textFieldHeight);

        createNewAccountButton.setBounds(
                guiWidth/2 - buttonWidth/2,
                guiHeight/2 - buttonHeight/2 + 60,
                buttonWidth, buttonHeight);

        usernameLabel.setBounds(
                guiWidth/2 - labelWidth + 48,
                guiHeight/2 - textFieldHeight/2 - 58,
                labelWidth, labelHeight);

        passwordLabel.setBounds(
                guiWidth/2 - labelWidth + 50,
                guiHeight/2 - textFieldHeight/2 + 3,
                labelWidth, labelHeight);
    }
}
