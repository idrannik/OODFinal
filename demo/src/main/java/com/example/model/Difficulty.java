/**
* Stores configuration parameters for difficulty levels, such as grid dimensions, time
* limits, and target match counts.
*
* 
* @Project CSCI 428
* @date 11/26/ 2026
*/

package com.example.model;

    public enum Difficulty{
        EASY(2,4,30), 
        MEDIUM(4,4,45),
        HARD(4,6,60);

        private final int rows;
        private final int columns;
        private final int seconds;

        Difficulty(int rows, int columns, int seconds) {
            this.rows = rows;
            this.columns = columns;
            this.seconds = seconds;
        }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPairs() {
        return (rows * columns) / 2;
    }

    }
    

