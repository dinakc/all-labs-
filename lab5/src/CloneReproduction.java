public class CloneReproduction implements ReproductionStrategy {
    @Override
    public String name() { return "cloning"; }

    @Override
    public int reproduce(Plant plant, Tile tile) {
        if (plant.getEnergy() < 8) return 0;
        if (tile.countCreaturesOfType(Plant.class) > 10) return 0;

        Plant baby = Plant.createFromSpecies(plant.getSpecies());
        baby.changeEnergy(2);
        tile.addCreature(baby);
        plant.changeEnergy(-3);
        return 1;
    }
}
