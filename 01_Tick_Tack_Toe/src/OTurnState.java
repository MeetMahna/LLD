//public class OTurnState implements GameState {
//    @Override
//    public void next(GameContext context, Player player, boolean hasWon) {
//        if (hasWon) {
//            context.setState(player.getSymbol() == Symbol.X ? new XWonState() : new OWonState());
//        }
//        else {
//            context.setState(new XTurnState());
//        }
//    }
//
//    @Override
//    public boolean isGameOver() {
//        return false;
//    }
//}

public class OTurnState implements GameState {

    @Override
    public void handle(GameContext context) {
        TicTacToeGame game = context.getGame();
        Player player = game.getOPlayer();
        Position move = player.makeMove(context.getGame().getBoard());
        game.getBoard().makeMove(move, player.getSymbol());
        game.getBoard().checkGameState(context, player);
    }
}
