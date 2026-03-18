package be.kdg.baghchal.model;

public class GameModel {
    private final GameState state;
    private final MoveService moveService;
    private final AiService aiService;
    private final WinChecker winChecker;
    private final boolean tegenAi;

    private int selR = -1, selC = -1;

    // ── Nieuw: zetenteller en starttijd ──────────────────────────────────────
    private int  aantalZetten = 0;
    private final long startTijd = System.currentTimeMillis();

    public GameModel(boolean tegenAi, String beginner, String rol, String naamGeit, String naamTijger) {
        this.state = new GameState(naamGeit, naamTijger);
        this.moveService = new MoveService();
        this.aiService = new AiService(moveService);
        this.winChecker = new WinChecker(moveService);
        this.tegenAi = tegenAi;

        state.setGeitAanBeurt(true);
    }

    public String getNaamGeit()   { return state.getNaamGeit(); }
    public String getNaamTijger() { return state.getNaamTijger(); }

    public void verwerkKlik(int r, int c) {
        if (state.isGeitAanBeurt()) {
            if (state.getGeitenInVoorraad() > 0) {
                moveService.plaatsGeit(state, r, c);
            } else {
                behandelSelectie(r, c, Piece.GOAT);
            }
        } else {
            behandelSelectie(r, c, Piece.TIGER);
        }
    }

    private void behandelSelectie(int r, int c, Piece eigenStuk) {
        Piece geklikt = state.getBord()[r][c];

        if (geklikt == eigenStuk) {
            selR = r;
            selC = c;
        } else if (selR != -1 && geklikt == Piece.EMPTY) {
            if (eigenStuk == Piece.GOAT) {
                moveService.verplaatsGeit(state, selR, selC, r, c);
            } else {
                moveService.verplaatsTijger(state, selR, selC, r, c);
            }
            selR = -1;
            selC = -1;
            aantalZetten++;   // tel elke voltooide zet
        }
    }

    public int getStukType(int r, int c) {
        Piece p = state.getBord()[r][c];
        if (p == Piece.TIGER) return 1;
        if (p == Piece.GOAT) return 2;
        return 0;
    }

    public boolean hasSelectie()      { return selR != -1; }
    public int getSelRij()            { return selR; }
    public int getSelCol()            { return selC; }
    public boolean isGeitAanBeurt()   { return state.isGeitAanBeurt(); }
    public int getGeitenInVoorraad()  { return state.getGeitenInVoorraad(); }
    public int getOpgegetenGeiten()   { return state.getOpgegetenGeiten(); }
    public boolean isTegenAi()        { return tegenAi; }
    public boolean isSpelVoorbij()    { return winChecker.geitenWinnen(state) || winChecker.tijgersWinnen(state); }

    public String getWinnaarTekst() {
        if (winChecker.tijgersWinnen(state)) return "Tijgers winnen! 🐯";
        if (winChecker.geitenWinnen(state))  return "Geiten winnen! 🐐";
        return "";
    }

    public void doeAiZet() {
        aiService.doeZet(state);
        aantalZetten++;   // AI-zet ook meetellen
    }

    /** Totaal aantal voltooide zetten in dit spel. */
    public int getAantalZetten() {
        return aantalZetten;
    }

    /** Speelduur in seconden vanaf het aanmaken van het model. */
    public int getSpeelduurSeconden() {
        return (int) ((System.currentTimeMillis() - startTijd) / 1000);
    }

    /** Geeft "goat" of "tiger" terug als winnaar-string voor de database. */
    public String getWinnaarVoorDb() {
        if (winChecker.tijgersWinnen(state)) return "tiger";
        if (winChecker.geitenWinnen(state))  return "goat";
        return "";
    }
}