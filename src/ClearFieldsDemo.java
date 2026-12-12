// Group: Fantastic Ninja Turtles
// Members: Cassandra Faith A. Ebcas, Marc Cabanlas, Avril Celesios,
//          Aubrey Gel Patindol, Hannah Tabuan
// Section: IT2R6
// Part: Clear Fields - Avril Celesios

import javax.swing.*;
import java.awt.*;

public class ClearFieldsDemo {

    // Input fields (use the same names as the group's GUI when merging)
    static JTextField txtName = new JTextField(15);
    static JTextField txtCourse = new JTextField(15);
    static JTextField txtYear = new JTextField(15);

    // MY PART: clears all input fields
    public static void clearFields() {
        txtName.setText("");
        txtCourse.setText("");
        txtYear.setText("");
        txtName.requestFocus(); // cursor goes back to the first field
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Clear Fields Demo");
        frame.setLayout(new GridLayout(4, 2, 5, 5));

        frame.add(new JLabel("Student Name:"));
        frame.add(txtName);
        frame.add(new JLabel("Course:"));
        frame.add(txtCourse);
        frame.add(new JLabel("Year Level:"));
        frame.add(txtYear);

        JButton btnClear = new JButton("Clear Fields");
        btnClear.addActionListener(e -> clearFields());
        frame.add(btnClear);

        frame.setSize(350, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
