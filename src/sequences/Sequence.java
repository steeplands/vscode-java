package sequences;

public abstract class Sequence {
    public Sequence() {

    }

    public abstract int getElement(int index);

    public final int getPartialSum(int index) {
        return 0;
    }
}
