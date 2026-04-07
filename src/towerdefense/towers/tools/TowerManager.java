package towerdefense.towers.tools;

import java.util.*;

import towerdefense.player.Player;
import towerdefense.towers.specs.TowerSpec;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.Position;

/**
 * Manage the towers without building them, generic to all towers
 * 
 */
public class TowerManager {

    private TowerGenerator generator; 
    private Player player;

    public TowerManager(TowerGenerator generator, Player player) {
        this.generator = generator;
        this.player = player;
    }

   
    /**
     * Filter the towers that the player can buy (sufficient money)
     * @return the towers that the player can buy
     */
    public List<TowerSpec> getAvailableSpecs() {
        List<TowerSpec> affordable = new ArrayList<>();
        for (TowerSpec spec : this.generator.getTowersRecipes()) {
            if (this.player.getMoney() >= spec.getCost()) {
                affordable.add(spec);
            }
        }
        return affordable;
    }

    /**
     * Buy a tower if the conditions are met.
     */
    public void buyTower(TowerSpec spec, Position pos) {
        // Modify with buyTower of player
    }
    
}
