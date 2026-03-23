package towerdefense.towers.towerwithprojectiles;

import java.util.ArrayList;
import java.util.List;

import towerdefense.boards.Board ;
import towerdefense.player.Player;
import towerdefense.projectiles.DartProjectile ;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.Upgradeable;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.towers.evolutions.statmodifier.StatModifier;
import towerdefense.util.Position;

/**
 * class for MonkeyDartTower that extends from ProjectileTower and implements Upgradeable
 * 
 * @see ProjectileTower
 * @see Upgradeable
 */
public class MonkeyDartTower extends ProjectileTower implements Upgradeable {

    /** The upgrades the tower currently has */
    protected List<StatModifier> activeUpgrades;
    /** A list of upgrades this tower is allowed to buy */
    protected List<StatModifier> allowedUpgrades;


    /***
     * building a MonkeyDartTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of MonkeyDartTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public MonkeyDartTower(Position position, Strategy strategy) {
        super(200, 100, 5, position, strategy, new DartProjectile());
        this.activeUpgrades = new ArrayList<>();
        this.allowedUpgrades = new ArrayList<>();
        this.addAllowedUpgrade(new RangeStatModifier("range", 1.25, true, 100));
        this.addAllowedUpgrade(new CadenceStatModifier("cadence", 0.75, true, 150));
        this.addAllowedUpgrade(new PowerStatModifier("damage", 1.0, false, 100));
    }

    /**
     * Get the cadence of the tower depending on the active updates on this
     * 
     * @see Tower#getCadence()
     */
    @Override
    public int getCadence() {
        double finalCadence = this.baseCadence;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("cadence")) {
            if (mod.isMultiplier()) {
                finalCadence *= mod.getValue();
            } else {
                finalCadence += mod.getValue();
            }
        }
    }
        return Math.max(1, (int) Math.round(finalCadence));
    }

    /**
     * get the range of the tower depending on the active updates on this
     * 
     * @see Tower#getRange()
     */
    @Override
    public int getRange() {
        double totalRange = this.baseRange;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("range")) {
            if (mod.isMultiplier()) {
                totalRange *= mod.getValue();
            } else {
                totalRange += mod.getValue();
            }
        }
    }
        return (int)totalRange;
    }


    /**
     * get the base damage of the tower depending on the active updates on this
     * 
     * @see Tower#getDamage()
     */
    @Override
    public int getDamage() {
        double totalDamage = this.baseDamage;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("damage")) {
            if (mod.isMultiplier()) {
                totalDamage *= mod.getValue();
            } else {
                totalDamage += mod.getValue();
            }
        }
    }
        return (int) Math.round(totalDamage);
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
     * Get active upgrades on this
     * @return active upgrades of this
     */
    public List<StatModifier> getActiveUpgrades() {
        return this.activeUpgrades;
    }

    /**
     * Get allowed upgrades of this
     * @return allowed upgrades of this
     */
    public List<StatModifier> getAllowedUpgrades() {
        return this.allowedUpgrades;
    }

    /**
     * Adds an upgrade to the Monkey Dart Tower.
     * 
     * @param upgrade The modifier to be added.
     */
    @Override
    public void addUpgrade(StatModifier upgrade) {
        this.activeUpgrades.add(upgrade);
    }

    /**
     * Remove the upgrade from the Monkey Dart Tower.
     * 
     * @param upgrade The modifier to be removed.
     */
    @Override
    public void removeUpgrade(StatModifier upgrade) {
        if (!this.activeUpgrades.contains(upgrade)) {
            System.out.println(upgrade + " doesn't exits on this tower");
        }
        this.activeUpgrades.remove(upgrade);
    }

    /**
     * Checks if the MonkeyDartTower already has a specific upgrade.
     * 
     * @param upgrade The modifier to check.
     * 
     * @return <code>true</code> if the MonkeyDartTower Object has already the upgrade, <code>false</code> otherwise.
     */
    @Override
    public boolean hasUpgrade(StatModifier upgrade) {
        return this.activeUpgrades.contains(upgrade);
    }

    /**
     * Checks if the MonkeyDartTower is allowed to have this upgrade and doesn't already own
     * it
     * 
     * @param upgrade The modifier to test.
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

    /**
     * @see Upgradeable#buyUpgrade(Player, StatModifier)
     */
    public void buyUpgrade(Player p, StatModifier upgrade){
        int price = upgrade.getCost();

        if(!this.canAcceptUpgrade(upgrade)){
            System.out.println("The tower " + this + " cannot have the upgrade \n" + upgrade);
        }

        if(this.hasUpgrade(upgrade)){
            System.out.println("The upgrade " + this + " -> " + upgrade + "is already acquired\n");
        }

        if(p.getMoney() >= price){
            p.setMoney(p.getMoney() - price);
            this.addUpgrade(upgrade);
            System.out.println("The upgrade " + upgrade + " was added to the tower \n" + this);
        }   
        else{
            System.out.println("Sorry, you don't have the funds to buy the upgrade \n" + upgrade);
        }
    }

    /**
     * @see Upgradeable#sellUpgrade(Player, StatModifier)
     */
    public void sellUpgrade(Player p, StatModifier upgrade){
        if (!this.hasUpgrade(upgrade)) {
            System.out.println("Error: The tower does not have the upgrade: " + upgrade.getStatName());
            return; 
        }

        int sellPrice = (int) (upgrade.getCost() * 0.5);
        this.removeUpgrade(upgrade);
        p.setMoney(p.getMoney() + sellPrice);

        System.out.println("Success! Sold " + upgrade.getStatName() + " for " + sellPrice + "$.");
        System.out.println("New balance: " + p.getMoney());
    }

    /**
     * @see Tower#getTextualRepresentation()
     */
    @Override
    public String getTextualRepresentation(){
        String upgrades = this.activeUpgrades.isEmpty() ? "None" : this.activeUpgrades.toString();
        return super.getTextualRepresentation() + " / Upgrade(s) " + this.activeUpgrades.size() + " : " + upgrades;
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🐒";
    }

}