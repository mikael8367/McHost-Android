package com.google.android.gms.internal.consent_sdk;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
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
public final class y6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y6 f16149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y6 f16150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y6 f16151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y6[] f16152f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z6 f16153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16154b;

    /* JADX INFO: Fake field, exist only in values array */
    y6 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    y6 EF2;

    static {
        y6 y6Var = new y6("DOUBLE", 0, z6.f16173d, 1);
        y6 y6Var2 = new y6("FLOAT", 1, z6.f16172c, 5);
        z6 z6Var = z6.f16171b;
        y6 y6Var3 = new y6("INT64", 2, z6Var, 0);
        f16149c = y6Var3;
        y6 y6Var4 = new y6("UINT64", 3, z6Var, 0);
        z6 z6Var2 = z6.f16170a;
        y6 y6Var5 = new y6("INT32", 4, z6Var2, 0);
        y6 y6Var6 = new y6("FIXED64", 5, z6Var, 1);
        y6 y6Var7 = new y6("FIXED32", 6, z6Var2, 5);
        y6 y6Var8 = new y6("BOOL", 7, z6.f16174e, 0);
        y6 y6Var9 = new y6("STRING", 8, z6.f16175f, 2);
        f16150d = y6Var9;
        z6 z6Var3 = z6.E;
        y6 y6Var10 = new y6("GROUP", 9, z6Var3, 3);
        f16151e = y6Var10;
        f16152f = new y6[]{y6Var, y6Var2, y6Var3, y6Var4, y6Var5, y6Var6, y6Var7, y6Var8, y6Var9, y6Var10, new y6("MESSAGE", 10, z6Var3, 2), new y6("BYTES", 11, z6.C, 2), new y6("UINT32", 12, z6Var2, 0), new y6("ENUM", 13, z6.D, 0), new y6("SFIXED32", 14, z6Var2, 5), new y6("SFIXED64", 15, z6Var, 1), new y6("SINT32", 16, z6Var2, 0), new y6("SINT64", 17, z6Var, 0)};
    }

    public y6(String str, int i4, z6 z6Var, int i10) {
        super(str, i4);
        this.f16153a = z6Var;
        this.f16154b = i10;
    }

    public static y6[] values() {
        return (y6[]) f16152f.clone();
    }
}
