package towerdefense.towers.towerwithprojectiles;

import java.util.List;

import towerdefense.projectiles.BombProjectile;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.projectiles.Projectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.ProjectileStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.RangeStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.util.Position;

/**
 * class for BombeTower that extends from ProjectileTower and implements
 * Upgradeable
 * 
 * @see ProjectileTowerLogic
 * @see Upgradeable
 */
public class BombTower extends BaseUpgradeableProjectileTower{

    /** The cost for this type of tower */
    private static final int COST = 600;
    /* The range at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_RANGE = 150;
    /* The cadance at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_CADANCE = 16;
    /* The projectile at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final Projectile BASE_PROJECTILE = new BombProjectile();


    /**
     * building a BombeTower object with cost, range, cadence, position and
     * strategy.
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombTower(Position position, Strategy strategy) {
        super(COST, BASE_RANGE, BASE_CADANCE, position, strategy,BASE_PROJECTILE);
        this.addAllowedUpgrade(new PowerStatModifier("damage", 1.0, false, 200));
        this.addAllowedUpgrade(new RangeStatModifier("range", 1.50, true, 250));
        this.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.75, true, 300));
        this.addAllowedUpgrade(new ProjectileStatModifier("projectile", 400, new ExtraBombProjectile()));
    }

    /**
     * Get upgrades that the tower doesn't yet have
     * @return the list of upgrades that the tower does not yet have
     */
    @Override
    public List<StatModifier> getPurchasableUpgrades() {
        return List.of(
            new PowerStatModifier("damage", 1.0, false, 200),
            new RangeStatModifier("range", 1.50, true, 250),
            new CadenceStatModifier("cadence", 0.75, true, 300),
            new ProjectileStatModifier("projectile", 400, new towerdefense.projectiles.ExtraBombProjectile())
        );
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "💣";
    }

}