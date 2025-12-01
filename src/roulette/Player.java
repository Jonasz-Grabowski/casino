package roulette;

interface Player {
    void setMoney(long money);

    void bet();

    void check(int thrownNumber);

    default boolean isBankruptcy(){
        return getMoney() <= 0;
    }

    String getName();

    long getMoney();
}
