//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int firstFriday = 3;
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница " + i + " число.Необходимо сдать отчёт.");
            }
        }

        int unchangebleDistance = 42195;
        int changebleDistance = 0;
        do {
            int distanceLeft = unchangebleDistance - changebleDistance;
            System.out.println("Держитесь! До финиша осталось : " + distanceLeft + "метров.");

            changebleDistance += 500;
        } while (changebleDistance <= 42195);


        int totaDistance = 42195;


        for (int currentDistance = 0; currentDistance <= 42195; currentDistance += 500) {

            int remainingDistance = totaDistance - currentDistance;


            System.out.println("Держитесь! До финиша осталось : " + remainingDistance + " метров. ");
        }


        int budget = 2000;
        int currentDay = 0;
        while (budget > 0) {
            currentDay++;
            if (currentDay % 5 == 0) {
                System.out.println("День " + currentDay + " : Бесплатный день.остаток - " + budget + "р");
                continue;
            }
            budget -= 100;
            System.out.println("День " + currentDay + " : Списано 100 рублей.Остаток - " + budget + "р");
        }


        System.out.println("При оплате на 2000 рублей машину можно оставить на" + currentDay + " дня");


        int budgetOne = 2000;
        int totalDays = 0;


        for (int currentDayOne = 1; budgetOne > 0; currentDayOne++) {


            if (currentDayOne % 5 == 0) {
                System.out.println("День " + currentDayOne + ": Бесплатный день! Остаток: " + budgetOne + " ₽");
                totalDays = currentDayOne;
                continue;
            }


            budgetOne -= 100;
            System.out.println("День " + currentDayOne + ": Списано 100 ₽. Остаток: " + budgetOne + " ₽");
            totalDays = currentDayOne;
        }

        System.out.println("При оплате на 2000 ₽ машину можно оставить на " + totalDays + " дня.");


        int month = 0;
        double total = 0;


        while (true) {
            month++;


            total += 15000;


            if (month % 6 == 0) {
                total = total + (total * 7 / 100);
            }


            System.out.printf("Месяц %d: текущая сумма накоплений %.2f ₽%n", month, total);


            if (total >= 12000000) {
                break;
            }
        }

        System.out.println(" Цель достигнута! Итоговый месяц " + month);


        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Зарядка прекращена!Устройство заряжено на " + charge + "%");

                if (overheats > 3) {
                    System.out.println("Зарядка прекращена! Текущий заряд " + charge + "%");
                    break;
                }

                minute += 2;
                continue;
            }

            charge += 2;

            if (charge > 100) {
                charge = 100;
            }
        }
    }
}








































































































































































