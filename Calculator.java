import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener
{
    JPanel contentPanel;
    JTextField display;
    double firstNumber, secondNumber, result;
    String operator;


    public static void main (String[] args)
    {
	new Calculator ();
    }


    public Calculator ()
    {
	this.setSize (300, 400);
	contentPanel = (JPanel) this.getContentPane ();
	contentPanel.setLayout (new BorderLayout ());
	contentPanel.setBackground (new Color (192, 192, 192)); // Light gray background



	display = new JTextField ();
	display.setEditable (false);
	display.setBackground (new Color (48, 48, 48));
	display.setForeground (Color.WHITE);
	display.setFont (new Font ("Tahoma", Font.PLAIN, 16));
	contentPanel.add (display, BorderLayout.NORTH);
	display.setBackground (new Color (240, 240, 240));
	display.setForeground (Color.BLACK);


	JPanel buttonPanel = new JPanel ();
	buttonPanel.setLayout (new GridLayout (4, 4, 5, 5));

	String[] buttonTexts = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "C", "0", "=", "+"};
	JButton[] buttons = new JButton [16];

	for (int count = 0 ; count < buttonTexts.length ; count++)
	{
	    buttons [count] = new JButton (buttonTexts [count]);
	    buttons [count].setFont (new Font ("Tahoma", Font.PLAIN, 14));
	    buttons [count].addActionListener (this);

	    if (buttonTexts [count].equals ("/") || buttonTexts [count].equals ("*") || buttonTexts [count].equals ("-") || buttonTexts [count].equals ("+") || buttonTexts [count].equals ("="))
	    {
		buttons [count].setBackground (new Color (184, 184, 184));
		buttons [count].setForeground (Color.BLACK);
	    }
	    else if (buttonTexts [count].equals ("C"))
	    {
		buttons [count].setBackground (new Color (255, 255, 255));
		buttons [count].setForeground (Color.BLACK);
	    }
	    else
	    {
		buttons [count].setBackground (new Color (220, 220, 220));
		buttons [count].setForeground (Color.BLACK);
	    }

	    buttonPanel.add (buttons [count]);
	}

	buttonPanel.setBackground (new Color (192, 192, 192));
	contentPanel.add (buttonPanel, BorderLayout.CENTER);
	setVisible (true);
    }


    public void actionPerformed (ActionEvent e)
    {
	try
	{
	    String command = e.getActionCommand ();

	    if (isNumber (command))
	    {
		display.setText (display.getText () + command);
	    }
	    else if (isOperator (command))
	    {
		firstNumber = Double.parseDouble (display.getText ());
		operator = command;
		display.setText ("");
	    }
	    else if (command.equals ("="))
	    {
		secondNumber = Double.parseDouble (display.getText ());
		calculateResult ();
		display.setText ("" + result);
	    }
	    else if (command.equals ("C"))
	    {
		display.setText ("");
		firstNumber = secondNumber = result = 0;
		operator = "";
	    }
	}
	catch (NumberFormatException exc)
	{
	    display.setText ("Enter a number");
	}
    }


    public boolean isNumber (String command)
    {
	return command.equals ("0") || command.equals ("1") || command.equals ("2") || command.equals ("3") || command.equals ("4") || command.equals ("5") || command.equals ("6") || command.equals ("7") || command.equals ("8") || command.equals ("9");
    }


    public boolean isOperator (String command)
    {
	return command.equals ("+") || command.equals ("-") || command.equals ("*") || command.equals ("/");
    }


    public void calculateResult ()
    {
	if (operator.equals ("+"))
	{
	    result = firstNumber + secondNumber;
	}
	else if (operator.equals ("-"))
	{
	    result = firstNumber - secondNumber;
	}
	else if (operator.equals ("*"))
	{
	    result = firstNumber * secondNumber;
	}
	else if (operator.equals ("/"))
	{
	    result = firstNumber / secondNumber;
	}
    }
}
