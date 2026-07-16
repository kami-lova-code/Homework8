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

        final int TOTAL_DISTANCE = 42195;
        int currentDistance = 0;

        do {

            int remainingDistance = TOTAL_DISTANCE - currentDistance;


            System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");


            currentDistance += 500;

        } while (currentDistance <= TOTAL_DISTANCE);

        final int TOTAL_DISTANCE1 = 42195;


        for (int currentDistance1 = 0; currentDistance1 <= TOTAL_DISTANCE1; currentDistance1 += 500) {

            int remainingDistance = TOTAL_DISTANCE1 - currentDistance1;


            System.out.println("Держитесь! Осталось " + remainingDistance + " метров.");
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


        System.out.println("При оплате 2000 рублей машину можно оставить на" + currentDay + " дня");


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

        System.out.println("При оплате 2000 ₽ машину можно оставить на " + totalDays + " дня.");


        int month = 0;
        double total = 0;

        final double monthPayment = 15000;
        final double targetSum = 12000000;
        final double interestRate = 0.07;


        while (true) {
            month++;


            total += monthPayment;


            if (month % 6 == 0) {
                total += total * interestRate;
            }


            System.out.printf("Месяц %d: сумма накоплений %.2f ₽%n", month, total);


            if (total >= targetSum) {
                break;
            }
        }

        System.out.println("Итого: цель достигнута! Понадобилось месяцев: " + month);
        System.out.printf("Лет и месяцев: %d лет и %d мес.%n", (month / 12), (month % 12));


        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                if (overheats > 3) {
                    break;
                }
                System.out.println("Минута" + minute + ": перегрев № " + overheats + " Зарядка приостановлена на две минуты.");
                minute += 2;
                continue;
            }
            charge += 2;
            if (charge >= 100)
                charge = 100;
            break;
        }
        if (overheats > 3) {
            System.out.println("Зарядка прекращена.Текущий заряд " + charge + "%");
        } else {
            System.out.println("Устройство полностью заряжено.Текущий заряд : " + charge + "%");
        }
        System.out.println("Время зарядки составило " + minute + " минуту.");
    }




    }




















































































































































