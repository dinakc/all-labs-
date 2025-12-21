public class SeedReproduction implements ReproductionStrategy {
    @Override
    public String name() { return "seeds"; }

    @Override
    public int reproduce(Plant plant, Tile tile) {
        if (tile.getNutrients() < 3) return 0;
        if (tile.countCreaturesOfType(Plant.class) > 6) return 0;

        Plant baby = Plant.createFromSpecies(plant.getSpecies());
        baby.changeEnergy(5);
        tile.addCreature(baby);
        tile.addNutrients(-1);
        return 1;
    }
}
