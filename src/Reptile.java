/**
 * Reptile subclass. Implements Trackable but NOT Relocatable.
 *
 * TODO M2: Make this class extend Animal
 * TODO M3: Make this class implement Trackable
 */
public class Reptile extends Animal implements Trackable {
    private final boolean isVenomous;
    private final double lengthCm;
/* TODO M2: extends Animal */ /* TODO M3: implements Trackable */
    // TODO M2: Declare private fields: isVenomous (boolean), lengthCm (double)

    /**
     * Constructor.
     * TODO M2: Implement constructor that calls super() and sets Reptile-specific fields
     */
    public Reptile(String species, String nickname, String island, double weightKg, String healthStatus,
                   boolean isVenomous, double lengthCm) {
        super(species,nickname, island, weightKg, healthStatus);
        this.isVenomous = isVenomous;
        this.lengthCm = lengthCm;
        // TODO M2: Call super constructor
        // TODO M2: Set isVenomous and lengthCm
    }

    // TODO M2: Write isVenomous() and getLengthCm() getters

    /**
     * TODO M2: Implement getType() - returns "Reptile"
     */
    public boolean isVenomous() {return isVenomous;}

    public double getLengthCm(){return lengthCm();}

    @Override
    public String getype() {return "Reptile";}

    /**
     * Daily food cost = 25.0 + weightKg * 2.0
     * TODO M2: Implement getDailyFoodCostTTD()
     */
    @Override
    public double getDailyFoodCostTTD() {return 25.0 +getWeightKg() * 2.0;}

    // --- Trackable methods ---
    // TODO M4: Implement logSighting(String date, String location)
    @Override
    public void logSighting(String date, String location){
        logSighting().add(date + " at " + location);
    }
    // TODO M4: Implement getSightingCount()
    @Override
    public int getSightingCount() {
        int sightingCount = getSightingCount();
        return sightingCount;}

    // TODO M4: Implement getLastSighting()
    @Override
    public String getLastSighting(){
        if (getSightingCount().isEmpty()) {return "no sightings recorded";};
        return logSighting().get(logSighting().size()-1);
    }

}
