import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private JLabel imageLabel, textLabel;
    private ButtonGroup group;

    public RadioButtonDemo() {
        setTitle("Animal Selector");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Create radio buttons
        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Group so only one can be selected
        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        // Add listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // Add buttons to frame
        add(birdButton);
        add(catButton);
        add(dogButton);
        add(rabbitButton);
        add(pigButton);

        // Image display
        imageLabel = new JLabel();
        add(imageLabel);

        // Text label
        textLabel = new JLabel("Select an animal");
        add(textLabel);

        // Window setup
        setSize(720, 1080);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selected = e.getActionCommand();
        ImageIcon icon = null;

        switch (selected) {
            case "Bird":
                icon = new ImageIcon("Bird.jpg");
                break;
            case "Cat":
                icon = new ImageIcon("Cat.jpg");
                break;
            case "Dog":
                icon = new ImageIcon("Dog.jpg");
                break;
            case "Rabbit":
                icon = new ImageIcon("Rabbit.jpg");
                break;
            case "Pig":
                icon = new ImageIcon("Pig.jpg");
                break;
        }

        // Update image and text
        imageLabel.setIcon(icon);
        textLabel.setText("You selected: " + selected);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
