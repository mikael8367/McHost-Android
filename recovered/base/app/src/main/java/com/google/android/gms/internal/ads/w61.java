package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w61 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f14119c;

    public w61(Object obj, Object obj2, Object obj3) {
        this.f14117a = obj;
        this.f14118b = obj2;
        this.f14119c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f14117a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f14118b);
        String strValueOf3 = String.valueOf(obj);
        String strValueOf4 = String.valueOf(this.f14119c);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 33, length2, 5, length3) + 1 + strValueOf4.length());
        a4.a.u(sb2, "Multiple entries with same key: ", strValueOf, "=", strValueOf2);
        return new IllegalArgumentException(s.f0.q(sb2, " and ", strValueOf3, "=", strValueOf4));
    }
}
