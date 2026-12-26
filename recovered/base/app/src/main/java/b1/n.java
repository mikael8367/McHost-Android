package b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f1843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f1844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f1845d;

    static {
        n nVar = new n("Active", 0);
        f1842a = nVar;
        n nVar2 = new n("ActiveParent", 1);
        f1843b = nVar2;
        n nVar3 = new n("Captured", 2);
        n nVar4 = new n("Inactive", 3);
        f1844c = nVar4;
        f1845d = new n[]{nVar, nVar2, nVar3, nVar4};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f1845d.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                throw new bb.m(false);
            }
        }
        return true;
    }
}
