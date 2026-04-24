package towerdefense.game;

import towerdefense.projectiles.*;
import towerdefense.util.Effect;

/**
 * Constants of the different game elements:
 * - Towers
 * - Projectiles
 * - Balloons
 * - Player
 * These data are fixed. Therefore, it is not possible to modify the basic elements of the game.
 */
public final class GameConstants {

    // Towers
     // Monkey Dart Tower  
     public static final int MONKEY_TOWER_COST = 200;
     public static final int MONKEY_TOWER_RANGE = 100;
     public static final int MONKEY_TOWER_CADANCE = 7;
     public static final Projectile MONKEY_TOWER_PROJECTILE = new DartProjectile();

     // Needle Tower  
     public static final int NEEDLE_TOWER_COST = 300;
     public static final int NEEDLE_TOWER_RANGE = 80;
     public static final int NEEDLE_TOWER_CADANCE = 5;
     public static final Projectile NEEDLE_TOWER_PROJECTILE = new NeedleProjectile();

     // Sniper Monkey Tower  
     public static final int SNIPER_TOWER_COST = 500;
     public static final int SNIPER_TOWER_RANGE = -1;
     public static final int SNIPER_TOWER_CADANCE = 10;
     public static final Projectile SNIPER_TOWER_PROJECTILE = new VerySharpDartProjectile();

     // Bomb Tower  
     public static final int BOMB_TOWER_COST = 600;
     public static final int BOMB_TOWER_RANGE = 150;
     public static final int BOMB_TOWER_CADANCE = 16;
     public static final Projectile BOMB_TOWER_PROJECTILE = null; // /!\ Board must be initialized

     // Gorilla Tower  
    public static final int GORILLA_TOWER_COST = 300;
    public static final int GORILLA_TOWER_RANGE = 80;
    public static final int GORILLA_TOWER_CADANCE = 5;
    public static final Projectile GORILLA_TOWER_PROJECTILE = new SharpDartProjectile();

     // Freeze Tower  
     public static final int FREEZE_TOWER_COST = 500;
     public static final int FREEZE_TOWER_RANGE = 100;
     public static final int FREEZE_TOWER_CADANCE = 15;
     public static final Effect FREEZE_TOWER_EFFECT = Effect.FREEZE;

     // Slow Tower  
     public static final int SLOW_TOWER_COST = 400;
     public static final int SLOW_TOWER_RANGE = 100;
     public static final int SLOW_TOWER_CADANCE = 10;
     public static final Effect SLOW_TOWER_EFFECT = Effect.SLOWED;

    // Projectiles
     public static final int DART_DAMAGE = 1;

     public static final int NEEDLE_DAMAGE = 1;

     public static final int SHARP_DART_DAMAGE = 2;

     public static final int VERY_SHARP_DART_DAMAGE = 4;

     public static final int BOMB_DAMAGE = 2;
     public static final int BOMB_DAMAGE_ZONE = 1;

     public static final int EXTRA_BOMB_DAMAGE = 2;
     public static final int EXTRA_BOMB_DAMAGE_ZONE = 2;

    // Balloons
     // Cumulus Balloon
     public static final double CUMULUS_LIFE = 1.0;
     public static final double CUMULUS_SPEED = 1.0;

     // Zephyr Balloon
     public static final double ZEPHYR_LIFE = 0.8;
     public static final double ZEPHYR_SPEED = 1.5;

     // Stratus Balloon
     public static final double STRATUS_LIFE = 2.0;
     public static final double STRATUS_SPEED = 0.5;

    
    // Player Stats
    public static final int PLAYER_STARTING_LIFE = 20;
    public static final int PLAYER_STARTING_MONEY = 800;



    
}
