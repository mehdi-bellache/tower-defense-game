package towerdefense.towers.evolutions;

import java.util.Map ;
import java.util.HashMap ;


/** A class for UpgradeRegistry */
public class UpgradeRegistry {


    /** mods An HashMap that stores the keys( unique ID's) and values( StatModifier Objects) */
    private HashMap<String, StatModifier> mods ;



    /** Constructor that creats an empty UpgradeRegistry object. */
    public UpgradeRegistry(){
        this.mods = new HashMap<>() ;
    }


    /**
     * Adds a new upgrade to the registry.
     * 
     * @param id the id of UpgradeRegistry object
     * @param mod the mod of UpgradeRegistry object
     */
    public void register(String id, StatModifier mod){
        this.mods.put(id, mod);
    }


    /**
     *  Returns the mod of the UpgradeRegistry Object
     * 
     * @param id the id of UpgradeRegistry object
     * 
     * @return mod the mod of UpgradeRegistry Object
     */
    public StatModifier getMod(String id) {
        return this.mods.get(id) ;
    }

}