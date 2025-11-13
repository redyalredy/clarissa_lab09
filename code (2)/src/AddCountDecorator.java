import java.util.ArrayList;
import java.util.List;

public class AddCountDecorator extends PillCounterDecorator{

  private int currentAddCount;
  private List<Integer> addCountsHistory;

  public AddCountDecorator (PillCounter pillCounter) {
    super(pillCounter);
    this.currentAddCount = 0;
    this.addCountsHistory = new ArrayList<>();
  }

  @Override
  public void addPill(int count) {
    super.addPill(count);
    currentAddCount++;
  }

  @Override
  public void reset() {
    addCountsHistory.add(currentAddCount);
    currentAddCount = 0;
    super.reset();
  }

  /**
   * Returns a list of all add counts recorded after each reset.
   * Each element represents how many pills were added before that reset.
   */
  public List<Integer> getAddCounts() {
    return new ArrayList<>(addCountsHistory);
  }
}
