package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p7 f4570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p7 f4571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ p7[] f4572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ dg.b f4573d;

    static {
        p7 p7Var = new p7("JAR", 0);
        f4570a = p7Var;
        p7 p7Var2 = new p7("MAIN_CLASS", 1);
        f4571b = p7Var2;
        p7[] p7VarArr = {p7Var, p7Var2, new p7("MODULE", 2)};
        f4572c = p7VarArr;
        f4573d = j3.h(p7VarArr);
    }

    public static p7 valueOf(String str) {
        return (p7) Enum.valueOf(p7.class, str);
    }

    public static p7[] values() {
        return (p7[]) f4572c.clone();
    }
}
