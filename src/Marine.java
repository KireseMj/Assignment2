import java.util.Collection;

/**
 * Marine subclass. Implements Trackable and Relocatable.
 *
 * TODO M2: Make this class extend Animal
 * TODO M3: Make this class implement Trackable and Relocatable
 */
public class Marine  extends Animal implements Trackable, Relocatable {
    private double maxDepthM;
    private int tankSizeLitres;

    // TODO M2: Declare private fields: maxDepthM (double), tankSizeLitres (int)

    /**
     * Constructor.
     * TODO M2: Implement constructor that calls super() and sets Marine-specific fields
     */
    public Marine(String species, String nickname, String island, double weightKg, String healthStatus,
                  double maxDepthM, int tankSizeLitres) {
        // TODO M2: Call super constructor
        // TODO M2: Set maxDepthM and tankSizeLitres
        super (species, nickname, weightKg, healthStatus,maxDepthM,tankSizeLitres);
        this.maxDepthM = maxDepthM;
        this.tankSizeLitres= tankSizeLitres;
    }

    // TODO M2: Write getMaxDepthM() and getTankSizeLitres() getters
    public double getMaxDepthM();
    public int getTankSizeLitres();

    /**
     * TODO M2: Implement getType() - returns "Marine"
     */
    @Override
    public String getType() {return "Marine";}

    /**
     * Daily food cost = 50.0 + weightKg * 3.0
     * TODO M2: Implement getDailyFoodCostTTD()
     */
    @Override
    public double getDailyFoodCostTTD(){return 50.0 + getWeightKg() * 3.0;}

    // --- Trackable methods ---
    // TODO M4: Implement logSighting(String date, String location)
    @Override
    public void logSighting(String date, String location) {
        getSighting().add(date + " at " + location);
    }

    // TODO M4: Implement getSightingCount()
    @Override
    public int logSightingCount() {
        int sightingCount = getSightingCount();
        return sightingCount;}

    // TODO M4: Implement getLastSighting()
    @Override
    public String getLastSighting(){
        if (getSightingCount().isEmpty()) {return "no sightings recorded";}
        return logSighting().get(logSighting().size()-1);
    }

    // --- Relocatable methods ---
    // TODO M6: Implement canRelocateTo(String targetIsland)
    //          Returns true only if targetIsland is NOT the animal's current island

    // TODO M6: Implement getRelocationCost()
    //          Returns 2000.0 + tankSizeLitres * 5.0

    // TODO M6: Implement relocateTo(String island)
    //          Updates the island using setIsland()
    @Override
    public boolean canRelocateTo(String targetIsland) {
        return !targetIsland.equals(getIsland());
    }

    @Override
    public double getRelocationCost() { return 2000.0 + tankSizeLitres * 5.0; }

    @Override
    public void relocateTo(String island) { setIsland(island); }
}

