package mi;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f28192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f28193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b0[] f28194d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f28195a;

    /* JADX INFO: Fake field, exist only in values array */
    b0 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    b0 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    b0 EF2;

    static {
        b0 b0Var = new b0("V0_4_0", 0, null);
        b0 b0Var2 = new b0("V0_5_0", 1, null);
        b0 b0Var3 = new b0("V1_0_0", 2, null);
        b0 b0Var4 = new b0("LATEST", 3, b0Var3);
        f28192b = b0Var4;
        b0 b0Var5 = new b0("HEAD", 4, null);
        f28193c = b0Var5;
        f28194d = new b0[]{b0Var, b0Var2, b0Var3, b0Var4, b0Var5};
    }

    public b0(String str, int i4, b0 b0Var) {
        super(str, i4);
        this.f28195a = b0Var == null ? this : b0Var;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f28194d.clone();
    }
}
