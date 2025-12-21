package ui;

import simulation.Tile;

import javax.swing.*;

public class SidebarPanel extends JPanel {

    private final JTextArea info;

    public SidebarPanel() {
        info = new JTextArea(20, 20);
        info.setEditable(false);
        add(new JScrollPane(info));
    }

    public void displayTile(Tile tile) {
        if (tile == null) return;

        StringBuilder sb = new StringBuilder();
        sb.append("Water: ").append(tile.getWater()).append("\n");
        sb.append("Temp: ").append(tile.getTemperature()).append("\n");
        sb.append("Nutrients: ").append(tile.getNutrients()).append("\n");
        sb.append("Creatures:\n");

        tile.getCreatures().forEach(c ->
            sb.append("- ").append(c.describe()).append("\n")
        );

        info.setText(sb.toString());
    }
}
