package towerdefense.towers.towerwithprojectiles;

import towerdefense.projectiles.SharpDartProjectile ;
import towerdefense.strategy.Strategy ;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.Upgradeable;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier; 
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier ;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier ;
import towerdefense.towers.evolutions.statmodifier.StatModifier;
import towerdefense.util.Position;

/**
 * class for GorrillaTower that extends from ProjectileTower and implements Upgradeable
 * 
 * @see ProjectileTower
 * @see Upgradeable
 */
public class GorrillaTower extends ProjectileTower implements Upgradeable {

    /***
     * building a GorrillaTower object with cost, range, cadence, position and strategy.
     * 
     * @param position the position of GorrillaTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public GorrillaTower(Position position, Strategy strategy) {
        super(1200, 200, 10, position, strategy, new SharpDartProjectile());
        this.addAllowedUpgrade(new RangeStatModifier("range", 1.50, true, 400));
        this.addAllowedUpgrade(new PowerStatModifier("damage", 2.0, false, 600));
        this.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.33, true, 1000));
    }

     /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🦍";
    }

    /**
     * Adds the upgrade from the active list.
     * 
     * @param upgrade The stat modifier to add.
     */
    @Override
    public void addUpgrade(StatModifier upgrade) {
        this.activeUpgrades.add(upgrade);
    }

    /**
     * Removes an upgrade from the Gorilla Tower.
     * 
     * @param upgrade The stat modifier to remove.
     */
    @Override
    public void removeUpgrade(StatModifier upgrade) {
        if (!this.activeUpgrades.contains(upgrade)) {
            System.out.println(upgrade + " doesn't exits on this tower");
        }
        this.activeUpgrades.remove(upgrade);
    }

    /**
     * Checks if the GorrillaTower already has a specific upgrade.
     * 
     * @param upgrade The stat modifier to check.
     * 
     * @return <code>true</code> if the GorrillaTower Object has already the upgrade, <code>false</code> otherwise.
     */
    @Override
    public boolean hasUpgrade(StatModifier upgrade) {
        return this.activeUpgrades.contains(upgrade);
    }

    /**
     * Checks if the GorrillaTower is allowed to have this upgrade and doesn't already own
     * it
     * 
     * @param upgrade The stat modifier to evaluate.
     * @return <code>true</code> if the upgrade can be applied, <code>false</code> otherwise
     */
    @Override
    public boolean canAcceptUpgrade(StatModifier upgrade) {
        return this.allowedUpgrades.contains(upgrade) && (!(this.hasUpgrade(upgrade)));

    }
    /**
     * Adds an upgrade to the list of available evolutions for this tower.
     * * @param upgrade the modifier to be made available for purchase
     */
    @Override
    public void addAllowedUpgrade(StatModifier upgrade) {
        if (upgrade != null && !this.allowedUpgrades.contains(upgrade)) {
            this.allowedUpgrades.add(upgrade);
        }
    }

}