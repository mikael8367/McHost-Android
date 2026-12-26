package com.google.android.gms.internal.measurement;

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
public final class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f17029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1 f17030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1[] f17031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a1[] f17032e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17033a;

    /* JADX INFO: Fake field, exist only in values array */
    a1 EF0;

    static {
        s1 s1Var = s1.f17632e;
        a1 a1Var = new a1("DOUBLE", 0, 0, 1, s1Var);
        s1 s1Var2 = s1.f17631d;
        a1 a1Var2 = new a1("FLOAT", 1, 1, 1, s1Var2);
        s1 s1Var3 = s1.f17630c;
        a1 a1Var3 = new a1("INT64", 2, 2, 1, s1Var3);
        a1 a1Var4 = new a1("UINT64", 3, 3, 1, s1Var3);
        s1 s1Var4 = s1.f17629b;
        a1 a1Var5 = new a1("INT32", 4, 4, 1, s1Var4);
        a1 a1Var6 = new a1("FIXED64", 5, 5, 1, s1Var3);
        a1 a1Var7 = new a1("FIXED32", 6, 6, 1, s1Var4);
        s1 s1Var5 = s1.f17633f;
        a1 a1Var8 = new a1("BOOL", 7, 7, 1, s1Var5);
        s1 s1Var6 = s1.C;
        a1 a1Var9 = new a1("STRING", 8, 8, 1, s1Var6);
        s1 s1Var7 = s1.F;
        a1 a1Var10 = new a1("MESSAGE", 9, 9, 1, s1Var7);
        s1 s1Var8 = s1.D;
        a1 a1Var11 = new a1("BYTES", 10, 10, 1, s1Var8);
        a1 a1Var12 = new a1("UINT32", 11, 11, 1, s1Var4);
        s1 s1Var9 = s1.E;
        a1 a1Var13 = new a1("ENUM", 12, 12, 1, s1Var9);
        a1 a1Var14 = new a1("SFIXED32", 13, 13, 1, s1Var4);
        a1 a1Var15 = new a1("SFIXED64", 14, 14, 1, s1Var3);
        a1 a1Var16 = new a1("SINT32", 15, 15, 1, s1Var4);
        a1 a1Var17 = new a1("SINT64", 16, 16, 1, s1Var3);
        a1 a1Var18 = new a1("GROUP", 17, 17, 1, s1Var7);
        a1 a1Var19 = new a1("DOUBLE_LIST", 18, 18, 2, s1Var);
        a1 a1Var20 = new a1("FLOAT_LIST", 19, 19, 2, s1Var2);
        a1 a1Var21 = new a1("INT64_LIST", 20, 20, 2, s1Var3);
        a1 a1Var22 = new a1("UINT64_LIST", 21, 21, 2, s1Var3);
        a1 a1Var23 = new a1("INT32_LIST", 22, 22, 2, s1Var4);
        a1 a1Var24 = new a1("FIXED64_LIST", 23, 23, 2, s1Var3);
        a1 a1Var25 = new a1("FIXED32_LIST", 24, 24, 2, s1Var4);
        a1 a1Var26 = new a1("BOOL_LIST", 25, 25, 2, s1Var5);
        a1 a1Var27 = new a1("STRING_LIST", 26, 26, 2, s1Var6);
        a1 a1Var28 = new a1("MESSAGE_LIST", 27, 27, 2, s1Var7);
        a1 a1Var29 = new a1("BYTES_LIST", 28, 28, 2, s1Var8);
        a1 a1Var30 = new a1("UINT32_LIST", 29, 29, 2, s1Var4);
        a1 a1Var31 = new a1("ENUM_LIST", 30, 30, 2, s1Var9);
        a1 a1Var32 = new a1("SFIXED32_LIST", 31, 31, 2, s1Var4);
        a1 a1Var33 = new a1("SFIXED64_LIST", 32, 32, 2, s1Var3);
        a1 a1Var34 = new a1("SINT32_LIST", 33, 33, 2, s1Var4);
        a1 a1Var35 = new a1("SINT64_LIST", 34, 34, 2, s1Var3);
        a1 a1Var36 = new a1("DOUBLE_LIST_PACKED", 35, 35, 3, s1Var);
        f17029b = a1Var36;
        a1 a1Var37 = new a1("FLOAT_LIST_PACKED", 36, 36, 3, s1Var2);
        a1 a1Var38 = new a1("INT64_LIST_PACKED", 37, 37, 3, s1Var3);
        a1 a1Var39 = new a1("UINT64_LIST_PACKED", 38, 38, 3, s1Var3);
        a1 a1Var40 = new a1("INT32_LIST_PACKED", 39, 39, 3, s1Var4);
        a1 a1Var41 = new a1("FIXED64_LIST_PACKED", 40, 40, 3, s1Var3);
        a1 a1Var42 = new a1("FIXED32_LIST_PACKED", 41, 41, 3, s1Var4);
        a1 a1Var43 = new a1("BOOL_LIST_PACKED", 42, 42, 3, s1Var5);
        a1 a1Var44 = new a1("UINT32_LIST_PACKED", 43, 43, 3, s1Var4);
        a1 a1Var45 = new a1("ENUM_LIST_PACKED", 44, 44, 3, s1Var9);
        a1 a1Var46 = new a1("SFIXED32_LIST_PACKED", 45, 45, 3, s1Var4);
        a1 a1Var47 = new a1("SFIXED64_LIST_PACKED", 46, 46, 3, s1Var3);
        a1 a1Var48 = new a1("SINT32_LIST_PACKED", 47, 47, 3, s1Var4);
        a1 a1Var49 = new a1("SINT64_LIST_PACKED", 48, 48, 3, s1Var3);
        f17030c = a1Var49;
        f17032e = new a1[]{a1Var, a1Var2, a1Var3, a1Var4, a1Var5, a1Var6, a1Var7, a1Var8, a1Var9, a1Var10, a1Var11, a1Var12, a1Var13, a1Var14, a1Var15, a1Var16, a1Var17, a1Var18, a1Var19, a1Var20, a1Var21, a1Var22, a1Var23, a1Var24, a1Var25, a1Var26, a1Var27, a1Var28, a1Var29, a1Var30, a1Var31, a1Var32, a1Var33, a1Var34, a1Var35, a1Var36, a1Var37, a1Var38, a1Var39, a1Var40, a1Var41, a1Var42, a1Var43, a1Var44, a1Var45, a1Var46, a1Var47, a1Var48, a1Var49, new a1("GROUP_LIST", 49, 49, 2, s1Var7), new a1("MAP", 50, 50, 4, s1.f17628a)};
        a1[] a1VarArrValues = values();
        f17031d = new a1[a1VarArrValues.length];
        for (a1 a1Var50 : a1VarArrValues) {
            f17031d[a1Var50.f17033a] = a1Var50;
        }
    }

    public a1(String str, int i4, int i10, int i11, s1 s1Var) {
        super(str, i4);
        this.f17033a = i10;
        int i12 = i11 - 1;
        if (i12 == 1 || i12 == 3) {
            s1Var.getClass();
        }
        if (i11 == 1) {
            s1 s1Var2 = s1.f17628a;
            s1Var.ordinal();
        }
    }

    public static a1[] values() {
        return (a1[]) f17032e.clone();
    }
}
