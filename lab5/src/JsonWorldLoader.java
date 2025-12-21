import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class JsonWorldLoader {

    @SuppressWarnings("unchecked")
    public static World load(String jsonPath) throws Exception {
        String raw = Files.readString(Path.of(jsonPath));
        Map<String, Object> root = (Map<String, Object>) SimpleJson.parse(raw);

        int width = (Integer) root.get("width");
        int height = (Integer) root.get("height");

        World world = new World(width, height);

        // tiles
        List<Object> tiles = (List<Object>) root.get("tiles");
        for (Object o : tiles) {
            Map<String, Object> t = (Map<String, Object>) o;
            int x = (Integer) t.get("x");
            int y = (Integer) t.get("y");
            int water = (Integer) t.get("water");
            int temp = (Integer) t.get("temperature");
            int nutrients = (Integer) t.get("nutrients");

            Tile tile = new Tile(water, temp, nutrients);
            world.setTile(x, y, tile);

            // creatures in this tile
            List<Object> cs = (List<Object>) t.get("creatures");
            for (Object co : cs) {
                Map<String, Object> c = (Map<String, Object>) co;
                String type = (String) c.get("type");
                String species = (String) c.get("species");

                Creature creature = switch (type.toLowerCase()) {
                    case "plant" -> Plant.createFromSpecies(species);
                    case "bird" -> Bird.createFromSpecies(species);
                    case "mammal" -> Mammal.createFromSpecies(species);
                    case "fish" -> Fish.createFromSpecies(species);
                    default -> throw new Exception("Unknown creature type: " + type);
                };

                tile.addCreature(creature);
            }
        }

        return world;
    }
}
