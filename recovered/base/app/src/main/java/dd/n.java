package dd;

import cf.j3;

/** Recovered session event values. */
public enum n implements wb.f {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    /** Numeric value used by the recovered protocol. */
    public final int f19653a;

    n(int number) {
        this.f19653a = number;
    }

    static {
        j3.h(values());
    }

    @Override
    public final int getNumber() {
        return this.f19653a;
    }
}
