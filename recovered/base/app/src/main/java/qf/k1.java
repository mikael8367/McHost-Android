package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k1 f30764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k1 f30765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k1 f30766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k1 f30767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ k1[] f30768e;

    static {
        k1 k1Var = new k1("NONE", 0);
        f30764a = k1Var;
        k1 k1Var2 = new k1("ACTIVE", 1);
        f30765b = k1Var2;
        k1 k1Var3 = new k1("PENDING", 2);
        f30766c = k1Var3;
        k1 k1Var4 = new k1("SUSPENDED", 3);
        f30767d = k1Var4;
        k1[] k1VarArr = {k1Var, k1Var2, k1Var3, k1Var4};
        f30768e = k1VarArr;
        cf.j3.h(k1VarArr);
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) f30768e.clone();
    }
}
