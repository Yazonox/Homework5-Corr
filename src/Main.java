//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Работа над ошибками 5");

        System.out.println("Домашняя работа 5");

        System.out.println("Задача 1");

        byte clientOS = 1;

        if (clientOS == 0) {
            System.out.println("Установите версию приложения для  iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Андроид по ссылке");
        }


        System.out.println("Задача 2");

        short clientDeviceYear = 2015;

        byte clientOSsec = 0;

        if (clientDeviceYear < 2015 && clientOSsec == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < 2015 && clientOSsec == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOSsec == 0) {
            System.out.println("Установите версию приложения для  iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        System.out.println("Задача 3");

        short year = 2025;
        short initialYear = 1584;
        byte fourthKoeff = 4;
        byte hundredthKoeff = 100;
        short fourHundredthKoeff = 400;

        double forthYear = year % fourthKoeff;
        double hundredthYear = year % hundredthKoeff;
        double fourHandredthYear = year % fourHundredthKoeff;


        if (fourHandredthYear == 0.0 && year >= initialYear) {
            System.out.println(year + " год является високосным");
        } else if (forthYear == 0.0 && hundredthYear != 0.0 && year >= initialYear) {
            System.out.println(year + " год является високосным");
        } else if (forthYear != 0.0 && year >= initialYear) {
            System.out.println(year + " год не является високосным");
        } else if (forthYear == 0.0 && hundredthYear == 0.0 && fourHandredthYear != 0 && year >= initialYear) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println("Выберите год после 1584");
        }


        System.out.println("Задача 4");

        byte deliveryDistance = 95;
        byte minDistance = 20;
        byte middleDistance = 60;
        byte maxDistance = 100;
        byte daysForDelivery = 1;

        if (deliveryDistance <= minDistance) {
            System.out.println("Потребуется дней: " + daysForDelivery);
        } else if (deliveryDistance > minDistance && deliveryDistance < middleDistance) {
            System.out.println("Потребуется дней: " + (daysForDelivery + 1));
        } else if (deliveryDistance >= middleDistance && deliveryDistance <= maxDistance) {
            System.out.println("Потребуется дней: " + (daysForDelivery + 2));
        } else {
            System.out.println("Доставки нет.");
        }

        System.out.println("Задача 5");

        byte monthNumber = 12;
        switch (monthNumber) {
            case 12:
                System.out.println("12-й месяц (он же декабрь) принадлежит к сезону зима");
                break;
            case 1:
                System.out.println("1-й месяц (он же январь) принадлежит к сезону зима");
                break;
            case 2:
                System.out.println("2-й месяц (он же февраль) принадлежит к сезону зима");
                break;
            case 3:
                System.out.println("3-й месяц (он же март) принадлежит к сезону весна");
                break;
            case 4:
                System.out.println("4-й месяц (он же апрель) принадлежит к сезону весна");
                break;
            case 5:
                System.out.println("5-й месяц (он же май) принадлежит к сезону весна");
                break;
            case 6:
                System.out.println("6-й месяц (он же июнь) принадлежит к сезону лето");
                break;
            case 7:
                System.out.println("7-й месяц (он же июль) принадлежит к сезону лето");
                break;
            case 8:
                System.out.println("8-й месяц (он же август) принадлежит к сезону лето");
                break;
            case 9:
                System.out.println("9-й месяц (он же сентябрь) принадлежит к сезону осень");
                break;
            case 10:
                System.out.println("10-й месяц (он же октябрь) принадлежит к сезону осень");
                break;
            case 11:
                System.out.println("11-й месяц (он же ноябрь) принадлежит к сезону осень");
                break;
            default:
                System.out.println("Введите правильно номер месяца (1-12)");
        }


    }
}



