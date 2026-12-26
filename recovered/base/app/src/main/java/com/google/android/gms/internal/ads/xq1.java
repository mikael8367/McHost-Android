package com.google.android.gms.internal.ads;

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
public final class xq1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xq1 f14622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xq1 f14623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final xq1 f14624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ xq1[] f14625f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yq1 f14626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14627b;

    /* JADX INFO: Fake field, exist only in values array */
    xq1 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    xq1 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    xq1 EF0;

    static {
        xq1 xq1Var = new xq1("DOUBLE", 0, yq1.f15361d, 1);
        xq1 xq1Var2 = new xq1("FLOAT", 1, yq1.f15360c, 5);
        yq1 yq1Var = yq1.f15359b;
        xq1 xq1Var3 = new xq1("INT64", 2, yq1Var, 0);
        xq1 xq1Var4 = new xq1("UINT64", 3, yq1Var, 0);
        yq1 yq1Var2 = yq1.f15358a;
        xq1 xq1Var5 = new xq1("INT32", 4, yq1Var2, 0);
        xq1 xq1Var6 = new xq1("FIXED64", 5, yq1Var, 1);
        xq1 xq1Var7 = new xq1("FIXED32", 6, yq1Var2, 5);
        xq1 xq1Var8 = new xq1("BOOL", 7, yq1.f15362e, 0);
        xq1 xq1Var9 = new xq1("STRING", 8, yq1.f15363f, 2);
        f14622c = xq1Var9;
        yq1 yq1Var3 = yq1.E;
        xq1 xq1Var10 = new xq1("GROUP", 9, yq1Var3, 3);
        f14623d = xq1Var10;
        xq1 xq1Var11 = new xq1("MESSAGE", 10, yq1Var3, 2);
        f14624e = xq1Var11;
        f14625f = new xq1[]{xq1Var, xq1Var2, xq1Var3, xq1Var4, xq1Var5, xq1Var6, xq1Var7, xq1Var8, xq1Var9, xq1Var10, xq1Var11, new xq1("BYTES", 11, yq1.C, 2), new xq1("UINT32", 12, yq1Var2, 0), new xq1("ENUM", 13, yq1.D, 0), new xq1("SFIXED32", 14, yq1Var2, 5), new xq1("SFIXED64", 15, yq1Var, 1), new xq1("SINT32", 16, yq1Var2, 0), new xq1("SINT64", 17, yq1Var, 0)};
    }

    public xq1(String str, int i4, yq1 yq1Var, int i10) {
        super(str, i4);
        this.f14626a = yq1Var;
        this.f14627b = i10;
    }

    public static xq1[] values() {
        return (xq1[]) f14625f.clone();
    }
}
