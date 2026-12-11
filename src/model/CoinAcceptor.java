package model;

import java.util.Scanner;

public class CoinAcceptor implements MoneyReceiver {
    private int amount;

    public CoinAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public void acceptMoney() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите номинал или сумму монет для пополнения:");
        if (scanner.hasNextInt()) {
            int coin = scanner.nextInt();
            if (coin > 0) {
                amount += coin;
                System.out.println("Вы пополнили баланс монетами на " + coin);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } else {
            System.out.println("Ошибка ввода. Введите целое число.");
        }
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }
}