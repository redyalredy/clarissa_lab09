public class LazyAddDecorator extends PillCounterDecorator{
  private int pillsAdded;

  public LazyAddDecorator(PillCounter pillCounter) {
    super(pillCounter);
    this.pillsAdded = 0;
  }

  @Override
  public void addPill(int count) {
    pillsAdded += count;
  }

  @Override
  public int getPillCount() {
    super.addPill(pillsAdded);
    pillsAdded = 0;
    return super.getPillCount();
  }

  @Override
  public void reset() {
    super.addPill(pillsAdded);
    pillsAdded = 0;
    super.reset();
  }

}
