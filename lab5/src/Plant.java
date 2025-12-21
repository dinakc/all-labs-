import java.util.*;

public class Plant extends Creature {

    public enum FlowerPhase { NONE, FLOWER, FRUIT }
    public enum GrowthHabit { GROUND_RUNNER, CLIMBER, TALL, SHORT_STOUT, MOSS_TINY }

    private boolean seasonal;     // flag
    private boolean woodyStem;    // flag
    private boolean evergreen;    // flag
    private boolean canFlower;    // flag
    private FlowerPhase flowerPhase;
    private GrowthHabit growthHabit;

    // composition: list of strategies
    private final List<ReproductionStrategy> reproduction;

    // static species registry: species -> definition string
    private static final Map<String, String> SPECIES_DEFS = new HashMap<>();

    // Overloaded constructors (and calls super)
    public Plant(String name, String species) {
        super(name, species);
        this.reproduction = new ArrayList<>();
        this.flowerPhase = FlowerPhase.NONE;
        this.growthHabit = GrowthHabit.SHORT_STOUT;
    }

    public Plant(String species) {
        super(species);
        this.reproduction = new ArrayList<>();
        this.flowerPhase = FlowerPhase.NONE;
        this.growthHabit = GrowthHabit.SHORT_STOUT;
    }

    public int getEnergy() { return energy; } // convenience
    public boolean isSeasonal() { return seasonal; }
    public boolean isWoodyStem() { return woodyStem; }
    public boolean isEvergreen() { return evergreen; }
    public boolean canFlower() { return canFlower; }
    public FlowerPhase getFlowerPhase() { return flowerPhase; }
    public GrowthHabit getGrowthHabit() { return growthHabit; }

    public void addReproduction(ReproductionStrategy strat) {
        reproduction.add(strat);
    }

    // Required: static method to define species; throws if already exists
    public static void defineSpecies(String speciesName, String definition) throws Exception {
        if (SPECIES_DEFS.containsKey(speciesName)) {
            throw new Exception("Species already exists: " + speciesName);
        }
        SPECIES_DEFS.put(speciesName, definition);
    }

    public static Plant createFromSpecies(String speciesName) {
        String def = SPECIES_DEFS.get(speciesName);
        if (def == null) {
            // fallback: generic plant
            Plant p = new Plant(speciesName);
            p.seasonal = true;
            p.woodyStem = false;
            p.evergreen = false;
            p.canFlower = false;
            p.growthHabit = GrowthHabit.SHORT_STOUT;
            p.addReproduction(new SeedReproduction());
            return p;
        }

        Plant p = new Plant(speciesName);
        applyDefinition(p, def);
        return p;
    }

    // species definition format: key=value;key=value;...
    private static void applyDefinition(Plant p, String def) {
        String[] parts = def.split(";");
        for (String part : parts) {
            String[] kv = part.trim().split("=");
            if (kv.length != 2) continue;
            String k = kv[0].trim().toLowerCase();
            String v = kv[1].trim().toLowerCase();

            switch (k) {
                case "seasonal" -> p.seasonal = v.equals("true");
                case "woody" -> p.woodyStem = v.equals("true");
                case "evergreen" -> p.evergreen = v.equals("true");
                case "canflower" -> p.canFlower = v.equals("true");
                case "habit" -> p.growthHabit = parseHabit(v);
                case "repro" -> {
                    // repro can be comma-separated
                    for (String r : v.split(",")) {
                        String rr = r.trim();
                        if (rr.equals("seeds")) p.addReproduction(new SeedReproduction());
                        if (rr.equals("spores")) p.addReproduction(new SporeReproduction());
                        if (rr.equals("cloning")) p.addReproduction(new CloneReproduction());
                    }
                }
            }
        }
        if (p.reproduction.isEmpty()) p.addReproduction(new SeedReproduction());
    }

    private static GrowthHabit parseHabit(String v) {
        return switch (v) {
            case "ground" -> GrowthHabit.GROUND_RUNNER;
            case "climber" -> GrowthHabit.CLIMBER;
            case "tall" -> GrowthHabit.TALL;
            case "mosstiny" -> GrowthHabit.MOSS_TINY;
            default -> GrowthHabit.SHORT_STOUT;
        };
    }

    // Required: override at least one Creature method
    @Override
    public String describe() {
        return "Plant(" + species +
                ", energy=" + energy +
                ", seasonal=" + seasonal +
                ", woody=" + woodyStem +
                ", evergreen=" + evergreen +
                ", phase=" + flowerPhase +
                ", habit=" + growthHabit +
                ", repro=" + reproductionNames() +
                ")";
    }

    private String reproductionNames() {
        List<String> names = new ArrayList<>();
        for (ReproductionStrategy r : reproduction) names.add(r.name());
        return String.join(",", names);
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        // Plants gain energy from nutrients + water, but lose some each turn
        int gain = (tile.getNutrients() + tile.getWater()) / 4;
        changeEnergy(gain - 1, 0, 30);

        // Flower phase changes if canFlower
        if (canFlower) {
            if (tile.getTemperature() >= 6 && tile.getWater() >= 4) {
                flowerPhase = FlowerPhase.FLOWER;
            }
            if (flowerPhase == FlowerPhase.FLOWER && tile.getNutrients() >= 5) {
                flowerPhase = FlowerPhase.FRUIT;
            }
            if (tile.getTemperature() <= 2) {
                flowerPhase = FlowerPhase.NONE;
            }
        }

        // reproduction attempts depend on environment and strategy
        if (energy >= 6) {
            for (ReproductionStrategy r : reproduction) {
                r.reproduce(this, tile);
            }
        }
    }
}
