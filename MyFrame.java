import javax.swing.*;
import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Color;

public class MyFrame extends JFrame{

//MyFrame is the subclass or child class; JFrame is the parent class or super class

MyFrame(){
    //JFrame = a GUI window to add components to
		this.setLayout(null);
		JButton button = new JButton();
		button.setText("Hello, I'm a button!");
		button.setBounds(125, 200, 250, 100);
		this.setSize(500, 500);
		this.setTitle("Window");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setVisible(true);
		this.getContentPane().setBackground(Color.gray);
		this.add(button);



		

}
	}	
