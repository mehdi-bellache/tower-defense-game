package towerdefense.towers.evolutions;

import towerdefense.Player;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.statmodifier.StatModifier;


/**
 * Manages the purchasing and selling of tower upgrades.
 * This class handles the transactions between the player's gold and the tower's statistics.
 */
public class UpgradeManager {
    

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    public UpgradeManager(){};


    /**
     * Facilitates the purchase of an upgrade for a specific tower.
     * @param p the player who is buying the upgrade
     * @param t the tower to be upgraded
     * @param upgrade the stat modifier to apply to the tower
     */
    public static void buyUpgrade(Player p, Tower t,StatModifier upgrade){

        int price = upgrade.getCost();

        if(!t.canAcceptUpgrade(upgrade)){
            System.out.println("The tower " + t + " cannot have the upgrade \n" + upgrade);
        }

        if(t.hasUpgrade(upgrade)){
            System.out.println("The upgrade " + t + " -> " + upgrade + "is already acquired\n");
        }

        if(p.getMoney() >= price){
            p.setMoney(p.getMoney() - price);
            t.addUpgrade(upgrade);
            System.out.println("The upgrade " + upgrade + " was added to the tower \n" + t);
        }   
        else{
            System.out.println("Sorry, you don't have the funds to buy the upgrade \n" + upgrade);
        }
        
    }

    /**
     * Facilitates the selling of an upgrade from a specific tower.
     * @param p the player who will receive the refund
     * @param t the tower from which to remove the upgrade
     * @param upgrade the stat modifier to be sold
     */
    public static void sellUpgrade(Player p, Tower t, StatModifier upgrade) {
    
        if (!t.hasUpgrade(upgrade)) {
            System.out.println("Error: The tower does not have the upgrade: " + upgrade.getStatName());
            return; 
        }
        int sellPrice = (int) (upgrade.getCost() * 0.5);
        t.removeUpgrade(upgrade);
        p.setMoney(p.getMoney() + sellPrice);
        System.out.println("Success! Sold " + upgrade.getStatName() + " for " + sellPrice + "$.");
        System.out.println("New balance: " + p.getMoney());

}

}




