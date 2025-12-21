import java.util.*;

public class Fish extends Creature {

    private static final Map<String, String> SPECIES_DEFS = new HashMap<>();
    private int gills = 5;

    public Fish(String name, String species) {
        super(name, species);
    }

    public Fish(String species) {
        super(species);
    }

    public static void defineSpecies(String speciesName, String definition) throws Exception {
        if (SPECIES_DEFS.containsKey(speciesName)) throw new Exception("Fish species exists: " + speciesName);
        SPECIES_DEFS.put(speciesName, definition);
    }

    public static Fish createFromSpecies(String speciesName) {
        String def = SPECIES_DEFS.get(speciesName);
        Fish f = new Fish(speciesName);
        if (def != null) applyDefinition(f, def);
        return f;
    }

    private static void applyDefinition(Fish f, String def) {
        for (String part : def.split(";")) {
            String[] kv = part.trim().split("=");
            if (kv.length != 2) continue;
            String k = kv[0].trim().toLowerCase();
            String v = kv[1].trim().toLowerCase();
            if (k.equals("gills")) f.gills = Integer.parseInt(v);
        }
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        // fish need water
        if (tile.getWater() < 3) changeEnergy(-3, 0, 40);
        else changeEnergy(-1, 0, 40);

        // too hot hurts fish
        if (tile.getTemperature() > 8) changeEnergy(-2, 0, 40);
    }

    @Override
    public String describe() {
        return "Fish(" + species + ", energy=" + energy + ", gills=" + gills + ")";
    }
}
