package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f30493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f30494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f30495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a0[] f30496d;

    static {
        a0 a0Var = new a0("NONE", 0);
        f30493a = a0Var;
        a0 a0Var2 = new a0("PROBE", 1);
        f30494b = a0Var2;
        a0 a0Var3 = new a0("FROZEN", 2);
        f30495c = a0Var3;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3};
        f30496d = a0VarArr;
        cf.j3.h(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f30496d.clone();
    }
}
