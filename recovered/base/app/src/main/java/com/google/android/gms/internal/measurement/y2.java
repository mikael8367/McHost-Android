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
public final class y2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y2 f17812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y2 f17813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y2 f17814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y2[] f17815f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z2 f17816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17817b;

    /* JADX INFO: Fake field, exist only in values array */
    y2 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    y2 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    y2 EF0;

    static {
        y2 y2Var = new y2("DOUBLE", 0, z2.f17847d, 1);
        y2 y2Var2 = new y2("FLOAT", 1, z2.f17846c, 5);
        z2 z2Var = z2.f17845b;
        y2 y2Var3 = new y2("INT64", 2, z2Var, 0);
        y2 y2Var4 = new y2("UINT64", 3, z2Var, 0);
        z2 z2Var2 = z2.f17844a;
        y2 y2Var5 = new y2("INT32", 4, z2Var2, 0);
        y2 y2Var6 = new y2("FIXED64", 5, z2Var, 1);
        y2 y2Var7 = new y2("FIXED32", 6, z2Var2, 5);
        y2 y2Var8 = new y2("BOOL", 7, z2.f17848e, 0);
        y2 y2Var9 = new y2("STRING", 8, z2.f17849f, 2);
        f17812c = y2Var9;
        z2 z2Var3 = z2.E;
        y2 y2Var10 = new y2("GROUP", 9, z2Var3, 3);
        f17813d = y2Var10;
        y2 y2Var11 = new y2("MESSAGE", 10, z2Var3, 2);
        f17814e = y2Var11;
        f17815f = new y2[]{y2Var, y2Var2, y2Var3, y2Var4, y2Var5, y2Var6, y2Var7, y2Var8, y2Var9, y2Var10, y2Var11, new y2("BYTES", 11, z2.C, 2), new y2("UINT32", 12, z2Var2, 0), new y2("ENUM", 13, z2.D, 0), new y2("SFIXED32", 14, z2Var2, 5), new y2("SFIXED64", 15, z2Var, 1), new y2("SINT32", 16, z2Var2, 0), new y2("SINT64", 17, z2Var, 0)};
    }

    public y2(String str, int i4, z2 z2Var, int i10) {
        super(str, i4);
        this.f17816a = z2Var;
        this.f17817b = i10;
    }

    public static y2[] values() {
        return (y2[]) f17815f.clone();
    }
}
