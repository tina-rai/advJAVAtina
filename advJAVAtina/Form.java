import javax.swing.*;

class Form {
    public static void main(String[] args) {
        JFrame f = new JFrame("Student Form");

        JLabel l1 = new JLabel("First Name:");
        JLabel l2 = new JLabel("Last Name:");
        JLabel l3 = new JLabel("Age:");
        JLabel l4 = new JLabel("Gender:");
        JLabel l5 = new JLabel("Faculty:");
        JLabel l6 = new JLabel("Semester:");
        JLabel l7 = new JLabel("Remarks:");

        JTextField fn = new JTextField();
        JTextField ln = new JTextField();
        JTextField age = new JTextField();

        JRadioButton m = new JRadioButton("Male");
        JRadioButton fe = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(m); bg.add(fe);

        String faculties[] = {"BSc CSIT","BCA","BBA","BIT"};
        JComboBox<String> cb1 = new JComboBox<>(faculties);

        String sem[] = {"1","2","3","4","5","6","7","8"};
        JComboBox<String> cb2 = new JComboBox<>(sem);

        JTextArea ta = new JTextArea();

        JButton submit = new JButton("Submit");

        // Set bounds
        l1.setBounds(30,30,100,25); fn.setBounds(150,30,150,25);
        l2.setBounds(30,70,100,25); ln.setBounds(150,70,150,25);
        l3.setBounds(30,110,100,25); age.setBounds(150,110,150,25);

        l4.setBounds(30,150,100,25);
        m.setBounds(150,150,70,25);
        fe.setBounds(220,150,80,25);

        l5.setBounds(30,190,100,25); cb1.setBounds(150,190,150,25);
        l6.setBounds(30,230,100,25); cb2.setBounds(150,230,150,25);

        l7.setBounds(30,270,100,25); ta.setBounds(150,270,200,80);

        submit.setBounds(150,370,100,30);

        f.add(l1); f.add(fn);
        f.add(l2); f.add(ln);
        f.add(l3); f.add(age);
        f.add(l4); f.add(m); f.add(fe);
        f.add(l5); f.add(cb1);
        f.add(l6); f.add(cb2);
        f.add(l7); f.add(ta);
        f.add(submit);

        f.setSize(400,450);
        f.setLayout(null);
        f.setVisible(true);
    }
}