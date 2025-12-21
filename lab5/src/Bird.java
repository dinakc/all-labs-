import java.util.*;

public class Bird extends Creature {

    private static final Map<String, String> SPECIES_DEFS = new HashMap<>();
    private boolean canFly;
    private int vision;

    public Bird(String name, String species) {
        super(name, species);
        this.canFly = true;
        this.vision = 5;
    }

    public Bird(String species) {
        super(species);
        this.canFly = true;
        this.vision = 5;
    }

    public static void defineSpecies(String speciesName, String definition) throws Exception {
        if (SPECIES_DEFS.containsKey(speciesName)) throw new Exception("Bird species exists: " + speciesName);
        SPECIES_DEFS.put(speciesName, definition);
    }

    public static Bird createFromSpecies(String speciesName) {
        String def = SPECIES_DEFS.get(speciesName);
        Bird b = new Bird(speciesName);
        if (def != null) applyDefinition(b, def);
        return b;
    }

    private static void applyDefinition(Bird b, String def) {
        for (String part : def.split(";")) {
            String[] kv = part.trim().split("=");
            if (kv.length != 2) continue;
            String k = kv[0].trim().toLowerCase();
            String v = kv[1].trim().toLowerCase();
            if (k.equals("canfly")) b.canFly = v.equals("true");
            if (k.equals("vision")) b.vision = Integer.parseInt(v);
        }
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        // birds prefer moderate temp; lose energy if too cold/hot
        int t = tile.getTemperature();
        if (t < 2 || t > 9) changeEnergy(-2, 0, 50);
        else changeEnergy(-1, 0, 50);

        // if there are lots of plants, birds do better (food/shelter)
        int plants = tile.countCreaturesOfType(Plant.class);
        if (plants >= 3) changeEnergy(+1, 0, 50);

        // if energy hits 0, Tile will clean up
    }

    @Override
    public String describe() {
        return "Bird(" + species + ", energy=" + energy + ", canFly=" + canFly + ", vision=" + vision + ")";
    }
}
