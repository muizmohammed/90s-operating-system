import java.io.*;
import javax.swing.*;
import java.awt.*;

public class Wikipedia extends JFrame
{
    JPanel contentPanel;
    JScrollPane contents;

    public static void main (String args[])
    {
	try
	{
	    new Wikipedia ();
	}
	catch (IOException e)
	{
	    e.printStackTrace ();
	}
    }


    public Wikipedia () throws java.io.IOException
    {
	String input, text = "";
	setSize (800, 600);

	getContentPane ().setBackground (new Color (192, 192, 192)); // Light gray background

	contentPanel = (JPanel) this.getContentPane ();
	getContentPane ().setLayout (new BorderLayout ());

	FileReader fr = new FileReader ("Ferrari.txt");
	BufferedReader bfr = new BufferedReader (fr);

	do
	{
	    input = bfr.readLine ();
	    if (input == null)
	    {
		break;
	    }
	    text += input + "\n";
	}
	while (input != null);
	fr.close ();

	JTextArea textArea = new JTextArea (text);
	textArea.setLineWrap (true);
	textArea.setWrapStyleWord (true);
	textArea.setEditable (false);
	textArea.setBackground (new Color (255, 255, 255)); // White background
	textArea.setForeground (new Color (0, 0, 0)); // Black text
	textArea.setFont (new Font ("Courier New", Font.PLAIN, 12)); // Retro font

	contents = new JScrollPane (textArea);
	contents.setPreferredSize (new Dimension (750, 300));
	contents.setPreferredSize (new Dimension (750, 300));
	contents.setBackground (new Color (192, 192, 192)); // Light gray background

	JPanel scrollPanel = new JPanel ();
	scrollPanel.add (contents);
	scrollPanel.add (contents);
	scrollPanel.setBackground (new Color (192, 192, 192)); // Match frame background

	// Create panel for images and captions
	JPanel imagesPanel = new JPanel ();
	imagesPanel.setLayout (new GridLayout (1, 3));
	imagesPanel.setLayout (new GridLayout (1, 3));
	imagesPanel.setBackground (new Color (192, 192, 192));

	addImageWithTooltip (imagesPanel, "Ferrari_FF_TdF_front.png", "Ferrari FF TdF Front");
	addImageWithTooltip (imagesPanel, "Ferrari_FF_TdF_rear.png", "Ferrari FF TdF Rear");
	addImageWithTooltip (imagesPanel, "Ferrari_612_Scaglietti_front.png", "Ferrari 612 Scaglietti Front");

	JScrollPane imagesScrollPane = new JScrollPane (imagesPanel);
	imagesScrollPane.setPreferredSize (new Dimension (750, 400)); // Reduced scrollable panel size
	imagesScrollPane.setBackground (new Color (192, 192, 192)); // Match frame background

	getContentPane ().add (scrollPanel, BorderLayout.NORTH);
	getContentPane ().add (imagesPanel, BorderLayout.CENTER);


	setVisible (true);
    }


    private void addImageWithTooltip (JPanel panel, String imagePath, String tooltip)
    {
	// Load the image
	ImageIcon imageIcon = new ImageIcon (imagePath);
	JLabel imageLabel = new JLabel (imageIcon);

	// Set the tooltip text
	imageLabel.setToolTipText (tooltip);

	imageLabel.setBackground (new Color (192, 192, 192));
	imageLabel.setOpaque (true);
	// Add the image to the panel
	panel.add (imageLabel);

    }
}


