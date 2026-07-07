package ru.netology.stats;

public class StatsService {

    // 1. Сумма всех продаж

    public int sum(int[] sales) {
        int total = 0;
        for (int i = 0; i < sales.length; i++) {
            total = total + sales[i];

        }
        return total;

    }

    // 2. Средняя сумма продаж в месяц

    public double average(int[] sales) {
        return (double) sum(sales) / sales.length;

    }

    // 3. Номер месяца с пиком продаж

    public int maxSalesMonth(int[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    // 4. Номер месяца с минимумом продаж

    public int minSalesMonth(int[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    // 5. Количество месяцев с продажами ниже среднего

    public int countBelowAverage(int[] sales) {
        double avg = average(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < avg) {
                count++;
            }
        }
        return count;
    }

    // 6. Количество месяцев с продажами выше среднего

    public int countAboveAverage(int[] sales) {
        double avg = average(sales);
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > avg) {
                count++;
            }
        }
        return count;
    }

}





