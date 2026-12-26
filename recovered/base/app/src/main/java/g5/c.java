package g5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    default boolean C() {
        return getLong(0) != 0;
    }

    String S(int i4);

    void b(int i4, double d10);

    boolean c0();

    void e(int i4, long j);

    void f(int i4);

    int getColumnCount();

    String getColumnName(int i4);

    double getDouble(int i4);

    long getLong(int i4);

    void h();

    boolean isNull(int i4);

    void reset();

    void x(int i4, String str);
}
