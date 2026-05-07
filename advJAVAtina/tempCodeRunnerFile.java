import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
class BorderDemo{
    public static void main(String[] args){
        JFrame f=new JFrame();
        f.add(new JButton("North"),BorderLayout.NORTH);
        f.add(new JButton("South"),BorderLayout.SOUTH);
        f.add(new JButton("East"),BorderLayout.EAST);
        f.add(new JButton("West"),BorderLayout.WEST);
        f.add(new JButton("Center"),BorderLayout.CENTER);
        f.setSize(300,300);f.setVisible(true);
    }
}