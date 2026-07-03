package radiobuttondemo;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("RadioButtonDemo");
        setSize(500,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        JPanel panel = new JPanel(new GridLayout(5,1));
        panel.add(bird);
        panel.add(cat);
        panel.add(dog);
        panel.add(rabbit);
        panel.add(pig);

        imageLabel = new JLabel();

        add(panel);
        add(imageLabel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String pet = "";
        String image = "";

        if (bird.isSelected()) {
            pet = "Bird";
            image = "images/bird.png";
        } else if (cat.isSelected()) {
            pet = "Cat";
            image = "images/cat.png";
        } else if (dog.isSelected()) {
            pet = "Dog";
            image = "images/dog.png";
        } else if (rabbit.isSelected()) {
            pet = "Rabbit";
            image = "images/rabbit.png";
        } else if (pig.isSelected()) {
            pet = "Pig";
            image = "images/pig.png";
        }

        imageLabel.setIcon(new ImageIcon(image));

        JOptionPane.showMessageDialog(this, "You selected: " + pet);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
