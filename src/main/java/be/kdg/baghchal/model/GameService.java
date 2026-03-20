package be.kdg.baghchal.model;

import be.kdg.baghchal.database.LeaderboardRepository;


public class GameService {

    private final LeaderboardRepository repository;

    public GameService() {
        this.repository = new LeaderboardRepository();
    }

    public void slaSpelOp(GameModel model) throws Exception {
        repository.saveGame(model.getNaamGeit(), "goat", model.getWinnaarVoorDb(),
                model.getAantalZetten(), model.getSpeelduurSeconden());
        if (!model.isTegenAi()) {
            repository.saveGame(model.getNaamTijger(), "tiger", model.getWinnaarVoorDb(),
                    model.getAantalZetten(), model.getSpeelduurSeconden());
        }
    }
}