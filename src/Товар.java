import java.time.LocalDate;

public class Товар {
    // Поля класса
    private String название;
    private LocalDate датаПроизводства;
    private String производитель;
    private String странаПроисхождения;
    private double цена;
    private boolean состояниеБронирования;

    public Товар(String название, LocalDate датаПроизводства, String производитель,
                 String странаПроисхождения, double цена, boolean состояниеБронирования) {
        this.название = название;
        this.датаПроизводства = датаПроизводства;
        this.производитель = производитель;
        this.странаПроисхождения = странаПроисхождения;
        this.цена = цена;
        this.состояниеБронирования = состояниеБронирования;
    }

    public void вывестиИнформацию() {
        System.out.println("=== Информация о товаре ===");
        System.out.println("Название: " + название);
        System.out.println("Дата производства: " + датаПроизводства);
        System.out.println("Производитель: " + производитель);
        System.out.println("Страна происхождения: " + странаПроисхождения);
        System.out.println("Цена: " + цена + " руб.");
        System.out.println("Статус бронирования: " + (состояниеБронирования ? "Забронировано" : "Не забронировано"));
        System.out.println("==========================\n");
    }

    public static void main(String[] args) {
        // Создание объекта товара
        Товар товар = new Товар(
                "Ноутбук ProBook 15",
                LocalDate.of(2025, 11, 10),
                "HP Inc.",
                "США",
                125000.50,
                true
        );

        товар.вывестиИнформацию();
    }
}