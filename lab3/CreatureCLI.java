public class CreatureCLI {

    private static void usage() {
        System.err.println("Usage:");
        System.err.println("  java CreatureCLI create 'name:dragon weight:500 color:green'");
        System.err.println("  java CreatureCLI read <index>");
        System.err.println("  java CreatureCLI delete <index>");
        System.err.println("  java CreatureCLI update <index> 'name:phoenix weight:12 color:orange'");
    }

    private static String getValue(String data, String key) {
        for (String part : data.split(" ")) {
            String[] kv = part.split(":");
            if (kv[0].equals(key)) return kv[1];
        }
        return null;
    }

    public static void main(String[] args) {
        try {
            if (args.length < 2) {
                usage();
                System.exit(1);
            }

            CreatureRegistry registry = new CreatureRegistry("creature-data.csv");

            switch (args[0]) {
                case "create":
                    String name = getValue(args[1], "name");
                    int weight = Integer.parseInt(getValue(args[1], "weight"));
                    String color = getValue(args[1], "color");
                    registry.create(name, weight, color);
                    registry.save();
                    break;

                case "read":
                    int rIndex = Integer.parseInt(args[1]);
                    System.out.println(registry.read(rIndex));
                    break;

                case "delete":
                    int dIndex = Integer.parseInt(args[1]);
                    registry.delete(dIndex);
                    registry.save();
                    break;

                case "update":
                    int uIndex = Integer.parseInt(args[1]);
                    String uName = getValue(args[2], "name");
                    int uWeight = Integer.parseInt(getValue(args[2], "weight"));
                    String uColor = getValue(args[2], "color");
                    registry.update(uIndex, uName, uWeight, uColor);
                    registry.save();
                    break;

                default:
                    usage();
                    System.exit(1);
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            usage();
            System.exit(1);
        }
    }
}
