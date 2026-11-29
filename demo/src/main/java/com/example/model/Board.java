/**
* Manages the layout grid, controlling randomized object placement, tile positioning, and
* pair validation between flipped items.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.model;
import java.util.ArrayList;
import java.util.Collections;
import com.example.model.GameObject.ObjectType;

public class Board {
    private Difficulty difficulty = Difficulty.MEDIUM;  //temp static difficulty

    ArrayList<GameObject> tiles = new ArrayList<>(difficulty.getPairs()*2);
    private final ObjectType[] types = ObjectType.values();

    public void generateBoard(){
        clearBoard();
        for(int i = 0; i < difficulty.getPairs(); i++) {        
                GameObject obj = new GameObject(types[i]);
                GameObject obj2 = new GameObject(types[i]);
                tiles.add(obj);
                tiles.add(obj2);
            }
            shuffleBoard();
    }

    public void shuffleBoard(){
        Collections.shuffle(tiles);
    }

    public void clearBoard(){
        tiles.clear();
    }

    public int getTiles(){
        return difficulty.getPairs() * 2;
    }

    public boolean isComplete(){

    }

    public int getRemainingPairs(){

    }

}
