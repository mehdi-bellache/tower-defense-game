package towerdefense.filter ; 

import java.util.List ;
import java.util.ArrayList ;

import towerdefense.player.actions.* ;

public class BuyTowerFilter{

    public BuyTowerFilter(){};

    // soit on cree nous la liste qui est passer dans le parametre 
    public List<BuyTowerAction> filter(double amount, List<BuyTowerAction> buyTowerActions ){


        List<BuyTowerAction> newList = new ArrayList<>() ;

        for( BuyTowerAction b : buyTowerActions){
            // if b.getAmount() < amount :
            // newList.add(b) ;
        }
        return newList ;

    }

}