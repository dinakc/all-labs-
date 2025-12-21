import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ProcessCreatureFile {

    private final String filename;
    private final ArrayList<Creature> creatures;

    /**
     * Loads creatures from the given CSV file.
     * The first line is expected to be a header: name,weight,color
     *
     * @param filename CSV file path
     * @throws IOException if the file cannot be read
     */
    public ProcessCreatureFile(String filename) throws IOException {
        this.filename = filename;
        this.creatures = new ArrayList<>();
        loadFromFile();
    }

    /**
     * @return direct reference to the internal list (GUI needs it),
     * but you should prefer CRUD methods to modify it.
     */
    public ArrayList<Creature> getCreatures() {
        return creatures;
    }

    /**
     * Reload all creatures from the CSV file (clears current list first).
     *
     * @throws IOException if file read fails
     */
    public void reload() throws IOException {
        creatures.clear();
        loadFromFile();
    }

    /**
     * Save current list of creatures to the CSV file (overwrites file).
     *
     * @throws IOException if file write fails
     */
    public void save() throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            out.println("name,weight,color");
            for (Creature c : creatures) {
                out.println(toCsvRow(c));
            }
        }
    }

    /**
     * Create (add) a new creature.
     *
     * @param name creature name
     * @param weight creature weight
     * @param color creature color
     */
    public void create(String name, int weight, String color) {
        creatures.add(new Creature(name, weight, color));
    }

    /**
     * Read a creature by index. Returns a COPY so callers cannot
     * accidentally modify the internal list item directly.
     *
     * @param index index in list
     * @return copy of creature
     */
    public Creature read(int index) {
        checkIndex(index);
        return new Creature(creatures.get(index)); // uses copy constructor
    }

    /**
     * Update a creature at an index with new attribute values.
     *
     * @param index index to update
     * @param name new name
     * @param weight new weight
     * @param color new color
     */
    public void update(int index, String name, int weight, String color) {
        checkIndex(index);
        creatures.set(index, new Creature(name, weight, color));
    }

    /**
     * Delete a creature by index.
     *
     * @param index index to remove
     */
    public void delete(int index) {
        checkIndex(index);
        creatures.remove(index);
    }

    /**
     * Convenience: return a copy of the most recently added creature.
     * Useful for GUI after create().
     *
     * @return copy of last creature
     */
    public Creature getLast() {
        if (creatures.isEmpty()) {
            return null;
        }
        return new Creature(creatures.get(creatures.size() - 1));
    }

    // ----------------- Private Helpers -----------------

    private void loadFromFile() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine(); // header
            if (line == null) {
                return; // empty file
            }

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 3) {
                    continue; // skip bad lines
                }

                String name = parts[0].trim();
                int weight = Integer.parseInt(parts[1].trim());
                String color = parts[2].trim();

                creatures.add(new Creature(name, weight, color));
            }
        }
    }

    private String toCsvRow(Creature c) {
        return c.getName() + "," + c.getWeight() + "," + c.getColor();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= creatures.size()) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
    }
}

