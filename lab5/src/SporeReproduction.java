public class SporeReproduction implements ReproductionStrategy {
    @Override
    public String name() { return "spores"; }

    @Override
    public int reproduce(Plant plant, Tile tile) {
        if (tile.getWater() < 3) return 0;
        if (tile.countCreaturesOfType(Plant.class) > 8) return 0;

        Plant baby = Plant.createFromSpecies(plant.getSpecies());
        baby.changeEnergy(3);
        tile.addCreature(baby);
        tile.addWater(-1);
        return 1;
    }
}
