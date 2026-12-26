package cf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cf.g[], still in use, count: 1, list:
  (r0v1 cf.g[]) from 0x0046: INVOKE (r0v1 cf.g[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m)] (LINE:71)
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
public final class g {
    LINUX_X86_64(0),
    LINUX_ARM64(1),
    LINUX_OTHER(2),
    WINDOWS_X86_64(3),
    WINDOWS_OTHER(4),
    UNKNOWN(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3736a;

    static {
        j3.h(gVarArr);
    }

    public g(int i4) {
        super(str, i4);
        this.f3736a = z;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) D.clone();
    }
}
