//public class TicTacToeGame implements BoardGame {
//    private Board board;
//    private Player playerX;
//    private Player playerO;
//    private Player currentPlayer;
//    private GameContext gameContext;
//    int turns = 0;
//
//    // Initializes the game board and players with their respective strategies.
//    // Sets the current player to playerX. can be set to playerO as well
//    public TicTacToeGame(PlayerStrategy xStrategy, PlayerStrategy oStrategy,
//                         int rows, int columns) {
//        board = new Board(rows, columns);
//        playerX = new Player(Symbol.X, xStrategy);
//        playerO = new Player(Symbol.O, oStrategy);
//        currentPlayer = playerX;
//        gameContext = new GameContext();
//    }
//
//    @Override
//    // Loop continues until the game state indicates that the game is over.
//    public void play() {
//        do {
//            // print the current state of the game
//            board.printBoard();
//            // current player makes the move
//            Position move = currentPlayer.getPlayerStrategy().makeMove(board);
//            board.makeMove(move, currentPlayer.getSymbol());
//            // checks game state for win/draw
//            board.checkGameState(gameContext, currentPlayer);
//            switchPlayer();
//            System.out.println("Current State -> " + gameContext.getCurrentState());
//            turns++;
//        } while (!gameContext.isGameOver() && turns < board.getRows() * board.getColumns());
//        announceResult();
//    }
//
//    // Alternates the current player after each move.
//    // Ensures both players take turns
//    private void switchPlayer() {
//        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
//    }
//
//    // Displays the outcome of the game based on the final game state.
//    private void announceResult() {
//        GameState state = gameContext.getCurrentState();
//        board.printBoard();
//        if (state instanceof XWonState) {
//            System.out.println("Player X wins!");
//        } else if (state instanceof OWonState) {
//            System.out.println("Player O wins!");
//        } else {
//            System.out.println("It's a draw!");
//        }
//    }
//
//    public Player getXPlayer() {
//        return playerX;
//    }
//
//    public Player getOPlayer() {
//        return playerO;
//    }
//}

public class TicTacToeGame {
    private final Board board;
    private final Player xPlayer;
    private final Player oPlayer;
    private final GameContext context;

    public TicTacToeGame(int rows, int cols, PlayerStrategy xStrategy, PlayerStrategy oStrategy) {
        this.board = new Board(rows, cols);
        this.xPlayer = new Player(Symbol.X, xStrategy);
        this.oPlayer = new Player(Symbol.O, oStrategy);
        this.context = new GameContext(this, new XTurnState());
    }

    public void play() {
        while (!isGameOver()) {
            board.printBoard();
            System.out.println("Current State -> " + context.getCurrentState().getClass().getSimpleName());
            context.handle();
        }
        System.out.println("* * * * * * * * ");
        System.out.println("Current State -> " + context.getCurrentState().getClass().getSimpleName());
        board.printBoard();
        announceResult();
    }

    private boolean isGameOver() {
        GameState state = context.getCurrentState();
        return state instanceof XWonState ||
                state instanceof OWonState ||
                state instanceof DrawState;
    }

    // Displays the outcome of the game based on the final game state.
    private void announceResult() {
        GameState state = context.getCurrentState();
        // board.printBoard();
        if (state instanceof XWonState) {
            System.out.println("Player X wins!");
        } else if (state instanceof OWonState) {
            System.out.println("Player O wins!");
        } else if (state instanceof DrawState){
            System.out.println("It's a draw!");
        }
        else {
            System.out.println("Invalid Result State");
        }
    }

    public Board getBoard() {
        return board;
    }

    public Player getXPlayer() {
        return xPlayer;
    }

    public Player getOPlayer() {
        return oPlayer;
    }

}
