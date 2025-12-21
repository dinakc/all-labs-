public class World implements TurnTaker {

    private final Tile[][] tiles;

    public World(int width, int height) {
        tiles = new Tile[height][width];
    }

    public void setTile(int x, int y, Tile tile) {
        tiles[y][x] = tile;
    }

    public Tile getTile(int x, int y) {
        return tiles[y][x];
    }

    public int getWidth() { return tiles[0].length; }
    public int getHeight() { return tiles.length; }

    @Override
    public void takeTurn() {
        for (int y = 0; y < tiles.length; y++) {
            for (int x = 0; x < tiles[y].length; x++) {
                if (tiles[y][x] != null) tiles[y][x].takeTurn();
            }
        }
    }
}
