import javax.swing.*;
class Login{
    public static void main(String[] args){
        JFrame f=new JFrame();
        JTextField u=new JTextField();
        JPasswordField p=new JPasswordField();
        JButton b=new JButton("Login");
        JLabel l=new JLabel();
        u.setBounds(50,50,100,30);
        p.setBounds(50,100,100,30);
        b.setBounds(50,150,100,30);
        l.setBounds(50,200,200,30);
        f.add(u);f.add(p);f.add(b);f.add(l);
        b.addActionListener(e->{
            if(u.getText().equals("admin") && new String(p.getPassword()).equals("admin"))
                l.setText("Access Granted");
            else l.setText("Access Denied");
        });
        f.setSize(300,300);f.setLayout(null);f.setVisible(true);
    }
}