package dd;

import cf.j3;

/** Recovered collection-consent values. */
public enum j implements wb.f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);

    /** Numeric value used by the recovered protocol. */
    public final int f19635a;

    j(int number) {
        this.f19635a = number;
    }

    static {
        j3.h(values());
    }

    @Override
    public final int getNumber() {
        return this.f19635a;
    }
}
