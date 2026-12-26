package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18131c;

    public w(Object obj, Object obj2, Object obj3) {
        this.f18129a = obj;
        this.f18130b = obj2;
        this.f18131c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f18129a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f18130b);
        return new IllegalArgumentException(a4.a.j(a4.a.l("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f18131c)));
    }
}
