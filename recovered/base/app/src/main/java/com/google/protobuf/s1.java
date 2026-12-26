package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 implements Comparable {
    public final boolean C;
    public final java.lang.reflect.Field D;
    public final Object E;
    public final Internal.EnumVerifier F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Field f18567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FieldType f18568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.reflect.Field f18570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18572f;

    public s1(java.lang.reflect.Field field, int i4, FieldType fieldType, java.lang.reflect.Field field2, int i10, boolean z2, boolean z8, Object obj, Internal.EnumVerifier enumVerifier, java.lang.reflect.Field field3) {
        this.f18567a = field;
        this.f18568b = fieldType;
        this.f18569c = i4;
        this.f18570d = field2;
        this.f18571e = i10;
        this.f18572f = z2;
        this.C = z8;
        this.E = obj;
        this.F = enumVerifier;
        this.D = field3;
    }

    public static void a(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException(l.c.e(i4, "fieldNumber must be positive: "));
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f18569c - ((s1) obj).f18569c;
    }
}
