package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g5 f24159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g5 f24160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g5 f24161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g5[] f24162d;

    static {
        g5 g5Var = new g5("Hidden", 0);
        f24159a = g5Var;
        g5 g5Var2 = new g5("Expanded", 1);
        f24160b = g5Var2;
        g5 g5Var3 = new g5("PartiallyExpanded", 2);
        f24161c = g5Var3;
        f24162d = new g5[]{g5Var, g5Var2, g5Var3};
    }

    public static g5 valueOf(String str) {
        return (g5) Enum.valueOf(g5.class, str);
    }

    public static g5[] values() {
        return (g5[]) f24162d.clone();
    }
}
