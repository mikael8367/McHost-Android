package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u3 f18112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3 f18113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u3 f18114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u3[] f18115f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3 f18116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18117b;

    /* JADX INFO: Fake field, exist only in values array */
    u3 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    u3 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    u3 EF0;

    static {
        u3 u3Var = new u3("DOUBLE", 0, v3.f18126d, 1);
        u3 u3Var2 = new u3("FLOAT", 1, v3.f18125c, 5);
        v3 v3Var = v3.f18124b;
        u3 u3Var3 = new u3("INT64", 2, v3Var, 0);
        u3 u3Var4 = new u3("UINT64", 3, v3Var, 0);
        v3 v3Var2 = v3.f18123a;
        u3 u3Var5 = new u3("INT32", 4, v3Var2, 0);
        u3 u3Var6 = new u3("FIXED64", 5, v3Var, 1);
        u3 u3Var7 = new u3("FIXED32", 6, v3Var2, 5);
        u3 u3Var8 = new u3("BOOL", 7, v3.f18127e, 0);
        u3 u3Var9 = new u3("STRING", 8, v3.f18128f, 2);
        f18112c = u3Var9;
        v3 v3Var3 = v3.E;
        u3 u3Var10 = new u3("GROUP", 9, v3Var3, 3);
        f18113d = u3Var10;
        u3 u3Var11 = new u3("MESSAGE", 10, v3Var3, 2);
        f18114e = u3Var11;
        f18115f = new u3[]{u3Var, u3Var2, u3Var3, u3Var4, u3Var5, u3Var6, u3Var7, u3Var8, u3Var9, u3Var10, u3Var11, new u3("BYTES", 11, v3.C, 2), new u3("UINT32", 12, v3Var2, 0), new u3("ENUM", 13, v3.D, 0), new u3("SFIXED32", 14, v3Var2, 5), new u3("SFIXED64", 15, v3Var, 1), new u3("SINT32", 16, v3Var2, 0), new u3("SINT64", 17, v3Var, 0)};
    }

    public u3(String str, int i4, v3 v3Var, int i10) {
        super(str, i4);
        this.f18116a = v3Var;
        this.f18117b = i10;
    }

    public static u3[] values() {
        return (u3[]) f18115f.clone();
    }
}
