/**
 * Bird subclass. Implements Trackable and Relocatable.
 *
 * TODO M2: Make this class extend Animal
 * TODO M3: Make this class implement Trackable and Relocatable
 */
public class Bird extends Animal implements Trackable, Relocate{
    private double wingsspanCm;
    private boolean canFly;
/* TODO M2: extends Animal */ /* TODO M3: implements Trackable, Relocatable */ {
    // TODO M2: Declare private fields: wingspanCm (double), canFly (boolean)

    /**
     * Constructor.
     * TODO M2: Implement constructor that calls super() and sets Bird-specific fields
     */
    public Bird(String species, String nickname, String island, double weightKg,  String healthStatus;
                double wingspanCm, boolean canFly) {
        super(species, nickname, island, weightKg, healthStatus);
        this.wingspanCm = wingspanCm;
        this.canFly = canFly;

    }
        // TODO M2: Call super constructor
        // TODO M2: Set wingspanCm and canFly
    }

    // TODO M2: Write getWingspanCm() and canFly() getters
    public double getWingsspanCm() {return wingspanCm};
    public boolean canFly(){return canFly};

    /**
     * TODO M2: Implement getType() - returns "Bird"
     */
    @Override
    public String getType() {return Bird};
    /**
     *
     * Daily food cost = 15.0 + weightKg * 50.0
     * TODO M2: Implement getDailyFoodCostTTD()
     */
    @Override
    public double getDailyFoodCostTTD() {return 15.0 + getWeightKg() * 50.0};

    // --- Trackable methods ---
    // TODO M4: Implement logSighting(String date, String location)
    //          Appends "date at location" to the sightings list
    @Override
    public void logSighting(String date, String location){
        logSighting().add(date + " at " + location);
    }

    // TODO M4: Implement getSightingCount()
    //          Returns the size of the sightings list
    @Override
    public int getSightingCount() {return logSighting().size()};

    // TODO M4: Implement getLastSighting()
    //          Returns the last entry, or "No sightings recorded" if empty
    @Override
    public getLastSighting(){
        if (logSighting().isEmpty()) {return "No sightings recorded"};
        return logSighting().get(logSighting().size() -1 );
    }

    // --- Relocatable methods ---
    // TODO M6: Implement canRelocateTo(String targetIsland)
    //          Birds can always be relocated; return true

    // TODO M6: Implement getRelocationCost()
    //          Returns 500.0 + weightKg * 100.0

    // TODO M6: Implement relocateTo(String island)
    //          Updates the island using setIsland()
    @Override
    public boolean canRelocate (String targetIsland) {return true;}

    public double getRelocationCost() { return 600.0 + getWeightKg() * 100.0};

    public void relocateTo(String island) {return setIsland(island);}
}
