package towerdefense.util;

public enum Effect {
    SLOWED(1,0.5),
    FREEZE(1,1.0),
    NONE(0,1.0);

    private final int duration;
    private final double speedEffect;
    /**
     * constructor of Effect
     * @param duration the time the effect will last for
     * @param speedEffect the speed effect that will be applied on the ballon
     */
    Effect(int duration, double speedEffect){
        this.duration = duration;
        this.speedEffect = speedEffect; 
    }
    /**
     * getter for the duration of the effect
     * @return the duration of this effect
     */
    public int getDuration(){ return this.duration;}

    /**
     * getter for the speedEffect
     * @return speedEffect
     */

    public double getSpeedEffect(){ return this.speedEffect;}
}


