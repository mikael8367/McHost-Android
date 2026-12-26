package s1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f31850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j1 f31851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j1 f31852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j1[] f31853d;

    static {
        j1 j1Var = new j1("ContinueTraversal", 0);
        f31850a = j1Var;
        j1 j1Var2 = new j1("SkipSubtreeAndContinueTraversal", 1);
        f31851b = j1Var2;
        j1 j1Var3 = new j1("CancelTraversal", 2);
        f31852c = j1Var3;
        f31853d = new j1[]{j1Var, j1Var2, j1Var3};
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f31853d.clone();
    }
}
