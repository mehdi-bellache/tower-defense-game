package towerdefense.towers.evolutions ; 

import towerdefense.towers.evolutions.statmodifier.* ;

public interface Upgradeable{

    public void addUpgrade(StatModifier upgrade);

    public void removeUpgrade(StatModifier upgrade);

    public boolean hasUpgrade(StatModifier upgrade);

    public boolean canAcceptUpgrade(StatModifier upgrade);

    public void addAllowedUpgrade(StatModifier upgrade);
  
}