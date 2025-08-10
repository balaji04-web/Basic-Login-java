import java.io.*;
import java.util.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class TD1 extends JFrame
{
JLabel l1;

TD1()
{
l1=new JLabel("WELCOME BACK BOSS...... ");
l1.setBounds(50,25,150,100);

addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent w)
{
System.exit(0);
}
});

add(l1);
setSize(500,500);
setLayout(null);
setTitle("Welcome page");
setVisible(true);
}
}

public class TD extends JFrame implements ActionListener
{
JLabel l1;
JLabel l2;
JTextField tf;
JTextField tf1;
JButton b1;
JButton b2;
String Name="Balaji";
String Password="balaji040305";
TD()
{
l1=new JLabel("Enter The UserName : ");
l1.setBounds(50,25,150,100);
tf=new JTextField();
tf.setBounds(180,65,100,20);
l2=new JLabel("Enter The Password : ");
l2.setBounds(50,75,150,100);
tf1=new JTextField();
tf1.setBounds(180,115,100,20);
b1=new JButton("LOGIN");
b1.setBounds(50,165,230,25);
b2=new JButton("RESET");
b2.setBounds(50,200,230,25);

addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent w)
{
System.exit(0);
}
});

b1.addActionListener(this);
b2.addActionListener(this);
add(l1);
add(tf);
add(l2);
add(tf1);
add(b1);
add(b2);

setSize(500,500);
setLayout(null);
setTitle("Login Page");
setVisible(true);
}

public void actionPerformed(ActionEvent e)
{
if(b1==e.getSource())
{
if(tf.getText().equals(Name) && tf1.getText().equals(Password))
{
TD1 t1=new TD1();
}
else
{
tf.setText("ERROR!!!");
tf1.setText("ERROR!!!");
}
}
if(b2==e.getSource())
{
tf.setText("");
tf1.setText("");
}
}
public static void main(String args[])
{
TD t=new TD();
}
}
