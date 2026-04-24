package towerdefense.projectiles;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.boards.Board;
import towerdefense.cell.Cell;

public abstract class DamageZoneProjectile extends Projectile {

    private Board board;

    /** damage zone by the bomb */
    protected int damageZone;

    public DamageZoneProjectile(double damage,int damageZone, Board board) {
        super(damage);
        this.board = board;
        this.damageZone = damageZone;
    }

    /**
     * Hit the balloons in the target balloon's impact zone
     * 
     * @see Projectile#hit(Balloon)
     */
    @Override
    public void hit(Balloon target){
        Cell currentCell = target.getCurrentCell();
        List<Cell> inDamageZoneCells = this.board.getAdjacentCells(currentCell,this.damageZone,true);
        inDamageZoneCells.add(currentCell); // Miss the current cell of the balloon otherwise
        for (Balloon b : this.board.getActiveBalloons()){
            if(inDamageZoneCells.contains(b.getCurrentCell())){
                b.shoot(this.damage);
            }
        }

    }

    /**
     * getter for the damage zone
     * 
     * @return the damage zone
     */
    public int damageZone() {
        return this.damageZone;
    }

    @Override
    public String toString() {
        return this.getClass().getName();
    }
    
}
