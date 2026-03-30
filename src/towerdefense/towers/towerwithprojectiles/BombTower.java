package towerdefense.towers.towerwithprojectiles;

import java.util.List;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.projectiles.BombProjectile;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.projectiles.Projectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.UpgradeableLogic;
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
public class BombTower extends Tower implements Upgradeable, ProjectileTower{

    /** The cost for this type of tower */
    private static final int COST = 600;
    /* The range at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_RANGE = 150;
    /* The cadance at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final int BASE_CADANCE = 16;
    /* The projectile at the intialization for this type of tower (Can be improved with Upgrade feature */
    private static final Projectile BASE_PROJECTILE = new BombProjectile();

    /** The "improvement logic" that will be used to fulfill the methods requested by the Upgradeable interface */
    private final UpgradeableLogic upgradeLogic = new UpgradeableLogic();

    /** The "Projectile logic" that will be used to fulfill the methods requested by ProjectileTower interface */
    private final ProjectileTowerLogic projectileLogic = new ProjectileTowerLogic(BASE_PROJECTILE);

    /**
     * building a BombeTower object with cost, range, cadence, position and
     * strategy.
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombTower(Position position, Strategy strategy) {
        super(COST, BASE_RANGE, BASE_CADANCE, position, strategy);
        upgradeLogic.addAllowedUpgrade(new PowerStatModifier("damage", 1.0, false, 200));
        upgradeLogic.addAllowedUpgrade(new RangeStatModifier("range", 1.50, true, 250));
        upgradeLogic.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.75, true, 300));
        upgradeLogic.addAllowedUpgrade(new ProjectileStatModifier("projectile", 400, new ExtraBombProjectile()));
    }

    /**********************************/
    /*                                */
    /*        Projectile Logic        */
    /*                                */
    /**********************************/

    /**
     * return the projectile of ProjectileTower
     * 
     * @return projectile the projectile of ProjectileTower
     */
    public Projectile getProjectile() {
        return projectileLogic.getProjectile();
    }

    /**
     * applies the damage on the target
     */
    public void applyDamage() {
        projectileLogic.applyDamage(this.getTargets());
    }

     /**
     * Apply damage to balloons if the tower can shoot
     * 
     * @see ProjectileTowerLogic#act(List, boolean)
     */
    @Override
    public void act(int currentTick) {
        projectileLogic.act(this.getTargets(), this.canShoot(currentTick));
        this.setLastShootTime(currentTick);
    }

    /**
     * Override the Tower's method to check if the two objects have the same projectile.
     * @see Tower#equals(Object)
     */
    @Override
    public boolean equals(Object o){
        BombTower other = (BombTower) o;
        return super.equals(o) && this.getProjectile().getClass().equals(other.getProjectile().getClass());
    };

    /**********************************/
    /*                                */
    /*       Upgradeable Logic        */
    /*                                */
    /**********************************/


    /**
     * Get the cadence of the tower depending on the active updates on this
     * 
     * @see Tower#getCadence()
     */
    @Override
    public int getCadence() {
        double finalCadence = upgradeLogic.valuesUpgrader(baseCadence, "cadence");
        return Math.max(1, (int) Math.round(finalCadence));
    }

    /**
     * Get the range of the tower depending on the active updates on this
     * 
     * @see Tower#getRange()
     */
    @Override
    public int getRange() {
        double totalRange = upgradeLogic.valuesUpgrader(baseRange, "range");
        return (int)totalRange;
    }


    /**
     * Get the base damage of the tower depending on the active updates on this
     * 
     * @see ProjectileTowerLogic#getDamage()
     * @see UpgradeableLogic#valuesUpgrader(int, String)
     */
    @Override
    public int getDamage() {
        int baseDamage = (int) projectileLogic.getDamage();
        double totalDamage = upgradeLogic.valuesUpgrader(baseDamage, "damage");
        return (int) Math.round(totalDamage);
    }

    /**
     * Get active upgrades on this
     * @return active upgrades of this
     */
    public List<StatModifier> getActiveUpgrades() {
        return upgradeLogic.getActiveUpgrades();
    }

    /**
     * Get allowed upgrades of this
     * @return allowed upgrades of this
     */
    public List<StatModifier> getAllowedUpgrades() {
        return upgradeLogic.getAllowedUpgrades();
    }

    /**
     * Get upgrades that the tower doesn't yet have
     * @return the list of upgrades that the tower does not yet have
     */
    public List<StatModifier> getPurchasableUpgrades(){
        return upgradeLogic.getPurchasableUpgrades();
    }

    /**
     * Add to the complete list and the list of upgradeable towers
     * @see Tower#addToBoard(Board)
     */
    @Override
    public void addToBoard(Board board) {
        super.addToBoard(board);
        board.addUpgradableTower(this);
    }

    /**
     * Adds the upgrade from the active list.
     * 
     * @param upgrade The stat modifier to add.
     */
    @Override
    public void addUpgrade(StatModifier upgrade) {
        upgradeLogic.addUpgrade(upgrade);
    }

    /**
     * Remove the upgrade from the active list.
     * 
     * @param upgrade The stat modifier to remove.
     */
    @Override
    public void removeUpgrade(StatModifier upgrade) {
        if (!upgradeLogic.hasUpgrade(upgrade)) {
            System.out.println(upgrade + " doesn't exits on this tower");
        }
        upgradeLogic.removeUpgrade(upgrade);
    }

    /**
     * Checks if this tower already has a specific upgrade.
     * 
     * @param upgrade The stat modifier to check.
     * 
     * @return <code>true</code> if the NeedleTower Object has already the upgrade, <code>false</code> otherwise.
     */
    @Override
    public boolean hasUpgrade(StatModifier upgrade) {
        return upgradeLogic.getActiveUpgrades().contains(upgrade);
    }

    /**
     * Checks if this tower is allowed to have this upgrade and doesn't already own
     * it
     * 
     * @param upgrade The stat modifier to evaluate.
     * @return <code>true</code> if the upgrade can be applied, <code>false</code> otherwise.
     */
    @Override
    public boolean canAcceptUpgrade(StatModifier upgrade) {
        return upgradeLogic.canAcceptUpgrade(upgrade);
    }
    
    /**
     * Adds an upgrade to the list of available evolutions for this tower.
     * * @param upgrade the modifier to be made available for purchase
     */
    @Override
    public void addAllowedUpgrade(StatModifier upgrade) {
        upgradeLogic.addAllowedUpgrade(upgrade);
    }


    /**
     * @see Upgradeable#buyUpgrade(Player, StatModifier)
     */
    public void buyUpgrade(Player p, StatModifier upgrade){
        upgradeLogic.buyUpgrade(p, upgrade);
    }

    /**
     * @see Upgradeable#sellUpgrade(Player, StatModifier)
     */
    public void sellUpgrade(Player p, StatModifier upgrade){
        upgradeLogic.sellUpgrade(p, upgrade);
    }

    /**
     * @see Tower#getTextualRepresentation()
     */
    @Override
    public String getTextualRepresentation(){
        List<StatModifier> activeUpgrades = upgradeLogic.getActiveUpgrades();
        String upgrades = activeUpgrades.isEmpty() ? "None" : activeUpgrades.toString();
        return super.getTextualRepresentation() + " / Upgrade(s) " + activeUpgrades.size() + " : " + upgrades;
    }


    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "💣";
    }

    /**
     * Returns 50% of the total gold invested (base cost + all active upgrades).
     * @return the refund amount for this tower.
     */
    @Override
    public int sell() {
        int total = COST;
        for (StatModifier mod : this.upgradeLogic.getActiveUpgrades()) {
            total += mod.getCost();
        }
        return (int) (total * 0.5);
    }

}