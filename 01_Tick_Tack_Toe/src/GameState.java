//// GameState Interface
//public interface GameState {
//    void next(GameContext context, Player player, boolean hasWon);
//    boolean isGameOver();
//}

public interface GameState {
    void handle(GameContext context);
}
