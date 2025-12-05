//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int moneyInAccount = 100; // Количество денег на счете
        int depositAmount = 1_100; // Сумма пополения
        int priceBonus = 11; // Стоимость бонуса

        int bonus;
        if (depositAmount > 1_000) {
            bonus = depositAmount / priceBonus;
        } else {
            bonus = 0 ;
        }

        System.out.println("Количество зачисленных бонусов = " + priceBonus + " руб. ");
        System.out.println("Итоговая сумма на счете сче: " + (moneyInAccount + depositAmount + priceBonus) + " руб.");


    }
}