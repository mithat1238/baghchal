package be.kdg.baghchal.Model;

public class WinChecker {
    private final MoveService moveService;

    public WinChecker(MoveService moveService) {
        this.moveService = moveService;
    }

    public boolean tijgersWinnen(GameState s) {
        return s.getOpgegetenGeiten() >= 5;
    }

    public boolean geitenWinnen(GameState s) {
        Piece[][] b = s.getBord();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (b[r][c] == Piece.TIGER) {
                    for (int[] nb : moveService.getMogelijkeBuren(r, c)) {
                        if (b[nb[0]][nb[1]] == Piece.EMPTY) return false;
                    }

                }
            }
        }
        return true;
    }
}