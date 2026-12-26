package p6;

import cf.j3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 p6.b[], still in use, count: 1, list:
  (r0v1 p6.b[]) from 0x002a: INVOKE (r0v1 p6.b[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m)] (LINE:43)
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
/* JADX INFO: loaded from: classes.dex */
public final class b {
    f29637c(true, true),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(true, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(false, true),
    f29638d(false, false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29641b;

    static {
        j3.h(bVarArr);
    }

    public b(boolean z2, boolean z8) {
        super(str, i);
        this.f29640a = z2;
        this.f29641b = z8;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f29639e.clone();
    }
}
