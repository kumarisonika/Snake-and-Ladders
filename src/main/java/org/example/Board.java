package org.example;

import java.util.Map;

public class Board {
    private int size;
    private Map<Integer,Snake> snakes;
    private Map<Integer,Ladder> ladders;

    public Board(int size, Map<Integer,Snake> snakes, Map<Integer,Ladder> ladders){
        this.size=size;
        this.snakes=snakes;
        this.ladders=ladders;
    }

    public int getFinalPosition(int currPos, int diceVale){
        int tantativePos= currPos + diceVale;

        //if position is overflowing the board, discard the move and return currPos
        if(tantativePos>size) return currPos;

        //check snake
        if(snakes.containsKey(tantativePos)){
            return snakes.get(tantativePos).getTail();
        }

        //check ladder
        if(ladders.containsKey(tantativePos)){
            return ladders.get(tantativePos).getEnd();
        }

        return tantativePos;
    }

    int getSize(){ return size; }
}
