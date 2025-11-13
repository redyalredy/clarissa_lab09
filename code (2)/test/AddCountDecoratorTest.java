import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import org.junit.Test;

public class AddCountDecoratorTest {

  @Test
  public void usage() {
    PillCounter counter = new LoggingPillCounter();
    AddCountDecorator monitoredCounter = new AddCountDecorator(counter);
    boolean result = conveyerBelt(monitoredCounter);
    assertTrue(result);

    List<Integer> addCounts = monitoredCounter.getAddCounts();
    System.out.println("Add counts recorded after each reset:");
    System.out.println(addCounts);
  }

  private boolean conveyerBelt(PillCounter counter) {
    for (int bottle = 0; bottle < 100; bottle++) {
      for (int pill = 0; pill < 100; pill++) {
        counter.addPill(1);
      }
      assertEquals(100, counter.getPillCount());
      counter.reset();
    }

    for (int bottle = 0; bottle < 1000; bottle++) {
      for (int pill = 0; pill < 20; pill += 4) {
        counter.addPill(4);
      }
      assertEquals(20, counter.getPillCount());
      counter.reset();
    }

    for (int bottle = 0; bottle < 500; bottle++) {
      for (int pill = 0; pill < 200; pill += 2) {
        counter.addPill(2);
      }
      assertEquals(200, counter.getPillCount());
      counter.reset();
    }
    return true;
  }
}
