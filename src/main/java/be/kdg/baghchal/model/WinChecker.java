package be.kdg.baghchal.model;

public class WinChecker {
    private final MoveService moveService;

    public WinChecker(MoveService moveService) {
        this.moveService = moveService;
    }

    public boolean tijgersWinnen(GameState s) {
        return s.getOpgegetenGeiten() >= 5;
    }

    // Geiten winnen als ALLE tijgers geblokkeerd zijn:
    // een tijger is geblokkeerd als hij geen normale stap én geen sprong kan doen
    public boolean geitenWinnen(GameState s) {
        Piece[][] b = s.getBord();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (b[r][c] == Piece.TIGER) {
                    // Als deze tijger nog een zet kan doen, winnen geiten NIET
                    if (moveService.heeftMogelijkeZet(s, r, c)) return false;
                }
            }
        }
        return true;
    }
}