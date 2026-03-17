package be.kdg.baghchal.Model;

import java.util.ArrayList;
import java.util.List;

public class MoveService {

    public boolean zijnVerbonden(int r1, int c1, int r2, int c2) {
        int dr = Math.abs(r1 - r2);
        int dc = Math.abs(c1 - c2);
        if (dr > 1 || dc > 1) return false;
        if (dr == 1 && dc == 1) return (r1 + c1) % 2 == 0; //
        return true;
    }

    public boolean plaatsGeit(GameState s, int r, int c) {
        if (s.getBord()[r][c] != Piece.EMPTY) return false;
        s.getBord()[r][c] = Piece.GOAT;
        s.setGeitenInVoorraad(s.getGeitenInVoorraad() - 1);
        s.setGeitAanBeurt(false);
        return true;
    }

    public boolean verplaatsGeit(GameState s, int vr, int vc, int nr, int nc) {
        if (zijnVerbonden(vr, vc, nr, nc) && s.getBord()[nr][nc] == Piece.EMPTY) {
            s.getBord()[vr][vc] = Piece.EMPTY;
            s.getBord()[nr][nc] = Piece.GOAT;
            s.setGeitAanBeurt(false);
            return true;
        }
        return false;
    }

    public boolean verplaatsTijger(GameState s, int vr, int vc, int nr, int nc) {
        Piece[][] b = s.getBord();
        int dr = Math.abs(nr - vr);
        int dc = Math.abs(nc - vc);

        // Normale stap
        if (dr <= 1 && dc <= 1 && zijnVerbonden(vr, vc, nr, nc) && b[nr][nc] == Piece.EMPTY) {
            b[vr][vc] = Piece.EMPTY;
            b[nr][nc] = Piece.TIGER;
            s.setGeitAanBeurt(true);
            return true;
        }

        if ((dr == 2 && dc == 0) || (dr == 0 && dc == 2) || (dr == 2 && dc == 2)) {
            if (dr == 2 && dc == 2 && (vr + vc) % 2 != 0) return false;
            int mr = (vr + nr) / 2;
            int mc = (vc + nc) / 2;
            if (b[mr][mc] == Piece.GOAT && b[nr][nc] == Piece.EMPTY) {
                b[vr][vc] = Piece.EMPTY;
                b[mr][mc] = Piece.EMPTY;
                b[nr][nc] = Piece.TIGER;
                s.setOpgegetenGeiten(s.getOpgegetenGeiten() + 1);
                s.setGeitAanBeurt(true);
                return true;
            }
        }
        return false;
    }


    public List<int[]> getMogelijkeBuren(int r, int c) {
        List<int[]> buren = new ArrayList<>();
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = r + dr, nc = c + dc;
                if (nr >= 0 && nr < 5 && nc >= 0 && nc < 5 && zijnVerbonden(r, c, nr, nc)) {
                    buren.add(new int[]{nr, nc});
                }
            }
        }
        return buren;
    }
}