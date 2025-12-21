import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.*;

public class CreaturesFromFileGUI {

    public static void main(String[] args) throws Exception {

        ProcessCreatureFile processor = new ProcessCreatureFile("creature-data.csv");
        ArrayList<Creature> creatures = processor.getCreatures();

        JFrame frame = new JFrame("Creatures From File");
        frame.setSize(900, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<Creature> model = new DefaultListModel<>();
        creatures.forEach(model::addElement);

        JList<Creature> list = new JList<>(model);

        JTextField name = new JTextField();
        JTextField weight = new JTextField();
        JTextField color = new JTextField();

        JTextArea display = new JTextArea();
        display.setEditable(false);

        JButton add = new JButton("Add");
        JButton remove = new JButton("Remove");
        JButton save = new JButton("Save");

        // When user selects a creature, populate fields + display
        list.addListSelectionListener(e -> {
            Creature selected = list.getSelectedValue();
            if (selected != null) {
                name.setText(selected.getName());
                weight.setText(String.valueOf(selected.getWeight()));
                color.setText(selected.getColor());
                display.setText(selected.toString());
            }
        });

        add.addActionListener(e -> {
            try {
                String n = name.getText().trim();
                int w = Integer.parseInt(weight.getText().trim());
                String c = color.getText().trim();

                processor.create(n, w, c);
                model.addElement(processor.getLast());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Weight must be a number.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Add failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        remove.addActionListener(e -> {
            try {
                int index = list.getSelectedIndex();
                if (index == -1) {
                    JOptionPane.showMessageDialog(frame, "Select a creature to remove.");
                    return;
                }

                processor.delete(index);
                model.remove(index);

                name.setText("");
                weight.setText("");
                color.setText("");
                display.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Remove failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        save.addActionListener(e -> {
            try {
                processor.save();
                JOptionPane.showMessageDialog(frame, "Saved to file!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Save failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(list), BorderLayout.WEST);
        frame.add(new JScrollPane(display), BorderLayout.EAST);

        // Simple middle panel for the text fields
        JPanel fields = new JPanel(new GridLayout(3, 2));
        fields.add(new JLabel("Name:"));
        fields.add(name);
        fields.add(new JLabel("Weight:"));
        fields.add(weight);
        fields.add(new JLabel("Color:"));
        fields.add(color);

        JPanel buttons = new JPanel(new GridLayout(1, 3));
        buttons.add(add);
        buttons.add(remove);
        buttons.add(save);

        frame.add(fields, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
