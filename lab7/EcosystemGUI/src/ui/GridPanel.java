package ui;

import simulation.World;
import simulation.Tile;

import javax.swing.*;
import java.awt.*;

public class GridPanel extends JPanel {

    private final JButton[][] buttons;
    private final World world;
    private SidebarPanel sidebar;
    private LogPanel log;

    public GridPanel(World world) {
        this.world = world;
        int rows = world.getHeight();
        int cols = world.getWidth();

        setLayout(new GridLayout(rows, cols));
        buttons = new JButton[rows][cols];

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                JButton btn = new JButton();
                int fx = x;
                int fy = y;

                btn.addActionListener(e -> {
                    Tile tile = world.getTile(fx, fy);
                    sidebar.displayTile(tile);
                });

                buttons[y][x] = btn;
                add(btn);
            }
        }
    }

    public void setSidebar(SidebarPanel sidebar) {
        this.sidebar = sidebar;
    }

    public void setLog(LogPanel log) {
        this.log = log;
    }
}
