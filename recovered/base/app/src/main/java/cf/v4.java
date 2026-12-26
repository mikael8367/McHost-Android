package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v4 f5066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ v4[] f5067b;

    /* JADX INFO: Fake field, exist only in values array */
    v4 EF0;

    static {
        v4 v4Var = new v4("OPTIONAL", 0);
        v4 v4Var2 = new v4("INCOMPATIBLE", 1);
        v4 v4Var3 = new v4("DISCOURAGED", 2);
        f5066a = v4Var3;
        v4[] v4VarArr = {v4Var, v4Var2, v4Var3};
        f5067b = v4VarArr;
        j3.h(v4VarArr);
    }

    public static v4 valueOf(String str) {
        return (v4) Enum.valueOf(v4.class, str);
    }

    public static v4[] values() {
        return (v4[]) f5067b.clone();
    }
}
