package roulette;


import java.util.Random;

class JonaszBotStill extends JonaszBotAbstract {
    private int i = 0;

    @Override
    public void bet() {
        long moneyNeeded = Math.round(Math.pow(2, i) * 5);

        if (getMoney() >= moneyNeeded) {
            Random random = new Random();
            betMoney(moneyNeeded);
            setBet(moneyNeeded);
            int option = random.nextInt(0, 3);
            setBetSucceeded(thrownValue -> thrownValue > option * 12 && thrownValue <= (option + 1) * 12);
            i++;
        } else {
            i = 0;
        }

    }

    @Override
    public String getName() {
        return "JonaszBotStill";
    }

    @Override
    void won() {
        i = 0;
    }
}
