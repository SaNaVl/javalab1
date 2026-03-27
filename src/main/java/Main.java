
public class Main {
    public static void main(String[] args) {
        System.out.println("Создание контейнера с начальной емкостью 5:");
        IntContainer container = new IntContainer(5);

        System.out.println("Добавление элементов:");
        container.add(10);
        container.add(20);
        container.add(30);
        container.add(1, 15);
        System.out.println(container);

        System.out.println("Получение элементов:");
        System.out.println("По индексу 0: " + container.get(0));
        System.out.println("По индексу 2: " + container.get(2));

        System.out.println("Удаление по индексу 1:");
        container.remove(1);
        System.out.println(container);

        System.out.println("Удаление всех вхождений:");
        container.add(30);
        container.add(30);
        System.out.println("До удаления: " + container);
        container.removeAll(30);
        System.out.println("После удаления 30: " + container);

        System.out.println("\nПоиск индекса:");
        System.out.println("Индекс элемента 10: " + container.indexOf(10));

    }
}