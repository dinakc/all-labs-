public interface ReproductionStrategy {
    String name();
    int reproduce(Plant plant, Tile tile); 
    // returns number of offspring spawned (we’ll keep it simple)
}
