import java.io.*;
import java.util.*;

public class CreatureRegistry {
    private ArrayList<Creature> creatures = new ArrayList<>();
    private String filename;

    public CreatureRegistry(String filename) throws IOException {
        this.filename = filename;
        load();
    }

    private void load() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line = br.readLine(); // skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            creatures.add(new Creature(
                parts[0],
                Integer.parseInt(parts[1]),
                parts[2]
            ));
        }
        br.close();
    }

    public void save() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(filename));
        pw.println("name,weight,color");

        for (Creature c : creatures) {
            pw.println(c.toString());
        }
        pw.close();
    }

    public int count() {
        return creatures.size();
    }

    // Return a COPY (assignment requirement)
    public Creature read(int index) {
        checkIndex(index);
        return new Creature(creatures.get(index));
    }

    public void create(String name, int weight, String color) {
        creatures.add(new Creature(name, weight, color));
    }

    public void update(int index, String name, int weight, String color) {
        checkIndex(index);
        creatures.set(index, new Creature(name, weight, color));
    }

    public void delete(int index) {
        checkIndex(index);
        creatures.remove(index);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= creatures.size()) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
    }
}
