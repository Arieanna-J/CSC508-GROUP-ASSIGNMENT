import javax.swing.*;
import java.awt.*;
import java.io.*; // text-file handling

public class Main {
    public static void main(String[] args) {
        String name;
        int age;
        
        JOptionPane.showMessageDialog(null, "Hello testing");
        name = JOptionPane.showInputDialog("Enter Your Name Here: ");
        age = Integer.parseInt(JOptionPane.showInputDialog("Age: "));
        
        JOptionPane.showMessageDialog(null, "name " + name);
        
        // Create the main window
        JFrame frame = new JFrame("My BlueJ GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLayout(new FlowLayout());

        // Create components
        JLabel label = new JLabel("Hello, BlueJ!");
        JButton button = new JButton("Click Me");

        // Add an action when the button is clicked
        button.addActionListener(e -> label.setText("Button clicked!"));

        // Add components to the window
        frame.add(label);
        frame.add(button);

        // Make the window visible
        frame.setVisible(true);
    }
}
