package be.kdg.baghchal.model;

public class GameState {
    private final Piece[][] bord = new Piece[5][5];
    private boolean geitAanBeurt = true;
    private int geitenInVoorraad = 20;
    private int opgegetenGeiten = 0;
    private String naamGeit;
    private String naamTijger;

    public GameState(String naamGeit, String naamTijger) {
        this.naamGeit = naamGeit;
        this.naamTijger = naamTijger;

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) bord[r][c] = Piece.EMPTY;
        }
        bord[0][0] = bord[0][4] = bord[4][0] = bord[4][4] = Piece.TIGER;
    }

    public Piece[][] getBord() {
        return bord;
    }
    public boolean isGeitAanBeurt() {
        return geitAanBeurt;
    }
    public void setGeitAanBeurt(boolean b) {
        this.geitAanBeurt = b;
    }
    public int getGeitenInVoorraad() {
        return geitenInVoorraad;
    }
    public void setGeitenInVoorraad(int v) {
        this.geitenInVoorraad = v;
    }
    public int getOpgegetenGeiten() {
        return opgegetenGeiten;
    }
    public void setOpgegetenGeiten(int v) {
        this.opgegetenGeiten = v;
    }
    public String getNaamGeit() {
        return naamGeit;
    }
    public String getNaamTijger() {
        return naamTijger;
    }
}