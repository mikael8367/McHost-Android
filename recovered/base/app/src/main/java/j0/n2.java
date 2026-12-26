package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n2 f24403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n2 f24404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n2 f24405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n2[] f24406d;

    static {
        n2 n2Var = new n2("Focused", 0);
        f24403a = n2Var;
        n2 n2Var2 = new n2("UnfocusedEmpty", 1);
        f24404b = n2Var2;
        n2 n2Var3 = new n2("UnfocusedNotEmpty", 2);
        f24405c = n2Var3;
        f24406d = new n2[]{n2Var, n2Var2, n2Var3};
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f24406d.clone();
    }
}
