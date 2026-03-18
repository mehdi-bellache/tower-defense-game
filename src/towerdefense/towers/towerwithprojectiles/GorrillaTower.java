package towerdefense.towers.towerwithprojectiles;

import towerdefense.Player;
import towerdefense.boards.Board;
import towerdefense.projectiles.SharpDartProjectile ;
import towerdefense.strategy.Strategy ;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.Upgradeable;
import towerdefense.towers.evolutions.statmodifier.*;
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
     * Add to the complete list and the list of upgradeable towers
     * @see Tower#addToBoard(Board)
     */
    @Override
    public void addToBoard(Board board) {
        super.addToBoard(board);
        board.addUpgradableTower(this);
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
        return super.getTextualRepresentation() + " / Upgrade(s) : " + upgrades;
    }

}