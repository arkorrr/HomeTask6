package Tasks.Task4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task4
{
    public static void main(String[] args)
    {
        List<TV> tvs = Arrays.asList(
            new TV("Samsung QLED", 2024, 1200, 55, "Samsung"),
            new TV("LG OLED", 2024, 1500, 65, "LG"),
            new TV("Sony Bravia", 2024, 1800, 65, "Sony"),
            new TV("Philips Smart", 2023, 800, 50, "Philips"),
            new TV("Samsung Neo", 2024, 2000, 75, "Samsung")
        );

        System.out.println("Первый по цене: ");
        tvs.stream().filter(tv -> tv.price <= 1300).findFirst().ifPresent(System.out::println);

        System.out.println("По диагонале: ");
        tvs.stream().filter(tv -> tv.diagonal == 50).forEach(System.out::println);

        System.out.println("Телевизор компании: ");
        tvs.stream().filter(tv -> tv.producer.equals("Samsung")).forEach(System.out::println);

        System.out.println("5 самых дорогих телевизоров: ");
        tvs.stream().filter(tv -> tv.year == 2023).sorted((a,b) -> Double.compare(b.price, a.price))
                    .limit(5).forEach(System.out::println);

        System.out.println("Телевизоры выше указанной цены: ");
        tvs.stream().filter(tv -> tv.price > 1500).forEach(System.out::println);

        System.out.println("Телевизоры сортировки по возрастанию: ");
        tvs.stream().sorted(Comparator.comparingDouble(tv -> tv.price)).forEach(System.out::println);

        System.out.println("Первые 2 самых дешевых телевизора указанной диагонали известной модели и производителя");
        tvs.stream().filter(tv -> tv.diagonal == 65 && tv.producer.equals("LG") && tv.model.contains("OLED"))
                    .sorted(Comparator.comparingDouble(tv -> tv.price)).limit(2).forEach(System.out::println);

        System.out.println("3 лучших телевизора, имеющие наибольшую диагональ и приблизительно среднюю стоимость среди телевизоров соответствующей диагонали");
        double maxDiagonal = tvs.stream().mapToDouble(tv -> tv.diagonal).max().orElse(0);
        double avgPrice = tvs.stream().filter(tv -> tv.diagonal == maxDiagonal)
                             .mapToDouble(tv -> tv.price).average().orElse(0);

        tvs.stream().filter(tv -> tv.diagonal == maxDiagonal)
                    .sorted(Comparator.comparingDouble(tv -> Math.abs(tv.price - avgPrice)))
                    .limit(3).forEach(System.out::println);
    }
}

