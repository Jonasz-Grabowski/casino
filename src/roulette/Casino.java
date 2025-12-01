package roulette;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Casino {
    private final List<Player> players = new ArrayList<>();
    private static final Random random = new Random();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void startGame(long startedMoney) throws IOException {
        players.forEach(player -> player.setMoney(startedMoney));
        List<List<Long>> playersMoney = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            var list = new ArrayList<Long>();
            list.add(startedMoney);
            playersMoney.add(list);
        }

        for (int i = 0; i < 600; i++) {
            players.forEach(Player::bet);

            int randomNumber = random.nextInt(0, 37);

            players.forEach(player -> player.check(randomNumber));

            List<Player> bankrupted = players.stream().filter(Player::isBankruptcy).toList();
            if(!bankrupted.isEmpty()){
                if (players.isEmpty()) return;
            }


            for (int j = 0; j < players.size(); j++) {
                playersMoney.get(j).add(players.get(j).getMoney());
            }

        }
            players.forEach(player -> System.out.println("Gracz przeżył a jego saldo wynosi " + player.getMoney()));
        new ChartsView(playersMoney);
        new ListSaver(playersMoney);
    }

    public static void main() throws IOException {
        Casino casino = new Casino();
        for (int i = 0; i < 10; i++) {
            casino.addPlayer(new JonaszBotStill());
        }
        casino.startGame(1000);
    }
}
