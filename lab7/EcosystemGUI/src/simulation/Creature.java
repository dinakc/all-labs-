package simulation;

import java.util.UUID;

/**
 * Base class for anything that can live inside a Tile.
 * Plants and animals should extend this.
 */
public abstract class Creature implements TurnTaker {

    private final String id;
    protected String species;
    protected int energy;
    protected Tile tile;

    public Creature(String species) {
        this.id = UUID.randomUUID().toString();
        this.species = species;
        this.energy = 10;
    }

    public String getId() {
        return id;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public void setTile(Tile tile) {
        this.tile = tile;
    }

    public boolean isAlive() {
        return energy > 0;
    }

    public void changeEnergy(int delta) {
        energy += delta;
    }

    /** Used by the sidebar to show info about this creature */
    public String describe() {
        return getClass().getSimpleName() + "(" + species + ", energy=" + energy + ")";
    }
}

