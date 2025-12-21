package simulation;

import ui.LogPanel;

public class WorldController {

    private final World world;
    private final LogPanel log;

    public WorldController(World world, LogPanel log) {
        this.world = world;
        this.log = log;
    }

    public void nextTurn() {
        world.takeTurn();
        log.append("World advanced one turn.");
    }
}
