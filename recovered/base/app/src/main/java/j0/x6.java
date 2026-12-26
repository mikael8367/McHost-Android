package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x6 f24735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ x6[] f24736b;

    /* JADX INFO: Fake field, exist only in values array */
    x6 EF0;

    static {
        x6 x6Var = new x6("Filled", 0);
        x6 x6Var2 = new x6("Outlined", 1);
        f24735a = x6Var2;
        f24736b = new x6[]{x6Var, x6Var2};
    }

    public static x6 valueOf(String str) {
        return (x6) Enum.valueOf(x6.class, str);
    }

    public static x6[] values() {
        return (x6[]) f24736b.clone();
    }
}
