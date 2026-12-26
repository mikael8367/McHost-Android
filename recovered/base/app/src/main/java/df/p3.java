package df;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p3 f20114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p3 f20115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ p3[] f20116c;

    static {
        p3 p3Var = new p3("NO_TIME", 0);
        f20114a = p3Var;
        p3 p3Var2 = new p3("OTHER", 1);
        f20115b = p3Var2;
        p3[] p3VarArr = {p3Var, p3Var2};
        f20116c = p3VarArr;
        cf.j3.h(p3VarArr);
    }

    public static p3 valueOf(String str) {
        return (p3) Enum.valueOf(p3.class, str);
    }

    public static p3[] values() {
        return (p3[]) f20116c.clone();
    }
}
