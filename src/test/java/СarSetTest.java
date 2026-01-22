import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class СarSetTest {
    private CarSet carSet;
 @BeforeEach
 void setUp(){
     carSet = new CarHashSet();
     for (int i = 0; i < 100; i++) {
         carSet.add(new Car("Brand" + i, i));
     }
 }

    @Test
    void whenAdded100ElementsThenSizeMustBe100() {
        assertEquals(100, carSet.size());
    }
    @Test
    public void whenAdd3SimilarObjectsThenSizeIncreaseBy1() {
        assertEquals(100, carSet.size());
        assertTrue(carSet.add(new Car("BMW", 10)));
        assertFalse(carSet.add(new Car("BMW", 10)));
        assertFalse(carSet.add(new Car("BMW", 10)));
        assertEquals(101, carSet.size());
    }
@Test
void whenElementRemovedThenSizeDecreased(){
     assertTrue(carSet.remove(new Car("Brand10",10)));
     assertEquals(99,carSet.size());
    assertFalse(carSet.remove(new Car("Brand10", 10)));
    assertEquals(99, carSet.size());

}
    @Test
    void whenListClearedThenSizeMustBe0() {
        carSet.clear();
        assertEquals(0, carSet.size());
    }
}