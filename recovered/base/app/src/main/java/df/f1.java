package df;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f19847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1 f19848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f1 f19849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f1[] f19850d;

    static {
        f1 f1Var = new f1("ABSENT", 0);
        f19847a = f1Var;
        f1 f1Var2 = new f1("REVIEWED", 1);
        f19848b = f1Var2;
        f1 f1Var3 = new f1("UNKNOWN", 2);
        f19849c = f1Var3;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3};
        f19850d = f1VarArr;
        cf.j3.h(f1VarArr);
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f19850d.clone();
    }
}
