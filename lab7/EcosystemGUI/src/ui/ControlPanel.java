package ui;

import simulation.World;
import simulation.JsonWorldLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ControlPanel extends JPanel {

    private final Timer timer;
    private World world;
    private final LogPanel log;
    private final Runnable refreshUI;
    private final String initialFile;

    public ControlPanel(World world, LogPanel log, Runnable refreshUI, String initialFile) {
        this.world = world;
        this.log = log;
        this.refreshUI = refreshUI;
        this.initialFile = initialFile;

        setLayout(new FlowLayout());

        JButton stepBtn = new JButton("Step");
        JButton playBtn = new JButton("Play");
        JButton resetBtn = new JButton("Reset");
        JButton loadBtn = new JButton("Load");

        // Timer = Play button behavior
        timer = new Timer(800, (ActionEvent e) -> doStep());

        stepBtn.addActionListener(e -> doStep());

        playBtn.addActionListener(e -> {
            if (timer.isRunning()) {
                timer.stop();
                playBtn.setText("Play");
            } else {
                timer.start();
                playBtn.setText("Pause");
            }
        });

        resetBtn.addActionListener(e -> resetWorld());

        loadBtn.addActionListener(e -> loadWorld());

        add(stepBtn);
        add(playBtn);
        add(resetBtn);
        add(loadBtn);
    }

    private void doStep() {
        world.takeTurn();
        log.append("World advanced one turn");
        refreshUI.run();
    }

    private void resetWorld() {
        try {
            world = JsonWorldLoader.load(initialFile);
            log.append("World reset to initial state");
            refreshUI.run();
        } catch (Exception ex) {
            log.append("Reset failed: " + ex.getMessage());
        }
    }

    private void loadWorld() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                world = JsonWorldLoader.load(chooser.getSelectedFile().getPath());
                log.append("Loaded world from file");
                refreshUI.run();
            } catch (Exception ex) {
                log.append("Load failed: " + ex.getMessage());
            }
        }
    }

    public World getWorld() {
        return world;
    }
}
