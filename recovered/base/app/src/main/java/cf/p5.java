package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p5 f4560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p5 f4561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p5 f4562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p5[] f4563d;

    static {
        p5 p5Var = new p5("TOO_LARGE", 0);
        f4560a = p5Var;
        p5 p5Var2 = new p5("NOT_A_PLUGIN", 1);
        f4561b = p5Var2;
        p5 p5Var3 = new p5("MANAGED_NAME", 2);
        f4562c = p5Var3;
        p5[] p5VarArr = {p5Var, p5Var2, p5Var3};
        f4563d = p5VarArr;
        j3.h(p5VarArr);
    }

    public static p5 valueOf(String str) {
        return (p5) Enum.valueOf(p5.class, str);
    }

    public static p5[] values() {
        return (p5[]) f4563d.clone();
    }
}
