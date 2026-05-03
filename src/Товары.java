import java.time.LocalDate;

public class Товары {
    public static void main(String[] args) {

        Товар[] товары = new Товар[5];

        товары[0] = new Товар(
                "Ноутбук ProBook 15",
                LocalDate.of(2025, 11, 10),
                "HP Inc.",
                "США",
                125000.50,
                true
        );

        товары[1] = new Товар(
                "Смартфон Galaxy S25",
                LocalDate.of(2025, 2, 1),
                "Samsung Electronics",
                "Южная Корея",
                89990.00,
                false
        );

        товары[2] = new Товар(
                "Беспроводные наушники AirBuds",
                LocalDate.of(2024, 12, 15),
                "Apple Inc.",
                "Китай",
                15490.00,
                true
        );

        товары[3] = new Товар(
                "Умные часы Watch Pro",
                LocalDate.of(2025, 1, 20),
                "Xiaomi Corporation",
                "Китай",
                24999.99,
                false
        );

        товары[4] = new Товар(
                "Планшет Tab S10",
                LocalDate.of(2025, 3, 5),
                "Lenovo Group",
                "Тайвань",
                45000.00,
                true
        );

        System.out.println("Каталог товаров:\n");
        for (int i = 0; i < товары.length; i++) {
            System.out.println("Товар #" + (i + 1));
            товары[i].вывестиИнформацию();
        }
    }
}