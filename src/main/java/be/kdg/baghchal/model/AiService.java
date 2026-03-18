package be.kdg.baghchal.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AiService {
    private final MoveService moveService;
    private final Random random = new Random();

    public AiService(MoveService moveService) {
        this.moveService = moveService;
    }

    public void doeZet(GameState s) {
        Piece[][] b = s.getBord();
        List<int[]> normaleZetten = new ArrayList<>();
        List<int[]> eetZetten = new ArrayList<>();

        // Scan het hele bord naar tijgers
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (b[r][c] == Piece.TIGER) {

                    // 1. Zoek normale stappen naar buren
                    for (int[] nb : moveService.getMogelijkeBuren(r, c)) {
                        if (b[nb[0]][nb[1]] == Piece.EMPTY) {
                            normaleZetten.add(new int[]{r, c, nb[0], nb[1]});
                        }
                    }

                    // 2. Zoek mogelijke sprongen (om te eten)
                    // We checken alle 8 richtingen voor een sprong van afstand 2
                    int[][] richtingen = {{2,0}, {-2,0}, {0,2}, {0,-2}, {2,2}, {2,-2}, {-2,2}, {-2,-2}};
                    for (int[] d : richtingen) {
                        int nr = r + d[0];
                        int nc = c + d[1];

                        // Check of de sprong binnen het bord valt
                        if (nr >= 0 && nr < 5 && nc >= 0 && nc < 5) {
                            int mr = (r + nr) / 2;
                            int mc = (c + nc) / 2;

                            // Check diagonaal restrictie: mag alleen vanaf 'even' vakjes
                            boolean magDiagonaal = (Math.abs(d[0]) == 2 && Math.abs(d[1]) == 2) ? (r + c) % 2 == 0 : true;

                            if (magDiagonaal && b[mr][mc] == Piece.GOAT && b[nr][nc] == Piece.EMPTY) {
                                eetZetten.add(new int[]{r, c, nr, nc});
                            }
                        }
                    }
                }
            }
        }

        // Beslis welke zet te doen: eten heeft altijd voorrang!
        List<int[]> keuzeLijst = !eetZetten.isEmpty() ? eetZetten : normaleZetten;

        if (!keuzeLijst.isEmpty()) {
            int[] zet = keuzeLijst.get(random.nextInt(keuzeLijst.size()));
            moveService.verplaatsTijger(s, zet[0], zet[1], zet[2], zet[3]);
        }
    }
}