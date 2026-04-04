package towerdefense.filter ; 

import java.util.List ;
import java.util.ArrayList ;

import towerdefense.player.actions.* ;
import towerdefense.towers.tools.evolutions.statmodifier.* ;

public class BuyUpgradeFilter{

    public BuyUpgradeFilter(){};


    public List<StatModifier> filter(double cost, List<StatModifier> upgrades ){


        List<StatModifier> newList = new ArrayList<>() ;

        for( StatModifier b : upgrades){
            if (b.getCost() <= cost){
                newList.add(b) ;
            }
        }
        
        return newList ;

    }

}