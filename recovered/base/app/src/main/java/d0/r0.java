package d0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f19186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r0 f19187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r0 f19188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r0[] f19189d;

    static {
        r0 r0Var = new r0("Cursor", 0);
        f19186a = r0Var;
        r0 r0Var2 = new r0("SelectionStart", 1);
        f19187b = r0Var2;
        r0 r0Var3 = new r0("SelectionEnd", 2);
        f19188c = r0Var3;
        f19189d = new r0[]{r0Var, r0Var2, r0Var3};
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) f19189d.clone();
    }
}
