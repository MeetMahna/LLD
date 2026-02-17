//public class GameContext {
//    private GameState currentState;
//
//    public GameContext() {
//        currentState = new XTurnState(); // Start with X's turn
//    }
//
//    public void setState(GameState state) {
//        this.currentState = state;
//    }
//
//    public void next(Player player, boolean hasWon) {
//        currentState.next(this, player , hasWon);
//    }
//
//    public boolean isGameOver() {
//        return currentState.isGameOver();
//    }
//
//    public GameState getCurrentState() {
//        return currentState;
//    }
//}

public class GameContext {

    private GameState state;
    private final TicTacToeGame game;

    public GameContext(TicTacToeGame game, GameState initialState) {
        this.game = game;
        this.state = initialState;
    }

    public void handle() {
        state.handle(this);
    }

    public void next(Player player, boolean hasWon) {
        if (hasWon) {
            if (player.getSymbol() == Symbol.X) {
                setState(new XWonState());
            } else {
                setState(new OWonState());
            }
            return;
        }

        // Switch turn
        if (player.getSymbol() == Symbol.X) {
            setState(new OTurnState());
        } else {
            setState(new XTurnState());
        }
    }


    public void setState(GameState state) {
        this.state = state;
    }

    public GameState getCurrentState() {
        return state;
    }

    public TicTacToeGame getGame() {
        return game;
    }
}
