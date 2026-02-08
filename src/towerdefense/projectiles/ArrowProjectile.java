package towerdefense.projectiles;

import towerdefense.balloons.Balloon;
import towerdefense.util.*;
public class ArrowProjectile extends Projectile {
    /**
     * constructor for the arrowProjectile class
     * @param damage the damage of the projectile
     * @param target the target of the projectile a balloon
     * @param position the position of the projectile
     */
    public ArrowProjectile(double damage, Balloon target, Position position){
        super(damage, target, position);
    }
    
    @Override
    public void applyEffect(){};
}
