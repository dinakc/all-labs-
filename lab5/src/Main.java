public class Main {

    public static void main(String[] args) throws Exception {

        // Define plant species (static registry + definition string)
        Plant.defineSpecies("Pine", "seasonal=false;woody=true;evergreen=true;canflower=false;habit=tall;repro=seeds");
        Plant.defineSpecies("Ivy", "seasonal=false;woody=false;evergreen=true;canflower=true;habit=climber;repro=cloning,seeds");
        Plant.defineSpecies("Moss", "seasonal=true;woody=false;evergreen=false;canflower=false;habit=mosstiny;repro=spores");

        // Define animal species
        Bird.defineSpecies("Sparrow", "canfly=true;vision=6");
        Mammal.defineSpecies("Rabbit", "fur=4;warmblooded=true");
        Fish.defineSpecies("Trout", "gills=6");

        // Load world from JSON (in lab-05/data/world.json)
        World world = JsonWorldLoader.load("lab-05/data/world.json");

        // Run 100 turns (as required)
        for (int turn = 1; turn <= 100; turn++) {
            world.takeTurn();

            // Small console print each 10 turns (optional but helpful)
            if (turn % 10 == 0) {
                System.out.println("=== Turn " + turn + " ===");
                printSummary(world);
            }
        }
    }

    private static void printSummary(World world) {
        for (int y = 0; y < world.getHeight(); y++) {
            for (int x = 0; x < world.getWidth(); x++) {
                Tile t = world.getTile(x, y);
                if (t == null) continue;
                System.out.println("Tile(" + x + "," + y + ") water=" + t.getWater()
                        + " temp=" + t.getTemperature()
                        + " nutrients=" + t.getNutrients()
                        + " creatures=" + t.getCreatures().size());
            }
        }
    }
}
