import javax.swing.*;
import java.awt.event.*;
class Multiply{
    public static void main(String[] args) {
        JFrame f=new JFrame();
        JTextField t1=new JTextField(),t2=new JTextField(),t3=new JTextField();
        JButton b=new JButton("Multiply");
        t1.setBounds(50,50,100,30);
        t2.setBounds(50,100,100,30);
        t3.setBounds(50,200,100,30);
        b.setBounds(50,150,100,30);
        f.add(t1);f.add(t2);f.add(t3);f.add(b);
        b.addActionListener(e->{
            int a=Integer.parseInt(t1.getText());
            int c=Integer.parseInt(t2.getText());
            t3.setText(String.valueOf(a*c));
        });
        f.setSize(300,300);f.setLayout(null);f.setVisible(true);
    }
}