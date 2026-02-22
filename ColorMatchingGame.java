import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ColorMatchingGame extends JFrame implements ActionListener
{
    JPanel contentPanel, colorPanel;
    JLabel colorLabel, scoreLabel;
    JRadioButton redButton, greenButton, blueButton, purpleButton, yellowButton;
    JButton checkButton;
    //I searched up the documentation for Java Color
    Color targetColor;
    Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, new Color (128, 0, 128), Color.YELLOW}; // purple defined explicitly
    String[] colorNames = {"Red", "Green", "Blue", "Purple", "Yellow"};
    int correctTries = 0;
    int totalTries = 0;

    public static void main (String[] args)
    {
	new ColorMatchingGame ();
    }


    public ColorMatchingGame ()
    {
	this.setSize (500, 200);
	this.setLocation (600, 400);
	contentPanel = (JPanel) this.getContentPane ();
	contentPanel.setLayout (new BorderLayout ());

	// Color panel
	colorPanel = new JPanel ();
	colorLabel = new JLabel ("Match this color:");
	colorLabel.setFont (new Font ("Arial", Font.BOLD, 16));
	colorPanel.add (colorLabel);



	setRandomTargetColor ();

	JPanel radioPanel = new JPanel ();
	redButton = new JRadioButton ("Red");
	greenButton = new JRadioButton ("Green");
	blueButton = new JRadioButton ("Blue");
	purpleButton = new JRadioButton ("Purple");
	yellowButton = new JRadioButton ("Yellow");

	ButtonGroup group = new ButtonGroup ();
	group.add (redButton);
	group.add (greenButton);
	group.add (blueButton);
	group.add (purpleButton);
	group.add (yellowButton);

	radioPanel.add (redButton);
	radioPanel.add (greenButton);
	radioPanel.add (blueButton);
	radioPanel.add (purpleButton);
	radioPanel.add (yellowButton);

	checkButton = new JButton ("Check");
	checkButton.addActionListener (this);
	// Score label
	scoreLabel = new JLabel ("Score: 0/0");
	scoreLabel.setFont (new Font ("Arial", Font.BOLD, 14));
	scoreLabel.setHorizontalAlignment (SwingConstants.CENTER);

	contentPanel.add (colorPanel, BorderLayout.NORTH);
	contentPanel.add (radioPanel, BorderLayout.CENTER);
	contentPanel.add (checkButton, BorderLayout.SOUTH);
	contentPanel.add (scoreLabel, BorderLayout.WEST);

	this.setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getSource () == checkButton)
	{
	    totalTries++;
	    if (isCorrectGuess ())
	    {
		correctTries++;
		JOptionPane.showMessageDialog (this, "Correct guess!");
		setRandomTargetColor ();
	    }
	    else
	    {
		JOptionPane.showMessageDialog (this, "Incorrect guess. Try again.");
	    }
	    scoreLabel.setText ("Score: " + correctTries + "/" + totalTries);
	}
    }


    private boolean isCorrectGuess ()
    {
	if (redButton.isSelected () && targetColor.equals (Color.RED))
	{
	    return true;
	}
	else if (greenButton.isSelected () && targetColor.equals (Color.GREEN))
	{
	    return true;
	}
	else if (blueButton.isSelected () && targetColor.equals (Color.BLUE))
	{
	    return true;
	}
	else if (purpleButton.isSelected () && targetColor.equals (new Color (128, 0, 128)))
	{
	    return true;
	}
	else if (yellowButton.isSelected () && targetColor.equals (Color.YELLOW))
	{
	    return true;
	}
	return false;
    }


    private void setRandomTargetColor ()
    {
	int randomIndex = (int) (Math.random () * colors.length); // Generate a random index
	targetColor = colors [randomIndex];
	colorPanel.setBackground (targetColor);

	// Update the label text to display the color name for debugging (optional)
	colorLabel.setText ("Match this color: " + colorNames [randomIndex]);
    }
}
