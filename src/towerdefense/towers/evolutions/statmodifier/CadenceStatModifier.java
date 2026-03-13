package towerdefense.towers.evolutions.statmodifier;


/** A  class that extends from StatModifier Represents a modification for a tower's stat. */
public class CadenceStatModifier extends StatModifier {

    /**
     * Constructor that creats a CadenceStatModifier Object.
     *
     * @param statName Name of the stat
     * @param value Value of the modification
     * @param isMultiplier True if multiplier, false if addition
     * @param cost Cost of the modification
     */
    public CadenceStatModifier(String statName, double value, boolean isMultiplier, int cost){
        super(statName, value, isMultiplier, cost);
    }

    @Override
    public String getType(){
        return this.toString();
    }
}