import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException; // Import IOException

public class DesktopInterface extends JFrame implements ActionListener
{
    JButton WikiButton, CalcButton, SettingButton, NotepadButton, gameButton;
    JPanel desktopPanel;

    public static void main (String[] args)
    {
	new DesktopInterface ();
    }


    public DesktopInterface ()
    {
	this.setSize (1010, 490);
	this.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
	getContentPane ().setBackground (new Color (173, 216, 230)); // Light blue background

	desktopPanel = (JPanel) this.getContentPane ();
	desktopPanel.setLayout (new GridBagLayout ()); // Center content

	WikiButton = new JButton ("");
	WikiButton.setIcon (new ImageIcon ("wikipedia.png"));
	WikiButton.setContentAreaFilled (false); // Make button background transparent
	WikiButton.setBorderPainted (false); // Remove button border
	WikiButton.addActionListener (this);

	CalcButton = new JButton ("");
	CalcButton.setIcon (new ImageIcon ("calculator.png"));
	CalcButton.addActionListener (this);
	CalcButton.setContentAreaFilled (false); // Make button background transparent
	CalcButton.setBorderPainted (false); // Remove button border

	SettingButton = new JButton ("");
	SettingButton.setIcon (new ImageIcon ("settings.png"));
	SettingButton.addActionListener (this);
	SettingButton.setContentAreaFilled (false); // Make button background transparent
	SettingButton.setBorderPainted (false); // Remove button border

	NotepadButton = new JButton ("");
	NotepadButton.setIcon (new ImageIcon ("notepad.png"));
	NotepadButton.addActionListener (this);
	NotepadButton.setContentAreaFilled (false); // Make button background transparent
	NotepadButton.setBorderPainted (false); // Remove button border

	gameButton = new JButton ("");
	gameButton.setIcon (new ImageIcon ("colormatch.png"));
	gameButton.addActionListener (this);
	gameButton.setContentAreaFilled (false); // Make button background transparent
	gameButton.setBorderPainted (false); // Remove button border

	JPanel buttonPanel = new JPanel (new GridLayout (1, 5, 10, 10)); // 1 row, 4 columns
	buttonPanel.setOpaque (false); // Transparent panel
	buttonPanel.add (WikiButton);
	buttonPanel.add (CalcButton);
	buttonPanel.add (SettingButton);
	buttonPanel.add (NotepadButton);
	buttonPanel.add (gameButton);

	desktopPanel.add (buttonPanel, new GridBagConstraints ());

	this.setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getSource () == WikiButton)
	{
	    try
	    {
		new Wikipedia ();
	    }
	    catch (IOException ex)
	    {
		ex.printStackTrace ();
		JOptionPane.showMessageDialog (this, "Error opening WikiPage: " + ex.getMessage (), "Error", JOptionPane.INFORMATION_MESSAGE);
	    }
	}
	else if (e.getSource () == CalcButton)
	{
	    new Calculator ();
	}
	else if (e.getSource () == SettingButton)
	{
	    new Settings (desktopPanel); // Pass desktopPanel reference
	}
	else if (e.getSource () == NotepadButton)
	{
	    new Notepad ();
	}
	else if (e.getSource () == gameButton)
	{
	    new ColorMatchingGame ();
	}
    }
}
