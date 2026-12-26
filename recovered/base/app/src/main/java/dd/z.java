package dd;

import cf.j3;

/** Recovered logging environment values. */
public enum z implements wb.f {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    /** Numeric value used by the recovered protocol. */
    public final int f19722a;

    z(int number) {
        this.f19722a = number;
    }

    static {
        j3.h(values());
    }

    @Override
    public final int getNumber() {
        return this.f19722a;
    }
}
