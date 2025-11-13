import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class LazyAddDecoratorTest {

  @Test
  public void usage() {
    PillCounter baseCounter = new LoggingPillCounter();
    PillCounter decoratedCounter = new LazyAddDecorator(baseCounter);
    AddCountDecorator monitoredCounter = new AddCountDecorator(decoratedCounter);
    boolean result = conveyerBelt(monitoredCounter);
    assertTrue(result);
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
