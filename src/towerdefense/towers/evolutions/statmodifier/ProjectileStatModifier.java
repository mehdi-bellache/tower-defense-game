package towerdefense.towers.evolutions.statmodifier;

import towerdefense.projectiles.* ;


/** A  class that extends StatModifier and Represents a modification for a tower's stat. */
public class ProjectileStatModifier extends StatModifier {

    private Projectile projectile ;

    /**
     * Constructor that creats a ProjectileStatModifier Object.
     *
     * @param statName Name of the stat
     * @param value Value of the modification
     * @param isMultiplier True if multiplier, false if addition
     * @param cost Cost of the modification
     * @param newProjectile the newProjectile of the modification
     * 
     */
    public ProjectileStatModifier(String statName, int cost, Projectile projectile){
        super(statName, -1, false, cost);
        this.projectile = projectile ;
    }


    /**
     * Returns a String describing the type of upgrade that this is
     * @return the type of upgrade that this is
     */
    @Override
    public String getType(){
        return "Projectile" ;
    }

    public Projectile getProjectile(){
        return this.projectile ;
    }

    /** 
     * An method that privdes a textual representation for A StatModifier Object
     * 
     * @return a textual representation for A StatModifier Object
     */
    @Override
    public String toString() {
        return "Type: " + this.getType() + " | Upgrade value: " + this.getValue() + " | Projectile: " + this.getProjectile() + " | Stat: " + this.getStatName() + " | Cost: " + this.getCost();
}
}