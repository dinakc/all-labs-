import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class MultipleCreatureGUI {

    private static ArrayList<Creature> creatures = new ArrayList<>();
    private static JList<Creature> list;
    private static Creature current;

    public static void main(String[] args) {
        creatures.add(new Creature("Dragon", 500, "Green"));
        creatures.add(new Creature("Goblin", 40, "Gray"));
        creatures.add(new Creature("Phoenix", 12, "Red"));

        JFrame frame = new JFrame("Multiple Creatures");
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        list = new JList<>(creatures.toArray(new Creature[0]));

        JTextField nameField = new JTextField();
        JTextField weightField = new JTextField();
        JTextField colorField = new JTextField();

        JTextArea display = new JTextArea();
        display.setEditable(false);

        list.addListSelectionListener(e -> {
            current = list.getSelectedValue();
            if (current != null) {
                nameField.setText(current.getName());
                weightField.setText(String.valueOf(current.getWeight()));
                colorField.setText(current.getColor());
                display.setText(current.toString());
            }
        });

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> {
            current.setName(nameField.getText());
            current.setWeight(Integer.parseInt(weightField.getText()));
            current.setColor(colorField.getText());
            display.setText(current.toString());
        });

        JPanel fields = new JPanel(new GridLayout(3, 2));
        fields.add(new JLabel("Name:"));
        fields.add(nameField);
        fields.add(new JLabel("Weight:"));
        fields.add(weightField);
        fields.add(new JLabel("Color:"));
        fields.add(colorField);

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(list), BorderLayout.WEST);
        frame.add(fields, BorderLayout.CENTER);
        frame.add(new JScrollPane(display), BorderLayout.EAST);
        frame.add(saveButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
