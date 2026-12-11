package model;

import java.util.Scanner;

public class CardAcceptor implements MoneyReceiver {
    private int amount;

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public void acceptMoney() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите номер банковской карты:");
        String cardNumber = scanner.nextLine().trim();

        System.out.println("Введите одноразовый пароль (OTP):");
        String oneTimePassword = scanner.nextLine().trim();

        if (cardNumber.isEmpty() || oneTimePassword.isEmpty()) {
            System.out.println("Номер карты и одноразовый пароль не могут быть пустыми.");
            return;
        }

        System.out.println("Введите сумму для пополнения с карты:");
        if (scanner.hasNextInt()) {
            int sum = scanner.nextInt();
            if (sum > 0) {
                amount += sum;
                System.out.println("Оплата картой прошла успешно. Баланс пополнен на " + sum);
            } else {
                System.out.println("Сумма должна быть больше нуля.");
            }
        } else {
            System.out.println("Ошибка ввода суммы.");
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