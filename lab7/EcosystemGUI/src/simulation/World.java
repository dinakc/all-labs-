package simulation;

public class World implements TurnTaker {

    private final Tile[][] tiles;

    public World(int width, int height) {
        tiles = new Tile[height][width];

        // Fill with default tiles so getTile(x,y) is never null
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = new Tile(5, 5, 5);
            }
        }
    }

    public int getWidth() { return tiles[0].length; }
    public int getHeight() { return tiles.length; }

    public Tile getTile(int x, int y) { return tiles[y][x]; }

    public void setTile(int x, int y, Tile tile) { tiles[y][x] = tile; }

    @Override
    public void takeTurn() {
        for (int y = 0; y < tiles.length; y++) {
            for (int x = 0; x < tiles[y].length; x++) {
                tiles[y][x].takeTurn();
            }
        }
    }
}
