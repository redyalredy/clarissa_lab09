public class PillCounterDecorator implements PillCounter{
  protected PillCounter pillCounter;

  public PillCounterDecorator(PillCounter pillCounter) {
    this.pillCounter = pillCounter;
  }

  @Override
  public void addPill(int count) {
    pillCounter.addPill(count);
  }

  @Override
  public void removePill() {
    pillCounter.removePill();
  }

  @Override
  public void reset() {
    pillCounter.reset();
  }

  @Override
  public int getPillCount() {
    return pillCounter.getPillCount();
  }
}
