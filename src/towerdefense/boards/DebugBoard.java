package towerdefense.boards;

import towerdefense.path.generators.GenerateDebugPath;
import towerdefense.path.generators.GeneratePath;

public class DebugBoard extends Board{
    
    /**
     * Create a classical board and generates its path
     */
    public DebugBoard(){
        super(10, 10, 1);
        this.generatePath();
    }
    
    /**
     * @see Board#generatePath()
     */
    @Override
    public void generatePath(){
        GeneratePath generator = new GenerateDebugPath(this); 
        generator.generate(); // In-place modification  

    }

}
