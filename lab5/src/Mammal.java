import java.util.*;

public class Mammal extends Creature {

    private static final Map<String, String> SPECIES_DEFS = new HashMap<>();
    private boolean warmBlooded = true;
    private int fur = 5;

    public Mammal(String name, String species) {
        super(name, species);
    }

    public Mammal(String species) {
        super(species);
    }

    public static void defineSpecies(String speciesName, String definition) throws Exception {
        if (SPECIES_DEFS.containsKey(speciesName)) throw new Exception("Mammal species exists: " + speciesName);
        SPECIES_DEFS.put(speciesName, definition);
    }

    public static Mammal createFromSpecies(String speciesName) {
        String def = SPECIES_DEFS.get(speciesName);
        Mammal m = new Mammal(speciesName);
        if (def != null) applyDefinition(m, def);
        return m;
    }

    private static void applyDefinition(Mammal m, String def) {
        for (String part : def.split(";")) {
            String[] kv = part.trim().split("=");
            if (kv.length != 2) continue;
            String k = kv[0].trim().toLowerCase();
            String v = kv[1].trim().toLowerCase();
            if (k.equals("fur")) m.fur = Integer.parseInt(v);
            if (k.equals("warmblooded")) m.warmBlooded = v.equals("true");
        }
    }

    @Override
    public void takeTurn() {
        if (tile == null) return;

        int t = tile.getTemperature();
        // mammals handle cold better if fur is high
        if (t <= 2 && fur < 5) changeEnergy(-2, 0, 60);
        else changeEnergy(-1, 0, 60);

        // mammals benefit from nutrients indirectly (more plants in tile)
        int plants = tile.countCreaturesOfType(Plant.class);
        if (plants >= 5) changeEnergy(+2, 0, 60);
    }

    @Override
    public String describe() {
        return "Mammal(" + species + ", energy=" + energy + ", fur=" + fur + ", warmBlooded=" + warmBlooded + ")";
    }
}
