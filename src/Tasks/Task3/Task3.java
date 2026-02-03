package Tasks.Task3;

import java.util.Arrays;
import java.util.List;

public class Task3
{
    public static void main(String[] args)
    {
        List<Car> cars = Arrays.asList(
            new Car("BMW", 2018, 25000, "Black", 2.0, "Иван Иванов", "Киев", "AB1789"),
            new Car("Audi", 2020, 30000, "Красный", 3.0, "Пётр Петренко", "Одесса", "CD1234"),
            new Car("Toyota", 2015, 15000, "Чёрный", 1.8, "Ольга Сидоренко", "Киев", "EF7890")
        );

        System.out.println("Все машины: ");
        cars.forEach(System.out::println);

        System.out.println("Все машины чёрного цвета: ");
        cars.stream().filter(c -> c.color.equals("Чёрный")).forEach(System.out::println);

        System.out.println("Машины по обьёму двигателя: ");
        cars.stream().filter(c -> c.engineVolume == 2).forEach(System.out::println);

        System.out.println("Машины по цене: ");
        cars.stream().filter(c -> c.price > 20000).forEach(System.out::println);

        System.out.println("Год выпуска в диапазоне: ");
        cars.stream().filter(c -> c.year >= 2015 && c.year <= 2016).forEach(System.out::println);

        System.out.println("Номера что имеют: ");
        cars.stream().filter(c -> c.number.matches(".*[178].*")).forEach(System.out::println);

        System.out.println("Машины по адресу владельца: ");
        cars.stream().filter(c -> c.ownerAddress.equals("Киев")).forEach(System.out::println);
    }
}
