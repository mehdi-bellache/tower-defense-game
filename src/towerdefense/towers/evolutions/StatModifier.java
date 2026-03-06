package towerdefense.towers.evolutions;


/** Represents a modification for a tower's stat. */
public class StatModifier {

    /** Name of the stat to modify (e.g., "range", "cadence") */
    private String statName;

    /** Value of the modification */
    private double value;

    /** True if the modification is a multiplier, f alse if addition */
    private boolean isMultiplier;

    /** Cost to apply this modification */
    private int cost;

    /**
     * Constructor for StatModifier.
     *
     * @param statName Name of the stat
     * @param value Value of the modification
     * @param isMultiplier True if multiplier, false if addition
     * @param cost Cost of the modification
     */
    public StatModifier(String statName, double value, boolean isMultiplier, int cost){
        this.statName = statName;
        this.value = value;
        this.isMultiplier = isMultiplier;
        this.cost = cost;
    }

    /** Returns the name of the stat */
    public String getStatName() {
        return statName;
    }

    /** Returns the value of the modification */
    public double getValue() {
        return value;
    }

    /** Returns true if this modification is a multiplier */
    public boolean isMultiplier() {
        return isMultiplier;
    }

    /** Returns the cost of the modification */
    public int getCost() {
        return cost;
    }
}