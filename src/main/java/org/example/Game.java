package org.example;

import java.util.List;

public class Game {
    private Board board;
    private Dice dice;
    private List<Player> players;
    private int currPlayerIndex;
    private GameState gameState;

    public Game(Board board, Dice dice, List<Player> players){
        this.board=board;
        this.dice=dice;
        this.players=players;
        this.currPlayerIndex=0;
        gameState= GameState.IN_PROGRESS;
    }

    public void playTurn(){
        if(gameState!=GameState.IN_PROGRESS) return;

        Player player = players.get(currPlayerIndex);
        int diceValue = dice.roll();

        int newPosition = board.getFinalPosition(player.getPosition(),diceValue);

        player.setPosition(newPosition);

        if(newPosition==board.getSize()){
            gameState= GameState.WON;
            System.out.println(player.getName() + " wins!");
            return;
        }

        currPlayerIndex= (currPlayerIndex+1) % players.size();
    }




}
