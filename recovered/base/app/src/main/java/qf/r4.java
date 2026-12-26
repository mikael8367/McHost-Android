package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r4 f30988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r4 f30989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r4 f30990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r4[] f30991d;

    static {
        r4 r4Var = new r4("RELAY_PREPARED", 0);
        f30988a = r4Var;
        r4 r4Var2 = new r4("AD_NOT_CONFIRMED", 1);
        f30989b = r4Var2;
        r4 r4Var3 = new r4("NO_RELAY", 2);
        f30990c = r4Var3;
        r4[] r4VarArr = {r4Var, r4Var2, r4Var3};
        f30991d = r4VarArr;
        cf.j3.h(r4VarArr);
    }

    public static r4 valueOf(String str) {
        return (r4) Enum.valueOf(r4.class, str);
    }

    public static r4[] values() {
        return (r4[]) f30991d.clone();
    }
}
