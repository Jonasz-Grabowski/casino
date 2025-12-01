package roulette;

import java.util.function.IntPredicate;

abstract class JonaszBotAbstract implements Player{
    private long money;
    private long bet;
    private IntPredicate betSucceeded;

    @Override
    public void setMoney(long money) {
        this.money = money;
    }


    @Override
    public void check(int thrownNumber) {
        if (betSucceeded.test(thrownNumber)){
            money += 3*bet;
            won();
        }

    }


    protected void setBetSucceeded(IntPredicate betSucceeded){ this.betSucceeded = betSucceeded;}
    protected void setBet(long bet){this.bet = bet;}
    protected void betMoney(long moneyBet){money -= moneyBet;}

    abstract void won();
    public long getMoney(){return money;}
}
