package qf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a3 f30505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a3 f30506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a3 f30507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a3[] f30508d;

    static {
        a3 a3Var = new a3("SERVER_FULL", 0);
        f30505a = a3Var;
        a3 a3Var2 = new a3("FIRST_GAME", 1);
        f30506b = a3Var2;
        a3 a3Var3 = new a3("WEEK_PASS", 2);
        f30507c = a3Var3;
        a3[] a3VarArr = {a3Var, a3Var2, a3Var3};
        f30508d = a3VarArr;
        cf.j3.h(a3VarArr);
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) f30508d.clone();
    }
}
