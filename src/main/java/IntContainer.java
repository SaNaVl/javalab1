/**
 * Контейнер для хранения целых чисел.
 * Поддерживает операции добавления, удаления и поиска элементов.
 */
public class IntContainer {
    private int[] array;
    private int size;
    private static final int DEFAULT_CAPACITY = 10; // начальная емкость

    /**
     * Конструктор по умолчанию.
     * Создает контейнер с начальной емкостью DEFAULT_CAPACITY (10).
     */
    public IntContainer() {
        this.array = new int[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Конструктор с указанием начальной емкости.
     *
     * @param initialCapacity начальная емкость контейнера
     */
    public IntContainer(int initialCapacity) {
        if (initialCapacity <= 0) {
            this.array = new int[DEFAULT_CAPACITY];
        } else {
            this.array = new int[initialCapacity];
        }
        this.size = 0;
    }

    /**
     * Добавляет элемент в конец контейнера.
     *
     * @param value добавляемое значение
     */
    public void add(int value) {
        ensureCapacity();
        array[size++] = value;
    }

    /**
     * Добавляет элемент по указанному индексу.
     * Все элементы справа от индекса сдвигаются вправо.
     *
     * @param index индекс, по которому нужно вставить элемент
     * @param value добавляемое значение
     * @throws IndexOutOfBoundsException если индекс меньше 0 или больше текущего размера
     */
    public void add(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        ensureCapacity();
        System.arraycopy(array, index, array, index + 1, size - index);
        array[index] = value;
        size++;
    }

    /**
     * Возвращает элемент по указанному индексу.
     *
     * @param index индекс элемента
     * @return значение элемента
     * @throws IndexOutOfBoundsException если индекс меньше 0 или больше/равен размеру
     */
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return array[index];
    }

    /**
     * Удаляет элемент по указанному индексу.
     * Все элементы справа сдвигаются влево.
     *
     * @param index индекс удаляемого элемента
     * @throws IndexOutOfBoundsException если индекс меньше 0 или больше/равен размеру
     */
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        size--;
    }

    /**
     * Удаляет все вхождения указанного значения.
     *
     * @param value значение, которое нужно удалить
     */
    public void removeAll(int value) {
        for (int i = size - 1; i >= 0; i--) {
            if (array[i] == value) {
                remove(i);
            }
        }
    }

    /**
     * Возвращает индекс первого вхождения указанного значения.
     *
     * @param value искомое значение
     * @return индекс элемента, или -1 если элемент не найден
     */
    public int indexOf(int value) {
        for (int i = 0; i < size; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Возвращает текущее количество элементов в контейнере.
     *
     * @return количество элементов
     */
    public int size() {
        return size;
    }

    /**
     * Проверяет, пуст ли контейнер.
     *
     * @return true если контейнер пуст, false в противном случае
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Очищает контейнер, удаляя все элементы.
     */
    public void clear() {
        size = 0;
    }

    /**
     * Увеличивает емкость массива, если места недостаточно.
     * Емкость удваивается, если массив пуст, устанавливается DEFAULT_CAPACITY.
     */
    private void ensureCapacity() {
        if (size == array.length) {
            int newCapacity = array.length == 0 ? DEFAULT_CAPACITY : array.length * 2;
            int[] newArray = new int[newCapacity];
            System.arraycopy(array, 0, newArray, 0, size);
            array = newArray;
        }
    }

    /**
     * Возвращает строковое представление контейнера.
     *
     * @return строковое представление контейнера
     */
    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}