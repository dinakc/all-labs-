import java.util.UUID;

public abstract class Creature implements TurnTaker {
    private final String id;
    protected String name;
    protected String species;
    protected int energy;
    protected Tile tile;

    // Overloaded constructors
    public Creature(String name, String species) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.species = species;
        this.energy = 10;
    }

    public Creature(String species) {
        this(species, species); // default name = species
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }

    public void setTile(Tile tile) { this.tile = tile; }

    // Overloaded method example
    public void changeEnergy(int delta) {
        energy += delta;
    }
    public void changeEnergy(int delta, int min, int max) {
        energy += delta;
        if (energy < min) energy = min;
        if (energy > max) energy = max;
    }

    public boolean isAlive() {
        return energy > 0;
    }

    // Can be overridden by subclasses
    public String describe() {
        return getClass().getSimpleName() + "(" + species + ", energy=" + energy + ")";
    }
}
