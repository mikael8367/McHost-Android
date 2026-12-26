package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g6 f24163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g6[] f24164b;

    static {
        g6 g6Var = new g6("Dismissed", 0);
        f24163a = g6Var;
        f24164b = new g6[]{g6Var, new g6("ActionPerformed", 1)};
    }

    public static g6 valueOf(String str) {
        return (g6) Enum.valueOf(g6.class, str);
    }

    public static g6[] values() {
        return (g6[]) f24164b.clone();
    }
}
