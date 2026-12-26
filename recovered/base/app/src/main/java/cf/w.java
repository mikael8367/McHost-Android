package cf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cf.w[], still in use, count: 1, list:
  (r0v1 cf.w[]) from 0x0036: INVOKE (r0v1 cf.w[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m), WRAPPED] (LINE:55)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w {
    JRE8(8),
    JRE17(17),
    JRE21(21),
    JRE25(25);

    public static final /* synthetic */ dg.b D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f5128b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5133a;

    static {
        D = j3.h(new w[]{r0, r1, r2, r3});
    }

    public w(int i4) {
        super(str, i);
        this.f5133a = i4;
    }

    public static dg.b a() {
        return D;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) C.clone();
    }

    public final String b() {
        if (this == JRE25) {
            return "libjre_java.so";
        }
        return l.c.f(this.f5133a, "_java.so", new StringBuilder("libjre"));
    }
}
