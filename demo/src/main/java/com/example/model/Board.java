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
import java.util.Arrays;
import java.util.Collections;

import com.example.model.GameObject.ObjectType;

public class Board {
    private Difficulty difficulty;
    private ArrayList<GameObject> tiles = new ArrayList<>();
    private final ObjectType[] types = ObjectType.values();

    public Board(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.tiles = new ArrayList<>(difficulty.getPairs() * 2);
    }

    public void generateBoard(){
        ArrayList<ObjectType> availableTypes = new ArrayList<>(Arrays.asList(types));
        Collections.shuffle(availableTypes);        // shuffled list of types to make selection between rounds less static

        clearBoard();
        for(int i = 0; i < difficulty.getPairs(); i++) {        
                GameObject obj = new GameObject(availableTypes.get(i));
                GameObject obj2 = new GameObject(availableTypes.get(i));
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

    public ArrayList<GameObject> getTiles(){
        return tiles;
    }

    public boolean isComplete(){
        return !tiles.isEmpty() && getRemainingPairs() == 0;
    }

    public int getRemainingPairs(){
        int count = 0;
        for (GameObject tile : tiles) {
            if(tile.getState() != GameObject.State.MATCHED){
                count++;
            }
        }
        return count/2;
    }

    public int getColumns() {
    return difficulty.getColumns();
    }

    public int getRows() {
        return difficulty.getRows();
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

}
