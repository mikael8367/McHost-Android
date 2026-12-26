package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f3180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f3181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1 f3182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f3183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a1[] f3184e;

    static {
        a1 a1Var = new a1("SUPPORTED", 0);
        f3180a = a1Var;
        a1 a1Var2 = new a1("SUPPORTED_WITH_WARNING", 1);
        f3181b = a1Var2;
        a1 a1Var3 = new a1("NEEDS_INSPECTION", 2);
        f3182c = a1Var3;
        a1 a1Var4 = new a1("UNSUPPORTED", 3);
        f3183d = a1Var4;
        a1[] a1VarArr = {a1Var, a1Var2, a1Var3, a1Var4};
        f3184e = a1VarArr;
        j3.h(a1VarArr);
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) f3184e.clone();
    }
}
