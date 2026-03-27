import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class IntContainerTest {

    private IntContainer container;

    @BeforeEach
    void setUp() {
        container = new IntContainer(5);
    }

    @Test
    void testAddAndGet() {
        container.add(10);
        container.add(20);
        assertEquals(10, container.get(0));
        assertEquals(20, container.get(1));
        assertEquals(2, container.size());
    }

    @Test
    void testAddAtIndex() {
        container.add(10);
        container.add(20);
        container.add(1, 15);

        assertEquals(10, container.get(0));
        assertEquals(15, container.get(1));
        assertEquals(20, container.get(2));
        assertEquals(3, container.size());
    }

    @Test
    void testRemove() {
        container.add(10);
        container.add(20);
        container.add(30);
        container.remove(1);

        assertEquals(10, container.get(0));
        assertEquals(30, container.get(1));
        assertEquals(2, container.size());
    }

    @Test
    void testRemoveAll() {
        container.add(30);
        container.add(10);
        container.add(30);
        container.add(20);
        container.removeAll(30);

        assertEquals(10, container.get(0));
        assertEquals(20, container.get(1));
        assertEquals(2, container.size());
    }

    @Test
    void testIndexOf() {
        container.add(10);
        container.add(20);
        container.add(30);

        assertEquals(0, container.indexOf(10));
        assertEquals(1, container.indexOf(20));
        assertEquals(-1, container.indexOf(999));
    }

    @Test
    void testOutOfBounds() {
        container.add(10);
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(5));
        assertThrows(IndexOutOfBoundsException.class, () -> container.remove(5));
    }
}