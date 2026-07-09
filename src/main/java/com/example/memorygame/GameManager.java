package com.example.memorygame;

import javafx.concurrent.Task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameManager {
    private Card firstCard;
    private Card secondCard;
    private int moves;
    private int matches;
    private boolean busy;
    private Card[][] cards;
    private List<Integer> values;

    public GameManager() {
        values = new ArrayList<>();
        newGame();
    }

    public int getMoves() { return moves; }
    public int getMatches() { return matches; }
    public Card[][] getCards() { return cards; }

    public void cardClicked(Card card) {
        if (busy) {
            return;
        }

        if (firstCard == null) {
            firstCard = card;
            card.flip();
        } else if  (secondCard == null && card != firstCard) {
            secondCard = card;
            card.flip();
            moves++;

            if (firstCard.getSpriteIndex() == secondCard.getSpriteIndex()) {
                busy = true;
                matches++;
                delay(1000, () -> {
                    firstCard.setMatched(true);
                    secondCard.setMatched(true);
                    firstCard.hide();
                    secondCard.hide();
                    firstCard = null;
                    secondCard = null;
                    busy = false;
                });
            } else {
                busy = true;
                delay(1000, () -> {
                    firstCard.flip();
                    secondCard.flip();
                    firstCard = null;
                    secondCard = null;
                    busy = false;
                });
            }
        }
    }

    public int getTotalPairs() {
        return cards.length * cards[0].length / 2;
    }

    public boolean hasWon() {
        return matches == getTotalPairs();
    }

    private static void delay(long millis, Runnable continuation) {
        Task<Void> sleeper = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                try { Thread.sleep(millis); }
                catch (InterruptedException e) { }
                return null;
            }
        };
        sleeper.setOnSucceeded(event -> continuation.run());
        new Thread(sleeper).start();
    }

    private void createCards() {
        values.clear();

        for (int i = 0; i < 18; i++) {
            values.add(i);
            values.add(i);
        }

        Collections.shuffle(values);
        int index = 0;
        for (int row = 0; row < cards.length; row++) {
            for (int col = 0; col < cards[0].length; col++) {
                cards[row][col] = new Card(values.get(index++));
            }
        }
    }

    private void newGame() {
        busy = false;
        firstCard = null;
        secondCard = null;
        moves = 0;
        matches = 0;
        cards = new Card[6][6];
        createCards();
    }
}
