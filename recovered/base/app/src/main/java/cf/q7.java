package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q7 {
    public static final /* synthetic */ dg.b C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q7 f4672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f4673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q7 f4674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q7 f4675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q7 f4676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ q7[] f4677f;

    static {
        q7 q7Var = new q7("NEOFORGE", 0);
        f4672a = q7Var;
        q7 q7Var2 = new q7("FORGE", 1);
        f4673b = q7Var2;
        q7 q7Var3 = new q7("FABRIC", 2);
        f4674c = q7Var3;
        q7 q7Var4 = new q7("QUILT", 3);
        f4675d = q7Var4;
        q7 q7Var5 = new q7("UNKNOWN", 4);
        f4676e = q7Var5;
        q7[] q7VarArr = {q7Var, q7Var2, q7Var3, q7Var4, q7Var5};
        f4677f = q7VarArr;
        C = j3.h(q7VarArr);
    }

    public static q7 valueOf(String str) {
        return (q7) Enum.valueOf(q7.class, str);
    }

    public static q7[] values() {
        return (q7[]) f4677f.clone();
    }
}
