package df;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 {
    public static final /* synthetic */ c1[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f19781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f19782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c1 f19783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c1 f19784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c1 f19785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c1 f19786f;

    static {
        c1 c1Var = new c1("UNAVAILABLE", 0);
        f19781a = c1Var;
        c1 c1Var2 = new c1("PREPARING", 1);
        f19782b = c1Var2;
        c1 c1Var3 = new c1("PREPARED", 2);
        f19783c = c1Var3;
        c1 c1Var4 = new c1("CONNECTED", 3);
        f19784d = c1Var4;
        c1 c1Var5 = new c1("INTERRUPTED", 4);
        f19785e = c1Var5;
        c1 c1Var6 = new c1("EXPIRED", 5);
        f19786f = c1Var6;
        c1[] c1VarArr = {c1Var, c1Var2, c1Var3, c1Var4, c1Var5, c1Var6};
        C = c1VarArr;
        cf.j3.h(c1VarArr);
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) C.clone();
    }
}
