package of;

import cf.j3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 of.a[], still in use, count: 1, list:
  (r0v1 of.a[]) from 0x005b: INVOKE (r0v1 of.a[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m)] (LINE:92)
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
public final class a {
    Grass(k.f28729f, k.f28730g, k.f28731h),
    Redstone(k.f28739q, k.f28740r, d1.h0.d(4280945160L)),
    Gold(k.A, k.C, d1.h0.d(4281016837L)),
    Stone(k.f28726c, d1.h0.d(4279901215L), k.f28742t);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28643c;

    static {
        j3.h(aVarArr);
    }

    public a(long j, long j10, long j11) {
        super(str, i);
        this.f28641a = j;
        this.f28642b = j10;
        this.f28643c = j11;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) D.clone();
    }
}
