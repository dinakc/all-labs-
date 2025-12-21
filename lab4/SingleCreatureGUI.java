import java.awt.*;
import javax.swing.*;

public class SingleCreatureGUI {

    private static Creature creature = new Creature("Dragon", 500, "Green");

    public static void main(String[] args) {
        JFrame frame = new JFrame("Single Creature");
        frame.setSize(600, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField(creature.getName());
        JTextField weightField = new JTextField(String.valueOf(creature.getWeight()));
        JTextField colorField = new JTextField(creature.getColor());

        JTextArea display = new JTextArea(creature.toString());
        display.setEditable(false);

        JButton saveButton = new JButton("Save");
        JButton growlButton = new JButton("Growl");

        saveButton.addActionListener(e -> {
            creature.setName(nameField.getText());
            creature.setWeight(Integer.parseInt(weightField.getText()));
            creature.setColor(colorField.getText());
            display.setText(creature.toString());
        });

        growlButton.addActionListener(e ->
            System.out.println(creature.getName() + " growls!")
        );

        JPanel left = new JPanel(new GridLayout(3, 2));
        left.add(new JLabel("Name:"));
        left.add(nameField);
        left.add(new JLabel("Weight:"));
        left.add(weightField);
        left.add(new JLabel("Color:"));
        left.add(colorField);

        JPanel bottom = new JPanel();
        bottom.add(saveButton);
        bottom.add(growlButton);

        frame.setLayout(new BorderLayout());
        frame.add(left, BorderLayout.WEST);
        frame.add(new JScrollPane(display), BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}

