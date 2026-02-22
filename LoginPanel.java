import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class LoginPanel extends JFrame implements ActionListener
{

    JPanel contentPanel;
    JLabel userLabel, passLabel, resultLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton, registerButton;
    String username, password;

    public static void main (String[] args)
    {
	new LoginPanel ();
    }


    public LoginPanel ()
    {
	this.setSize (300, 200);
	this.setLocation (800, 400);

	contentPanel = (JPanel) this.getContentPane ();
	contentPanel.setLayout (new FlowLayout ());

	userLabel = new JLabel ("Username:");
	passLabel = new JLabel ("Password:");
	userField = new JTextField (15);
	passField = new JPasswordField (15);
	loginButton = new JButton ("Login");
	loginButton.addActionListener (this);
	resultLabel = new JLabel ("");
	registerButton = new JButton ("Register");
	registerButton.addActionListener (new RegisterButtonListener ());

	contentPanel.add (userLabel);
	contentPanel.add (userField);
	contentPanel.add (passLabel);
	contentPanel.add (passField);
	contentPanel.add (loginButton);
	contentPanel.add (registerButton);
	contentPanel.add (resultLabel);

	setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	String user = userField.getText ();
	String pass = new String (passField.getPassword ());

	if (checkLogin (user, pass))
	{
	    resultLabel.setText ("Access Granted");
	    new DesktopInterface (); // Placeholder for the new interface
	}
	else
	{
	    resultLabel.setText ("Access Denied");
	}
    }


    boolean checkLogin (String user, String pass)
    {
	try
	{

	    FileReader fr = new FileReader ("Login.txt");
	    BufferedReader br = new BufferedReader (fr);
	    String line;
	    while ((line = br.readLine ()) != null)
	    {
		String storedUser = line; // Read username
		String storedPass = br.readLine (); // Read password

		if (storedPass == null)
		{
		    break;
		}

		if (user.equals (storedUser) && pass.equals (storedPass))
		{
		    br.close ();
		    return true;
		}
	    }
	    fr.close ();
	}
	catch (IOException exc)
	{
	}
	return false;
    }


    class RegisterButtonListener implements ActionListener
    {
	public void actionPerformed (ActionEvent e)
	{
	    new RegisterWindow ();
	}
    }


    class RegisterWindow extends JFrame
    {
	JPanel contentPanel, registerPanel;
	JLabel newUserLabel, newPassLabel;
	JTextField newUserField;
	JPasswordField newPassField;
	JButton saveButton;

	public RegisterWindow ()
	{
	    this.setSize (300, 200);
	    this.setLocation (850, 450);
	    contentPanel = (JPanel) this.getContentPane ();
	    registerPanel = new JPanel ();
	    registerPanel.setLayout (new FlowLayout ());

	    newUserLabel = new JLabel ("New Username:");
	    newPassLabel = new JLabel ("New Password:");
	    newUserField = new JTextField (15);
	    newPassField = new JPasswordField (15);
	    saveButton = new JButton ("Save");
	    saveButton.addActionListener (new SaveButtonListener ());

	    registerPanel.add (newUserLabel);
	    registerPanel.add (newUserField);
	    registerPanel.add (newPassLabel);
	    registerPanel.add (newPassField);
	    registerPanel.add (saveButton);

	    contentPanel.add (registerPanel);
	    setVisible (true);
	}

	class SaveButtonListener implements ActionListener
	{
	    public void actionPerformed (ActionEvent e)
	    {
		String newUser = newUserField.getText ();
		String newPass = new String (newPassField.getPassword ());

		if (newUser.length () > 0 && newPass.length () > 0)
		{
		    try
		    {
			FileWriter fr = new FileWriter ("Login.txt");
			BufferedWriter br = new BufferedWriter (fr);
			br.write (newUser + "\n" + newPass + "\n");
			br.close ();
			JOptionPane.showMessageDialog (null, "Registration Sucessfull", "Message", JOptionPane.INFORMATION_MESSAGE);
		    }
		    catch (IOException exc)
		    {

		    }
		}
		else
		{
		    JOptionPane.showMessageDialog (null, "Please enter a username and password!", "Message", JOptionPane.INFORMATION_MESSAGE);
		}
	    }
	}
    }
}

