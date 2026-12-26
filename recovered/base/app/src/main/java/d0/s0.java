package d0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f19198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s0 f19199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s0 f19200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s0[] f19201d;

    static {
        s0 s0Var = new s0("None", 0);
        f19198a = s0Var;
        s0 s0Var2 = new s0("Selection", 1);
        f19199b = s0Var2;
        s0 s0Var3 = new s0("Cursor", 2);
        f19200c = s0Var3;
        f19201d = new s0[]{s0Var, s0Var2, s0Var3};
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) f19201d.clone();
    }
}
