package x9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m3 f35637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m3 f35638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ m3[] f35639c;

    static {
        m3 m3Var = new m3("CONSENT", 0);
        f35637a = m3Var;
        m3 m3Var2 = new m3("LEGITIMATE_INTEREST", 1);
        m3 m3Var3 = new m3("FLEXIBLE_CONSENT", 2);
        m3 m3Var4 = new m3("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        f35638b = m3Var4;
        f35639c = new m3[]{m3Var, m3Var2, m3Var3, m3Var4};
    }

    public static m3[] values() {
        return (m3[]) f35639c.clone();
    }
}
