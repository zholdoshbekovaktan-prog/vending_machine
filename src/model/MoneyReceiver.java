package model;

public interface MoneyReceiver {
    void acceptMoney();
    int getAmount();
    void setAmount(int amount);
}