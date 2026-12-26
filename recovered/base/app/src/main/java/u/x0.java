package u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f33182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f33183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ x0[] f33184c;

    static {
        x0 x0Var = new x0("Default", 0);
        f33182a = x0Var;
        x0 x0Var2 = new x0("UserInput", 1);
        f33183b = x0Var2;
        f33184c = new x0[]{x0Var, x0Var2, new x0("PreventUserInput", 2)};
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) f33184c.clone();
    }
}
