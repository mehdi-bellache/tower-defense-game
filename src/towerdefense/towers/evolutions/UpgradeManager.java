/*package towerdefense.towers.evolutions;

import towerdefense.Player;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.statmodifier.StatModifier;

public class UpgradeManager {
    
    // Really useful ? Can we remove it ? 
    public UpgradeManager(){};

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
}*/
