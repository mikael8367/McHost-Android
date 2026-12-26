package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f30791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f30792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f30793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l0[] f30794d;

    static {
        l0 l0Var = new l0("DELIVERED", 0);
        f30791a = l0Var;
        l0 l0Var2 = new l0("REFUSED", 1);
        f30792b = l0Var2;
        l0 l0Var3 = new l0("FAILED", 2);
        f30793c = l0Var3;
        l0[] l0VarArr = {l0Var, l0Var2, l0Var3};
        f30794d = l0VarArr;
        cf.j3.h(l0VarArr);
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) f30794d.clone();
    }
}
