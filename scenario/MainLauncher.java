package scenario;

import javax.swing.*;

public class MainLauncher {

    public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {

    Student s1 = new Student("101", "Robert ", "Computing");
            Student s2 = new Student("102", "Albert Einstein", "Programming");

    IDCardWindow w1 = new IDCardWindow(s1);
    w1.setLocation(300, 200);   // position 1
    w1.setVisible(true);

    IDCardWindow w2 = new IDCardWindow(s2);
    w2.setLocation(800, 200);   // position 2
    w2.setVisible(true);
    });
    }
}
