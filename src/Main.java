//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
// Задача 1
    int firstFriday = 0;
    int startDayForWeek = 3;
    for (int date = 1; date <= 31; date++) {
        int currentDayOfWeek = (startDayForWeek + (date - 1) - 1) % 7 + 1;
        if (currentDayOfWeek == 5) {
            if (firstFriday == 0) {
                firstFriday = date;
            }
            System.out.println("Сегодня пятница, " + date + " число. Необходимо подготовить отчет");
        }
    }
// Задача 2, Подзадача 1
    int distance = 0;
    do {
        System.out.println("Держитесь осталось " + (42195 - distance) + " метров");
        distance = distance + 500;
    }
    while (distance <= 42195);
    //Подзадача 2

    for (int distance1 = 0; distance1 <= 42195; distance1 += 500) {
        System.out.println("Держитесь, осталось " + (42195 - distance1) + " метров");
    }
//Задача 3, подзадача 1
    int budget = 500;
    int dailyCost = 100;
    int days = 0;
    System.out.println("Начальный бюджет: " + budget + " руб.");
    while (budget >= 0) {
        days++;
        if (days % 5 == 0) {
            System.out.println("День " + days + " : Бесплатный день!");
            continue;
        }
        if (budget < dailyCost) {
            days--;
            break;
        }
        budget -= dailyCost;
        System.out.println("День " + days + " : Списано " +dailyCost + " руб.");
    }
    System.out.println("Можно оставить машину на " + days + " дней");
    //Подзадача 2
    int budget1 = 1000;
    int dailyCost1 = 100;
    int totalDays = 0;
    System.out.println("Начальный бюджет: " + budget1 + " руб.");
    for (int day = 1; day <=1000; day++) {
        if (day % 5== 0) {
            System.out.println("День " + day + " : Бесплатный день!");
            totalDays = day;
            continue;
        }
        if (budget1 < dailyCost1) {
            break;
        }
        budget1 -= dailyCost1;
        totalDays = day;
        System.out.println("День " + day + " : Списано " +dailyCost1 + " руб.");
    }
    System.out.println("Можно оставить машину на " + totalDays + " дней");
    //Задача 4
    int month = 0;
    double total = 0;
    double rate = 0.07;
    double deposit = 15000;
    double target = 12000000;
    while (true) {
        total += deposit;
        month++;
        if (month % 6 ==0) {
            total += total * rate;
        }
        System.out.printf("Месяц %d Сумма: %.0f%n", month, total);
        if (total >= target) {
            break;
        }

    }
    //Задача 5
    int charge = 20;
    int overHeats = 0;
    int minute = 0;
    while (true) {
        minute++;
        if ((minute - (overHeats * 2)) % 10 == 0) {
            overHeats++;
            System.out.println("Минута " + minute + " Перегрев");
            if (overHeats == 3) {
                System.out.println("Зарядка прекращена. текущий заряд: " +charge + "%" );
                break;
            }
            minute += 2;
            continue;
        }
        charge +=2;
        if (charge >= 100) {
            break;
        }
    }
    System.out.println();
    System.out.println("Итоговое время составило: " +minute + " мин.");
}
