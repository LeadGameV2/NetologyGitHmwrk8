package ru.netology.stats;

public class StatsService {

    public long saleSumm(long[] sales) {
        long totalSales = 0;
        for (long sale : sales) {
            totalSales += sale;
        }
        return totalSales;
    }

    public long saleMean(long[] sales) {
        return saleSumm(sales) / sales.length;
    }

    public int saleMaxMonth(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    public int saleMinMonth(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    public int saleLow(long[] sales) {
        long mean = saleMean(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < mean) {
                count++;
            }
        }
        return count;
    }

    public int saleHigh(long[] sales) {
        long mean = saleMean(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > mean) {
                count++;
            }
        }
        return count;
    }
}
