package towerdefense.filters;

import java.util.*;

import towerdefense.towers.tools.evolutions.Upgradeable;

public class StillUpgreadableTowerFilter {
    
    public List<Upgradeable> filter(List<Upgradeable> activeUpgradableTowers){
        List<Upgradeable> upgradeableTowers = new ArrayList<>();
        for(Upgradeable tower: activeUpgradableTowers){
            if(tower.getPurchasableUpgrades() != null){
                upgradeableTowers.add(tower);
            }
        }
        return upgradeableTowers;
    }

}
