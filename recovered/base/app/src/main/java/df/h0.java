package df;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f19895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f19896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f19897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h0[] f19898d;

    static {
        h0 h0Var = new h0("ABSENT", 0);
        f19895a = h0Var;
        h0 h0Var2 = new h0("REVIEWED", 1);
        f19896b = h0Var2;
        h0 h0Var3 = new h0("UNKNOWN", 2);
        f19897c = h0Var3;
        h0[] h0VarArr = {h0Var, h0Var2, h0Var3};
        f19898d = h0VarArr;
        cf.j3.h(h0VarArr);
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) f19898d.clone();
    }
}
