
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class testSwing extends JFrame {
    private JButton button;
    private JLabel label;
    private JLabel imageLabel;
    private String imagePath = "";// Set the path to your image here

    public testSwing() {
        setTitle("Testing Swing Capabilities for Showing Images and Text");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        

        button = new JButton("Click Me");
        label = new JLabel("Hello, Swing!");
        imageLabel = new JLabel("Click for text and image");
        // Set the initial image (optional) and display "Button Clicked!" when the button is clicked
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked!");
                imageLabel.setText("");
                imageLabel.setIcon(new ImageIcon(new ImageIcon(imagePath).getImage().getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH)));
            }
        });
        //Add a key listener to the button to listen for key events and update the label text accordingly
        button.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                //label.setText(e.getKeyChar()+"");
            }
            //Set the label text to the character of the key pressed when a key is pressed
            @Override
            public void keyPressed(KeyEvent e) {
                // Handle key press event
                String keyChar = e.getKeyChar()+"";
                label.setText(keyChar);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // Handle key release event
            }
        });

        add(button);
        add(label);
        add(imageLabel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new testSwing().setVisible(true);
            }
        });
    }
    
}
