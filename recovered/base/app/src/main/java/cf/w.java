package cf;

/*
 * Recovered as a plain class by JADX, but the constants and constructor are
 * an enum. Restoring the enum declaration lets javac generate the standard
 * values()/valueOf() methods and removes invalid decompiler artifacts.
 */
public enum w {
    JRE8(8),
    JRE17(17),
    JRE21(21),
    JRE25(25);

    public static final dg.b D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f5128b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5133a;

    static {
        D = j3.h(values());
    }

    private w(int version) {
        this.f5133a = version;
    }

    public static dg.b a() {
        return D;
    }

    public final String b() {
        if (this == JRE25) {
            return "libjre_java.so";
        }
        return l.c.f(this.f5133a, "_java.so", new StringBuilder("libjre"));
    }
}
