package towerdefense.towers.towerwithprojectiles;

import towerdefense.projectiles.Projectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

public abstract class BaseProjectileTower extends Tower implements ProjectileTower {

    protected final ProjectileTowerLogic projectileLogic;

    public BaseProjectileTower(int cost, int range, int cadence, Position position, Strategy strategy, Projectile projectile) {
        super(cost, range, cadence, position, strategy);
        this.projectileLogic = new ProjectileTowerLogic(projectile);
    }

    @Override
    public Projectile getProjectile() {
        return projectileLogic.getProjectile();
    }

    @Override
    public void applyDamage() {
        projectileLogic.applyDamage(this.getTargets());
    }

    @Override
    public void act(int currentTick) {
        if (this.canShoot(currentTick)) {
            this.applyDamage();
            this.setLastShootTime(currentTick);
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof ProjectileTower)) return false;
        ProjectileTower other = (ProjectileTower) o;
        return this.getProjectile().getClass().equals(other.getProjectile().getClass());
    }
}