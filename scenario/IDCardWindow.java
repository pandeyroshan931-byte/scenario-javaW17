package scenario;

import javax.swing.*;

public class IDCardWindow extends JFrame {

    public IDCardWindow(Student student) {

        setTitle("ID Card");
        setSize(450, 300);
        setLocationRelativeTo(null);   // center screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel(student.getDetails(), JLabel.CENTER);
        add(label);

        setVisible(true);
    }
}
