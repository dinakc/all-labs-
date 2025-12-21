package simulation;

public class Plant extends Creature {

    public Plant(String species) {
        super(species);
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        // Plants gain from water+nutrients
        int gain = (tile.getWater() + tile.getNutrients()) / 4;
        changeEnergy(gain - 1); // small upkeep

        // Simple reproduction: if strong + tile has nutrients, spawn new plant
        if (energy >= 12 && tile.getNutrients() >= 4 && tile.countCreaturesOfType(Plant.class) < 8) {
            tile.addCreature(new Plant(species));
            tile.addNutrients(-2);
            changeEnergy(-4);
        }
    }
}
