package towerdefense.towers.towerwithprojectiles;

import towerdefense.projectiles.NeedleProjectile ;
import towerdefense.strategy.Strategy ;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.Upgradeable;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier; 
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier ;
import towerdefense.towers.evolutions.statmodifier.StatModifier ;
import towerdefense.util.Position;

/**
 * class for NeedleTower that extends from ProjectileTower and implements Upgradeable
 * 
 * @see ProjectileTower
 * @see Upgradeable
 */
public class NeedleTower extends ProjectileTower implements Upgradeable {

    /**
     * building a NeedleTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of NeedleTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * 
     */
    public NeedleTower(Position position, Strategy strategy) {
        super(350, 80, 7, position, strategy, new NeedleProjectile());
        this.addAllowedUpgrade(new RangeStatModifier("range", 1.20, true, 150));
        this.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.75, true, 200));
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🪡";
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
     * Remove the upgrade from the active list.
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
     * Checks if the NeedleTower already has a specific upgrade.
     * 
     * @param upgrade The stat modifier to check.
     * 
     * @return <code>true</code> if the NeedleTower Object has already the upgrade, <code>false</code> otherwise.
     */
    @Override
    public boolean hasUpgrade(StatModifier upgrade) {
        return this.activeUpgrades.contains(upgrade);
    }

    /**
     * Checks if the NeedleTower is allowed to have this upgrade and doesn't already own
     * it
     * 
     * @param upgrade The stat modifier to evaluate.
     * @return <code>true</code> if the upgrade can be applied, <code>false</code> otherwise.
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