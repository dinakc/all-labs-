package main;

import ui.*;
import simulation.*;

import javax.swing.*;
import java.awt.*;

public class EcosystemGUI {

    private static final String INITIAL_FILE = "data/world.json";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EcosystemGUI().start());
    }

    private void start() {
        JFrame frame = new JFrame("Ecosystem Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 650);

        LogPanel log = new LogPanel();
        SidebarPanel sidebar = new SidebarPanel();

        World world;
        try {
            world = JsonWorldLoader.load(INITIAL_FILE);
            log.append("Loaded initial world");
        } catch (Exception e) {
            log.append("Failed to load initial world");
            world = new World(10, 10);
        }

        GridPanel grid = new GridPanel(world);
        grid.setSidebar(sidebar);
        grid.setLog(log);

        Runnable refreshUI = grid::repaint;

        ControlPanel controls =
                new ControlPanel(world, log, refreshUI, INITIAL_FILE);

        frame.setLayout(new BorderLayout());
        frame.add(controls, BorderLayout.NORTH);
        frame.add(grid, BorderLayout.CENTER);
        frame.add(sidebar, BorderLayout.EAST);
        frame.add(log, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
