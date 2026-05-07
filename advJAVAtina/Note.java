import javax.swing.*;
import java.awt.event.*;
import java.io.*;

class Note {
    public static void main(String[] args) {
        JFrame f = new JFrame("Notepad");
        JTextArea ta = new JTextArea();

        JButton n = new JButton("New");
        JButton o = new JButton("Open");
        JButton s = new JButton("Save");
        JButton e = new JButton("Exit");

        n.setBounds(10,10,80,30);
        o.setBounds(100,10,80,30);
        s.setBounds(190,10,80,30);
        e.setBounds(280,10,80,30);

        ta.setBounds(10,50,350,300);

        f.add(n); f.add(o); f.add(s); f.add(e); f.add(ta);

        // NEW
        n.addActionListener(a -> ta.setText(""));

        // OPEN
        o.addActionListener(a -> {
            try {
                FileReader fr = new FileReader("file.txt");
                BufferedReader br = new BufferedReader(fr);
                ta.read(br, null);
                br.close();
            } catch(Exception ex){}
        });

        // SAVE
        s.addActionListener(a -> {
            try {
                FileWriter fw = new FileWriter("file.txt");
                fw.write(ta.getText());
                fw.close();
            } catch(Exception ex){}
        });

        // EXIT
        e.addActionListener(a -> System.exit(0));

        f.setSize(400,400);
        f.setLayout(null);
        f.setVisible(true);
    }
}