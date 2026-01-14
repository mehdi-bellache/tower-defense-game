package towerdefense;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;

public class debugTowerDefenseMain {
    public static void main(String[] args) {
        Board bdisplay10X20 = new ClassicalBoard(10, 20);
        bdisplay10X20.display();
    }
}
