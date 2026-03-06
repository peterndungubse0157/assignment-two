import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Assignment extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    ImageIcon birdIcon = new ImageIcon("bird.png");
    ImageIcon catIcon = new ImageIcon("cat.png");
    ImageIcon dogIcon = new ImageIcon("dog.png");
    ImageIcon rabbitIcon = new ImageIcon("rabbit.png");
    ImageIcon pigIcon = new ImageIcon("pig.png");

    public Assignment() {

        setTitle("RadioButtonDemo");
        setSize(500,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group buttons
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Panel for buttons
        JPanel panel = new JPanel(new GridLayout(5,1));
        panel.add(bird);
        panel.add(cat);
        panel.add(dog);
        panel.add(rabbit);
        panel.add(pig);

        // Image label
        imageLabel = new JLabel(pigIcon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        pig.setSelected(true);

        add(panel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        // Add listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if(source == bird) imageLabel.setIcon(birdIcon);
        else if(source == cat) imageLabel.setIcon(catIcon);
        else if(source == dog) imageLabel.setIcon(dogIcon);
        else if(source == rabbit) imageLabel.setIcon(rabbitIcon);
        else if(source == pig) imageLabel.setIcon(pigIcon);
    }

    public static void main(String[] args) {
        new Assignment();
    }
}
