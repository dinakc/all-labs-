import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class HelloGUI {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Hello GUI");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("", SwingConstants.CENTER);

        JButton button = new JButton("Greet");

        String[] greetings = {
            "Hello!",
            "Hi there!",
            "Welcome!",
            "Good to see you!",
            "Greetings!"
        };

        Random rand = new Random();

        button.addActionListener(e -> {
            int index = rand.nextInt(greetings.length);
            label.setText(greetings[index]);
        });

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);
        frame.add(button, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
