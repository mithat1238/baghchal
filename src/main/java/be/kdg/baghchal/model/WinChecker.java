package be.kdg.baghchal.model;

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

                    if (moveService.heeftMogelijkeZet(s, r, c)) return false;
                }
            }
        }
        return true;
    }
}