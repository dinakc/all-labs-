package simulation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Tile implements TurnTaker {

    private final ArrayList<Creature> creatures = new ArrayList<>();
    private int water;
    private int temperature;
    private int nutrients;

    public Tile(int water, int temperature, int nutrients) {
        this.water = water;
        this.temperature = temperature;
        this.nutrients = nutrients;
    }

    public int getWater() { return water; }
    public int getTemperature() { return temperature; }
    public int getNutrients() { return nutrients; }

    public void addWater(int delta) { water = Math.max(0, water + delta); }
    public void addNutrients(int delta) { nutrients = Math.max(0, nutrients + delta); }

    public List<Creature> getCreatures() { return creatures; }

    public void addCreature(Creature c) {
        c.setTile(this);
        creatures.add(c);
    }

    public <T> int countCreaturesOfType(Class<T> clazz) {
        int count = 0;
        for (Creature c : creatures) {
            if (clazz.isInstance(c)) count++;
        }
        return count;
    }

    @Override
    public void takeTurn() {
        // Each creature takes a turn
        for (Creature c : new ArrayList<>(creatures)) {
            c.takeTurn();
        }

        // Remove dead creatures
        Iterator<Creature> it = creatures.iterator();
        while (it.hasNext()) {
            if (!it.next().isAlive()) it.remove();
        }

        // Simple environment drift
        addWater(-1);
        addNutrients(-1);
    }
}
