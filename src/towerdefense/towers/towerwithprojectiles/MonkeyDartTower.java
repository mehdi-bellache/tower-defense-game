package towerdefense.towers.towerwithprojectiles;

import java.util.List;

import towerdefense.projectiles.DartProjectile;
import towerdefense.projectiles.Projectile ;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.RangeStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.util.Position;

/**
 * class for MonkeyDartTower that extends from ProjectileTower and implements Upgradeable
 * 
 * @see ProjectileTowerLogic
 * @see Upgradeable
 */
public class MonkeyDartTower extends BaseUpgradeableProjectileTower{

    /** The cost for this type of tower */
    private static final int COST = 200;
    /* The range at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_RANGE = 100;
    /* The cadance at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_CADANCE = 5;
    /* The projectile at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final Projectile BASE_PROJECTILE = new DartProjectile();


    /***
     * building a MonkeyDartTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of MonkeyDartTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public MonkeyDartTower(Position position, Strategy strategy) {
        super(COST, BASE_RANGE, BASE_CADANCE, position, strategy,BASE_PROJECTILE);
        this.addAllowedUpgrade(new RangeStatModifier("range", 1.25, true, 100));
        this.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.75, true, 150));
        this.addAllowedUpgrade(new PowerStatModifier("damage", 1.0, false, 100));
    }

    /**
     * Get upgrades that the tower doesn't yet have
     * @return the list of upgrades that the tower does not yet have
     */
    @Override
    public List<StatModifier> getPurchasableUpgrades() {
        return List.of(
            new RangeStatModifier("range", 1.25, true, 100),
            new CadenceStatModifier("cadence", 0.75, true, 150),
            new PowerStatModifier("damage", 1.0, false, 100)
        );
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🐒";
    }

}