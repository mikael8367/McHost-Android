package com.google.android.gms.internal.consent_sdk;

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
public final class o5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o5 f16048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o5 f16049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o5[] f16050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o5[] f16051e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16052a;

    /* JADX INFO: Fake field, exist only in values array */
    o5 EF0;

    static {
        v5 v5Var = v5.f16124e;
        o5 o5Var = new o5("DOUBLE", 0, 0, 1, v5Var);
        v5 v5Var2 = v5.f16123d;
        o5 o5Var2 = new o5("FLOAT", 1, 1, 1, v5Var2);
        v5 v5Var3 = v5.f16122c;
        o5 o5Var3 = new o5("INT64", 2, 2, 1, v5Var3);
        o5 o5Var4 = new o5("UINT64", 3, 3, 1, v5Var3);
        v5 v5Var4 = v5.f16121b;
        o5 o5Var5 = new o5("INT32", 4, 4, 1, v5Var4);
        o5 o5Var6 = new o5("FIXED64", 5, 5, 1, v5Var3);
        o5 o5Var7 = new o5("FIXED32", 6, 6, 1, v5Var4);
        v5 v5Var5 = v5.f16125f;
        o5 o5Var8 = new o5("BOOL", 7, 7, 1, v5Var5);
        v5 v5Var6 = v5.C;
        o5 o5Var9 = new o5("STRING", 8, 8, 1, v5Var6);
        v5 v5Var7 = v5.F;
        o5 o5Var10 = new o5("MESSAGE", 9, 9, 1, v5Var7);
        v5 v5Var8 = v5.D;
        o5 o5Var11 = new o5("BYTES", 10, 10, 1, v5Var8);
        o5 o5Var12 = new o5("UINT32", 11, 11, 1, v5Var4);
        v5 v5Var9 = v5.E;
        o5 o5Var13 = new o5("ENUM", 12, 12, 1, v5Var9);
        o5 o5Var14 = new o5("SFIXED32", 13, 13, 1, v5Var4);
        o5 o5Var15 = new o5("SFIXED64", 14, 14, 1, v5Var3);
        o5 o5Var16 = new o5("SINT32", 15, 15, 1, v5Var4);
        o5 o5Var17 = new o5("SINT64", 16, 16, 1, v5Var3);
        o5 o5Var18 = new o5("GROUP", 17, 17, 1, v5Var7);
        o5 o5Var19 = new o5("DOUBLE_LIST", 18, 18, 2, v5Var);
        o5 o5Var20 = new o5("FLOAT_LIST", 19, 19, 2, v5Var2);
        o5 o5Var21 = new o5("INT64_LIST", 20, 20, 2, v5Var3);
        o5 o5Var22 = new o5("UINT64_LIST", 21, 21, 2, v5Var3);
        o5 o5Var23 = new o5("INT32_LIST", 22, 22, 2, v5Var4);
        o5 o5Var24 = new o5("FIXED64_LIST", 23, 23, 2, v5Var3);
        o5 o5Var25 = new o5("FIXED32_LIST", 24, 24, 2, v5Var4);
        o5 o5Var26 = new o5("BOOL_LIST", 25, 25, 2, v5Var5);
        o5 o5Var27 = new o5("STRING_LIST", 26, 26, 2, v5Var6);
        o5 o5Var28 = new o5("MESSAGE_LIST", 27, 27, 2, v5Var7);
        o5 o5Var29 = new o5("BYTES_LIST", 28, 28, 2, v5Var8);
        o5 o5Var30 = new o5("UINT32_LIST", 29, 29, 2, v5Var4);
        o5 o5Var31 = new o5("ENUM_LIST", 30, 30, 2, v5Var9);
        o5 o5Var32 = new o5("SFIXED32_LIST", 31, 31, 2, v5Var4);
        o5 o5Var33 = new o5("SFIXED64_LIST", 32, 32, 2, v5Var3);
        o5 o5Var34 = new o5("SINT32_LIST", 33, 33, 2, v5Var4);
        o5 o5Var35 = new o5("SINT64_LIST", 34, 34, 2, v5Var3);
        o5 o5Var36 = new o5("DOUBLE_LIST_PACKED", 35, 35, 3, v5Var);
        f16048b = o5Var36;
        o5 o5Var37 = new o5("FLOAT_LIST_PACKED", 36, 36, 3, v5Var2);
        o5 o5Var38 = new o5("INT64_LIST_PACKED", 37, 37, 3, v5Var3);
        o5 o5Var39 = new o5("UINT64_LIST_PACKED", 38, 38, 3, v5Var3);
        o5 o5Var40 = new o5("INT32_LIST_PACKED", 39, 39, 3, v5Var4);
        o5 o5Var41 = new o5("FIXED64_LIST_PACKED", 40, 40, 3, v5Var3);
        o5 o5Var42 = new o5("FIXED32_LIST_PACKED", 41, 41, 3, v5Var4);
        o5 o5Var43 = new o5("BOOL_LIST_PACKED", 42, 42, 3, v5Var5);
        o5 o5Var44 = new o5("UINT32_LIST_PACKED", 43, 43, 3, v5Var4);
        o5 o5Var45 = new o5("ENUM_LIST_PACKED", 44, 44, 3, v5Var9);
        o5 o5Var46 = new o5("SFIXED32_LIST_PACKED", 45, 45, 3, v5Var4);
        o5 o5Var47 = new o5("SFIXED64_LIST_PACKED", 46, 46, 3, v5Var3);
        o5 o5Var48 = new o5("SINT32_LIST_PACKED", 47, 47, 3, v5Var4);
        o5 o5Var49 = new o5("SINT64_LIST_PACKED", 48, 48, 3, v5Var3);
        f16049c = o5Var49;
        f16051e = new o5[]{o5Var, o5Var2, o5Var3, o5Var4, o5Var5, o5Var6, o5Var7, o5Var8, o5Var9, o5Var10, o5Var11, o5Var12, o5Var13, o5Var14, o5Var15, o5Var16, o5Var17, o5Var18, o5Var19, o5Var20, o5Var21, o5Var22, o5Var23, o5Var24, o5Var25, o5Var26, o5Var27, o5Var28, o5Var29, o5Var30, o5Var31, o5Var32, o5Var33, o5Var34, o5Var35, o5Var36, o5Var37, o5Var38, o5Var39, o5Var40, o5Var41, o5Var42, o5Var43, o5Var44, o5Var45, o5Var46, o5Var47, o5Var48, o5Var49, new o5("GROUP_LIST", 49, 49, 2, v5Var7), new o5("MAP", 50, 50, 4, v5.f16120a)};
        o5[] o5VarArrValues = values();
        f16050d = new o5[o5VarArrValues.length];
        for (o5 o5Var50 : o5VarArrValues) {
            f16050d[o5Var50.f16052a] = o5Var50;
        }
    }

    public o5(String str, int i4, int i10, int i11, v5 v5Var) {
        super(str, i4);
        this.f16052a = i10;
        int i12 = i11 - 1;
        if (i12 == 1 || i12 == 3) {
            v5Var.getClass();
        }
        if (i11 == 1) {
            v5 v5Var2 = v5.f16120a;
            v5Var.ordinal();
        }
    }

    public static o5[] values() {
        return (o5[]) f16051e.clone();
    }
}
