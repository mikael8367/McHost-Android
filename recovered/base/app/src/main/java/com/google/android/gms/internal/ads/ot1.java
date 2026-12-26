package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 implements nt1, jt1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ot1 f11404b = new ot1(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11405a;

    public ot1(Object obj) {
        this.f11405a = obj;
    }

    public static ot1 a(Object obj) {
        if (obj != null) {
            return new ot1(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public static ot1 b(Object obj) {
        return obj == null ? f11404b : new ot1(obj);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        return this.f11405a;
    }
}
