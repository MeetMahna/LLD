//public class XTurnState implements GameState {
//    @Override
//    public void next(GameContext context, Player player, boolean hasWon) {
//        if (hasWon) {
//            context.setState(player.getSymbol() == Symbol.X ? new XWonState() : new OWonState());
//        } else {
//            // Switch to OTurnState
//            context.setState(new OTurnState());
//        }
//    }
//
//    @Override
//    public boolean isGameOver() {
//        System.out.println("checking X turn state game over");
//        return false;
//    }
//}

public class XTurnState implements GameState {

    @Override
    public void handle(GameContext context) {
        TicTacToeGame game = context.getGame();
        Player player = game.getXPlayer();
        Position move = player.makeMove(context.getGame().getBoard());
        game.getBoard().makeMove(move, player.getSymbol());
        game.getBoard().checkGameState(context, player);
    }
}
