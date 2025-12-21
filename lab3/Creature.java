public class Creature {
    private String name;
    private int weight;
    private String color;

    public Creature(String name, int weight, String color) {
        this.name = name;
        this.weight = weight;
        this.color = color;
    }

    // Copy constructor (VERY IMPORTANT for the assignment)
    public Creature(Creature other) {
        this.name = other.name;
        this.weight = other.weight;
        this.color = other.color;
    }

    public String getName() { return name; }
    public int getWeight() { return weight; }
    public String getColor() { return color; }

    public void setName(String name) { this.name = name; }
    public void setWeight(int weight) { this.weight = weight; }
    public void setColor(String color) { this.color = color; }

    @Override
    public String toString() {
        return name + "," + weight + "," + color;
    }
}
