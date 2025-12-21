package simulation;

public class Bird extends Creature {

    public Bird(String species) {
        super(species);
        this.energy = 15;
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        // Birds lose energy each turn
        changeEnergy(-2);

        // Birds do better if lots of plants exist in the tile
        int plants = tile.countCreaturesOfType(Plant.class);
        if (plants >= 3) changeEnergy(+1);
    }
}
