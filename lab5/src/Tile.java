import java.util.ArrayList;
import java.util.Iterator;

public class Tile implements TurnTaker {

    private final ArrayList<Creature> creatures;
    private int water;
    private int temperature;
    private int nutrients;

    public Tile(int water, int temperature, int nutrients) {
        this.creatures = new ArrayList<>();
        this.water = water;
        this.temperature = temperature;
        this.nutrients = nutrients;
    }

    public int getWater() { return water; }
    public int getTemperature() { return temperature; }
    public int getNutrients() { return nutrients; }

    public void addWater(int delta) { water = Math.max(0, water + delta); }
    public void addNutrients(int delta) { nutrients = Math.max(0, nutrients + delta); }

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

    public ArrayList<Creature> getCreatures() {
        return creatures;
    }

    @Override
    public void takeTurn() {
        // each creature takes a turn
        for (Creature c : new ArrayList<>(creatures)) {
            c.takeTurn();
        }

        // cleanup dead
        Iterator<Creature> it = creatures.iterator();
        while (it.hasNext()) {
            Creature c = it.next();
            if (!c.isAlive()) it.remove();
        }

        // simple environment drift
        nutrients = Math.max(0, nutrients - 1);
        water = Math.max(0, water - 1);
    }
}
