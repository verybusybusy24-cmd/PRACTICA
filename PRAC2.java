import java.time.Year;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Решение практического задания №2.
 * Все пункты (1–4) реализованы в одном классе с методом main.
 */
public class CarWorkshop {

    public static void main(String[] args) {
        // ========== ЗАДАНИЕ 1: Массивы (годы выпуска) ==========
        System.out.println("=== ЗАДАНИЕ 1 ===");
        int[] years = new int[50];
        Random random = new Random();
        // Заполняем массив случайными годами от 2000 до 2025 включительно
        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26); // 26 чисел: 2000..2025
        }

        // Выводим машины, выпущенные после 2015 года
        System.out.println("Машины, выпущенные после 2015 года:");
        Arrays.stream(years)
                .filter(year -> year > 2015)
                .forEach(year -> System.out.print(year + " "));
        System.out.println();

        // Считаем средний возраст авто (текущий год примем 2025)
        int currentYear = 2025;
        double averageAge = Arrays.stream(years)
                .mapToInt(year -> currentYear - year)
                .average()
                .orElse(0);
        System.out.printf("Средний возраст автомобилей: %.2f лет%n%n", averageAge);

        // ========== ЗАДАНИЕ 2: Коллекции (модели) ==========
        System.out.println("=== ЗАДАНИЕ 2 ===");
        // Создаём список с дубликатами
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Audi A4",
                "Toyota Camry", "BMW X5", "Tesla Model 3", "Mercedes C-Class",
                "Tesla Model S", "Audi A4", "Lada Vesta"
        ));
        System.out.println("Исходный список (с дубликатами): " + models);

        // Замена моделей, содержащих "Tesla", на "ELECTRO_CAR"
        models.replaceAll(model -> model.contains("Tesla") ? "ELECTRO_CAR" : model);
        System.out.println("После замены Tesla: " + models);

        // Удаляем дубликаты (сохраняя порядок появления) через LinkedHashSet
        Set<String> uniqueModels = new LinkedHashSet<>(models);
        List<String> uniqueList = new ArrayList<>(uniqueModels);
        System.out.println("После удаления дубликатов: " + uniqueList);

        // Сортируем в обратном алфавитном порядке
        uniqueList.sort(Collections.reverseOrder());
        System.out.println("Отсортировано по убыванию: " + uniqueList);

        // Сохраняем результат в Set (можно просто присвоить, но для наглядности создадим новый Set)
        Set<String> finalSet = new HashSet<>(uniqueList);
        System.out.println("Финальный Set: " + finalSet);
        System.out.println();

        // ========== ЗАДАНИЕ 3: equals/hashCode и Comparable ==========
        System.out.println("=== ЗАДАНИЕ 3 ===");
        // Создаём несколько машин, в том числе с одинаковыми VIN
        Car car1 = new Car("VIN123", "Model S", "Tesla", 2022, 15000, 80000);
        Car car2 = new Car("VIN456", "X5", "BMW", 2023, 5000, 75000);
        Car car3 = new Car("VIN123", "Model 3", "Tesla", 2021, 30000, 50000); // тот же VIN, что у car1
        Car car4 = new Car("VIN789", "C-Class", "Mercedes", 2020, 45000, 40000);
        Car car5 = new Car("VIN456", "X3", "BMW", 2024, 1000, 60000); // тот же VIN, что у car2

        // Помещаем в HashSet
        Set<Car> carSet = new HashSet<>();
        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4);
        carSet.add(car5);

        System.out.println("Размер HashSet (должен быть 3, т.к. VIN123 и VIN456 дублируются): " + carSet.size());
        // Выводим содержимое (порядок не гарантирован)
        carSet.forEach(System.out::println);

        // Демонстрация сортировки по году (от новых к старым)
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList); // используем Comparable
        System.out.println("\nСортировка по году выпуска (новые → старые):");
        carList.forEach(car -> System.out.println(car.getYear() + " " + car));

        // ========== ЗАДАНИЕ 4: Stream API ==========
        System.out.println("\n=== ЗАДАНИЕ 4 ===");
        // Создаём список машин для демонстрации
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Camry", "Toyota", 2021, 20000, 25000),
                new Car("VIN002", "X5", "BMW", 2023, 10000, 70000),
                new Car("VIN003", "Model 3", "Tesla", 2022, 45000, 55000),
                new Car("VIN004", "A4", "Audi", 2020, 60000, 30000),
                new Car("VIN005", "C-Class", "Mercedes", 2022, 30000, 48000),
                new Car("VIN006", "Vesta", "Lada", 2021, 40000, 15000),
                new Car("VIN007", "Model S", "Tesla", 2023, 5000, 90000),
                new Car("VIN008", "X3", "BMW", 2020, 55000, 35000),
                new Car("VIN009", "Camry", "Toyota", 2022, 25000, 28000)
        );

        // 1. Фильтр: пробег < 50 000 км
        System.out.println("Машины с пробегом менее 50 000 км:");
        cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .forEach(System.out::println);

        // 2. Топ-3 самых дорогих (сортировка по цене убывание, limit(3))
        System.out.println("\nТоп-3 самых дорогих машин:");
        cars.stream()
                .sorted(Comparator.comparingInt(Car::getPrice).reversed())
                .limit(3)
                .forEach(System.out::println);

        // 3. Средний пробег всех машин
        double avgMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.printf("\nСредний пробег всех машин: %.2f км%n", avgMileage);

        // 4. Группировка по производителю
        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nГруппировка по производителю:");
        carsByManufacturer.forEach((manufacturer, carGroup) -> {
            System.out.println(manufacturer + ": " + carGroup.size() + " машин(ы)");
        });
    }
}

/**
 * Класс Car для заданий 3 и 4.
 * Содержит поля VIN, модель, производитель, год выпуска, пробег, цена.
 */
class Car implements Comparable<Car> {
    private final String vin;
    private final String model;
    private final String manufacturer;
    private final int year;
    private int mileage;
    private int price;

    public Car(String vin, String model, String manufacturer, int year, int mileage, int price) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }

    // Геттеры (сеттеры не обязательны, но могут пригодиться)
    public String getVin() { return vin; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public int getMileage() { return mileage; }
    public int getPrice() { return price; }

    // equals и hashCode только по VIN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(vin, car.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    // Сортировка по году выпуска (от новых к старым)
    @Override
    public int compareTo(Car other) {
        // Чем больше год, тем "меньше" объект для порядка возрастания (новые первыми)
        // Поэтому возвращаем other.year - this.year
        return Integer.compare(other.year, this.year);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d) VIN=%s пробег=%d цена=%d",
                manufacturer, model, year, vin, mileage, price);
    }
}