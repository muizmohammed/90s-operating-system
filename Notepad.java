import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class Notepad extends JFrame implements ActionListener
{
    JPanel notepadPanel;
    JMenuBar menuBar;
    JMenuItem fileMenu, editMenu, viewMenu;
    JMenuItem newWindow, save, open, exit, font, zoom;
    JMenuItem font1, font2, font3, font4, font5, zoomIn, zoomOut, bold, italic, boldItalic, plain;
    JTextArea notepadArea;
    int fontSize = 12;
    String currentFont = "SansSerif";

    public static void main (String[] args)
    {
	new Notepad ();
    }


    public Notepad ()
    {
	// Configuring the notepad panel
	this.setTitle ("Notepad");
	this.setSize (700, 443);
	this.setLocation (100, 100);

	notepadPanel = (JPanel) this.getContentPane ();
	notepadPanel.setLayout (new BorderLayout ());

	menuBar = new JMenuBar ();

	// Create text area
	notepadArea = new JTextArea ();
	notepadArea.setLineWrap (true);
	notepadArea.setWrapStyleWord (true);
	notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	notepadPanel.add (new JScrollPane (notepadArea), BorderLayout.CENTER);
	//notepadArea.setBackground (new Color (208, 204, 204));

	// Create menus
	fileMenu = new JMenu ("File");
	editMenu = new JMenu ("Edit");
	viewMenu = new JMenu ("View");

	// Create menu items
	newWindow = new JMenuItem ("Clear");
	save = new JMenuItem ("Save");
	open = new JMenuItem ("Open");
	exit = new JMenuItem ("Exit");
	font = new JMenuItem ("Font");
	zoom = new JMenuItem ("Zoom");

	// Create actionListeners for menu items
	newWindow.addActionListener (this);
	save.addActionListener (this);
	open.addActionListener (this);
	exit.addActionListener (this);
	font.addActionListener (this);
	zoom.addActionListener (this);

	// Create submenu items
	font1 = new JMenuItem ("SansSerif");
	font2 = new JMenuItem ("Arial");
	font3 = new JMenuItem ("Times New Roman");
	font4 = new JMenuItem ("Comic Sans MS");
	font5 = new JMenuItem ("DialogInput");
	zoomIn = new JMenuItem ("Zoom in");
	zoomOut = new JMenuItem ("Zoom out");
	bold = new JMenuItem ("Bold");
	italic = new JMenuItem ("Italic");
	boldItalic = new JMenuItem ("Bold Italic");
	plain = new JMenuItem ("Plain");

	// Create submenu actionListeners
	font1.addActionListener (this);
	font2.addActionListener (this);
	font3.addActionListener (this);
	font4.addActionListener (this);
	font5.addActionListener (this);
	zoomIn.addActionListener (this);
	zoomOut.addActionListener (this);
	bold.addActionListener (this);
	italic.addActionListener (this);
	boldItalic.addActionListener (this);
	plain.addActionListener (this);

	// Add submenu items to fileMenu
	fileMenu.add (newWindow);
	fileMenu.add (save);
	fileMenu.add (open);
	fileMenu.add (exit);

	// Add submenu items to editMenu
	editMenu.add (font1);
	editMenu.add (font2);
	editMenu.add (font3);
	editMenu.add (font4);
	editMenu.add (font5);
	editMenu.add (bold);
	editMenu.add (italic);
	editMenu.add (boldItalic);
	editMenu.add (plain);

	// Add submenu items to viewMenu
	viewMenu.add (zoomIn);
	viewMenu.add (zoomOut);

	// Add menus to the menu bar
	menuBar.add (fileMenu);
	menuBar.add (editMenu);
	menuBar.add (viewMenu);

	// Set the menu bar to the frame
	this.setJMenuBar (menuBar);

	// Set frame to be visible
	this.setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getSource () == newWindow)
	{
	    notepadArea.setText ("");
	}
	else if (e.getSource () == save)
	{
	    try
	    {
		FileWriter fw = new FileWriter ("message.txt");
		fw.write (notepadArea.getText ());
		fw.close ();
		JOptionPane.showMessageDialog (this, "File saved successfully!", "Message", JOptionPane.INFORMATION_MESSAGE);
	    }
	    catch (IOException exc)
	    {
		JOptionPane.showMessageDialog (this, "Error saving file: ", "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}
	else if (e.getSource () == open)
	{
	    try
	    {
		FileReader fr = new FileReader ("message.txt");
		BufferedReader br = new BufferedReader (fr);

		notepadArea.setText ("");

		String line;
		while ((line = br.readLine ()) != null)
		{
		    //I searched on google for how to add text to a textArea without replacing what was already there and i learned the append command
		    notepadArea.append (line + "\n");
		}
		JOptionPane.showMessageDialog (this, "File opened successfully!", "Message", JOptionPane.INFORMATION_MESSAGE);
	    }
	    catch (IOException exc)
	    {
		JOptionPane.showMessageDialog (this, "Error opening file: ", "Error", JOptionPane.ERROR_MESSAGE);
	    }
	}


	else if (e.getSource () == font1)
	{
	    currentFont = "SansSerif";
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == font2)
	{
	    currentFont = "Arial";
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == font3)
	{
	    currentFont = "Times New Roman";
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == font4)
	{
	    currentFont = "Comic Sans MS";
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == font5)
	{
	    currentFont = "DialogInput";
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == zoomIn)
	{
	    fontSize += 2; // Increase font size
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	}
	else if (e.getSource () == zoomOut)
	{
	    if (fontSize > 6)
	    {
		fontSize -= 2; // Decrease font size
		notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));
	    }
	}
	else if (e.getSource () == bold)
	{
	    notepadArea.setFont (new Font (currentFont, Font.BOLD, fontSize));

	}
	else if (e.getSource () == italic)
	{
	    notepadArea.setFont (new Font (currentFont, Font.ITALIC, fontSize));

	}
	else if (e.getSource () == boldItalic)
	{
	    notepadArea.setFont (new Font (currentFont, Font.BOLD | Font.ITALIC, fontSize));

	}
	else if (e.getSource () == plain)
	{
	    notepadArea.setFont (new Font (currentFont, Font.PLAIN, fontSize));

	}
	else if (e.getSource () == exit)
	{
	    //I researched to figure out how to close the notepad program without closing the entire project
	    this.dispose ();
	}
    }
}



