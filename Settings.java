import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Settings extends JFrame implements ActionListener
{
    JPanel contentPanel, backgroundPanel, bgPanel2, brightnessPanel, desktopPanel;
    JLabel R, G, B, brightnessLabel;
    JSlider r, g, b, brightness;
    JButton bgColor, resetColor, aboutButton, brightnessButton;

    public Settings (JPanel desktopPanel)
    {
	this.desktopPanel = desktopPanel;

	// Configuring the settings frame
	setTitle ("Settings");
	setSize (500, 400);
	this.setLocation (800, 400);
	// Creating all the panels
	contentPanel = (JPanel) this.getContentPane ();
	contentPanel.setLayout (new GridLayout (2, 2, 10, 10)); // 3 rows, 2 columns
	backgroundPanel = new JPanel (new GridLayout (3, 3)); // 3 rows, 3 columns
	bgPanel2 = new JPanel (new GridLayout (2, 2)); // 2 rows, 2 columns
	brightnessPanel = new JPanel (new FlowLayout ());

	// Create buttons
	bgColor = new JButton ("Change Background Color");
	resetColor = new JButton ("Reset");
	aboutButton = new JButton ("About");
	brightnessButton = new JButton ("Change Brightness");

	// Add action listeners
	bgColor.addActionListener (this);
	resetColor.addActionListener (this);
	aboutButton.addActionListener (this);
	brightnessButton.addActionListener (this);

	// Add sliders
	R = new JLabel ("   R");
	R.setForeground (Color.RED);
	r = new JSlider (0, 255);

	G = new JLabel ("   G");
	G.setForeground (Color.GREEN);
	g = new JSlider (0, 255);

	B = new JLabel ("   B");
	B.setForeground (Color.BLUE);
	b = new JSlider (0, 255);

	brightnessLabel = new JLabel ("Brightness");
	brightnessLabel.setHorizontalAlignment (SwingConstants.CENTER);
	brightness = new JSlider (1, 5);
	brightness.setMajorTickSpacing (1);
	brightness.setPaintTicks (true);
	brightness.setPaintLabels (true);

	// Add components to panels
	backgroundPanel.add (R);
	backgroundPanel.add (r);
	backgroundPanel.add (G);
	backgroundPanel.add (g);
	backgroundPanel.add (B);
	backgroundPanel.add (b);

	bgPanel2.add (bgColor);
	bgPanel2.add (resetColor);

	brightnessPanel.add (brightnessLabel);
	brightnessPanel.add (brightness);
	brightnessPanel.add (brightnessButton);

	// Add all panels to contentPanel
	contentPanel.add (bgPanel2);
	contentPanel.add (backgroundPanel);
	contentPanel.add (aboutButton);
	contentPanel.add (brightnessPanel);

	// Make the frame visible
	setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getSource () == bgColor)
	{
	    int red = r.getValue ();
	    int green = g.getValue ();
	    int blue = b.getValue ();

	    // Update background colors

	    backgroundPanel.setBackground (new Color (red, green, blue));
	    bgPanel2.setBackground (new Color (red, green, blue));
	    r.setBackground (new Color (red, green, blue));
	    g.setBackground (new Color (red, green, blue));
	    b.setBackground (new Color (red, green, blue));
	    bgColor.setBackground (new Color (red, green, blue));
	    resetColor.setBackground (new Color (red, green, blue));
	    aboutButton.setBackground (new Color (red, green, blue));
	    contentPanel.setBackground (new Color (red, green, blue));
	    desktopPanel.setBackground (new Color (red, green, blue)); // Update desktopPanel
	    brightnessPanel.setBackground (new Color (red, green, blue));
	    brightnessLabel.setBackground (new Color (red, green, blue));
	    brightness.setBackground (new Color (red, green, blue));
	    brightnessButton.setBackground (new Color (red, green, blue));
	}
	else if (e.getSource () == resetColor)
	{
	    // Reset colors to default
	    desktopPanel.setBackground (new Color (173, 216, 230));
	    brightnessPanel.setBackground (new Color (208, 204, 204));
	    contentPanel.setBackground (new Color (208, 204, 204));
	    backgroundPanel.setBackground (new Color (208, 204, 204));
	    bgPanel2.setBackground (new Color (208, 204, 204));
	    r.setBackground (new Color (208, 204, 204));
	    g.setBackground (new Color (208, 204, 204));
	    b.setBackground (new Color (208, 204, 204));
	    bgColor.setBackground (new Color (208, 204, 204));
	    resetColor.setBackground (new Color (208, 204, 204));
	    aboutButton.setBackground (new Color (208, 204, 204));
	    brightnessPanel.setBackground (new Color (208, 204, 204));
	    brightnessLabel.setBackground (new Color (208, 204, 204));
	    brightness.setBackground (new Color (208, 204, 204));
	    brightnessButton.setBackground (new Color (208, 204, 204));

	}
	else if (e.getSource () == aboutButton)
	{
	    JOptionPane.showMessageDialog (this, "Created By: Muiz & Jordell\nDate Created: January 7, 2024", "About", JOptionPane.INFORMATION_MESSAGE);
	}
	else if (e.getSource () == brightnessButton)
	{
	    int brightnessValue = brightness.getValue ();
	    if (brightnessValue == 1)
	    {
		Color brightness1 = new Color (54, 69, 79);
		contentPanel.setBackground (brightness1);
		backgroundPanel.setBackground (brightness1);
		bgPanel2.setBackground (brightness1);
		r.setBackground (brightness1);
		g.setBackground (brightness1);
		b.setBackground (brightness1);
		bgColor.setBackground (brightness1);
		resetColor.setBackground (brightness1);
		aboutButton.setBackground (brightness1);
		brightnessPanel.setBackground (brightness1);
		brightnessLabel.setBackground (brightness1);
		brightnessButton.setBackground (brightness1);
		brightness.setBackground (brightness1);
		desktopPanel.setBackground (brightness1);
	    }

	    else if (brightnessValue == 2)
	    {
		Color brightness2 = new Color (128, 128, 128);
		contentPanel.setBackground (brightness2);
		backgroundPanel.setBackground (brightness2);
		bgPanel2.setBackground (brightness2);
		r.setBackground (brightness2);
		g.setBackground (brightness2);
		b.setBackground (brightness2);
		bgColor.setBackground (brightness2);
		resetColor.setBackground (brightness2);
		aboutButton.setBackground (brightness2);
		brightnessPanel.setBackground (brightness2);
		brightnessLabel.setBackground (brightness2);
		brightnessButton.setBackground (brightness2);
		brightness.setBackground (brightness2);
		desktopPanel.setBackground (brightness2);
	    }
	    else if (brightnessValue == 3)
	    {
		Color brightness3 = new Color (208, 204, 204);
		contentPanel.setBackground (brightness3);
		backgroundPanel.setBackground (brightness3);
		bgPanel2.setBackground (brightness3);
		r.setBackground (brightness3);
		g.setBackground (brightness3);
		b.setBackground (brightness3);
		bgColor.setBackground (brightness3);
		resetColor.setBackground (brightness3);
		aboutButton.setBackground (brightness3);
		brightnessPanel.setBackground (brightness3);
		brightnessLabel.setBackground (brightness3);
		brightnessButton.setBackground (brightness3);
		brightness.setBackground (brightness3);
		desktopPanel.setBackground (brightness3);
	    }
	    else if (brightnessValue == 4)
	    {
		Color brightness4 = new Color (229, 228, 226);
		contentPanel.setBackground (brightness4);
		backgroundPanel.setBackground (brightness4);
		bgPanel2.setBackground (brightness4);
		r.setBackground (brightness4);
		g.setBackground (brightness4);
		b.setBackground (brightness4);
		bgColor.setBackground (brightness4);
		resetColor.setBackground (brightness4);
		aboutButton.setBackground (brightness4);
		brightnessPanel.setBackground (brightness4);
		brightnessLabel.setBackground (brightness4);
		brightnessButton.setBackground (brightness4);
		brightness.setBackground (brightness4);
		desktopPanel.setBackground (brightness4);
	    }
	    else if (brightnessValue == 5)
	    {
		Color brightness5 = new Color (255, 255, 255);
		contentPanel.setBackground (brightness5);
		backgroundPanel.setBackground (brightness5);
		bgPanel2.setBackground (brightness5);
		r.setBackground (brightness5);
		g.setBackground (brightness5);
		b.setBackground (brightness5);
		bgColor.setBackground (brightness5);
		resetColor.setBackground (brightness5);
		aboutButton.setBackground (brightness5);
		brightnessPanel.setBackground (brightness5);
		brightnessLabel.setBackground (brightness5);
		brightnessButton.setBackground (brightness5);
		brightness.setBackground (brightness5);
		desktopPanel.setBackground (brightness5);
	    }
	}
    }
}
