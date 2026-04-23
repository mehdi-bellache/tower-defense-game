package towerdefense.game;

import towerdefense.projectiles.*;
import towerdefense.util.Effect;

public class GameConstants {

    // Towers
     // Monkey Dart Tower  
     public static final int MONKEY_DART_COST = 200;
     public static final int MONKEY_DART_RANGE = 100;
     public static final int MONKEY_DART_CADANCE = 7;
     public static final Projectile MONKEY_PROJECTILE = new DartProjectile();

     // Needle Tower  
     public static final int NEEDLE_DART_COST = 300;
     public static final int NEEDLE_DART_RANGE = 80;
     public static final int NEEDLE_DART_CADANCE = 5;
     public static final Projectile NEEDLE_PROJECTILE = new NeedleProjectile();

     // Sniper Monkey Tower  
     public static final int SNIPER_DART_COST = 500;
     public static final int SNIPER_DART_RANGE = -1;
     public static final int SNIPER_DART_CADANCE = 10;
     public static final Projectile SNIPER_PROJECTILE = new VerySharpDartProjectile();

     // Bomb Tower  
     public static final int BOMB_DART_COST = 600;
     public static final int BOMB_DART_RANGE = 150;
     public static final int BOMB_DART_CADANCE = 16;
     public static final Projectile BOMB_PROJECTILE = new BombProjectile();

     // Gorilla Tower  
    public static final int GORILLA_DART_COST = 300;
    public static final int GORILLA_DART_RANGE = 80;
    public static final int GORILLA_DART_CADANCE = 5;
    public static final Projectile GORILLA_PROJECTILE = new SharpDartProjectile();

     // Freeze Tower  
     public static final int FREEZE_DART_COST = 500;
     public static final int FREEZE_DART_RANGE = 100;
     public static final int FREEZE_DART_CADANCE = 15;
     public static final Effect FREEZE_EFFECT = Effect.FREEZE;

     // Slow Tower  
     public static final int SLOW_DART_COST = 400;
     public static final int SLOW_DART_RANGE = 100;
     public static final int SLOW_DART_CADANCE = 10;
     public static final Effect SLOW_EFFECT = Effect.SLOWED;

    // Projectiles
     public static final int DART_DAMAGE = 1;

     public static final int NEEDLE_DAMAGE = 1;

     public static final int SHARP_DART_DAMAGE = 2;

     public static final int VERY_SHARP_DART_DAMAGE = 4;

     public static final int BOMB_DAMAGE = 2;
     public static final int BOMB_DAMAGE_ZONE = 1;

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
    public static final int STARTING_LIFE = 20;
    public static final int STARTING_MONEY = 800;



    
}
