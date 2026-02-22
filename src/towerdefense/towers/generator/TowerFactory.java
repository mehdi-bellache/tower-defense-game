package towerdefense.towers.generator;

import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * Encapsulates the tower factory in a type (instead of using Function<Position,Tower>)
 */
public interface TowerFactory {
    
    /**
     * Create a tower of a certain type (equivalent to Tower t = new ....Tower(pos,strategy))
     * @param pos the position on which the tower should be placed
     * @return the tower create
     */
    Tower create(Position pos);
}
