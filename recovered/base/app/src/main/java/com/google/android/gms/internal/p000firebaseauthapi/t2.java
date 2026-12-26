package com.google.android.gms.internal.p000firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f16827a;

    public t2(Unsafe unsafe) {
        this.f16827a = unsafe;
    }

    public abstract double a(Object obj, long j);

    public final void b(Object obj, int i4, long j) {
        this.f16827a.putInt(obj, j, i4);
    }

    public abstract void c(Object obj, long j, double d10);

    public abstract void d(Object obj, long j, float f10);

    public final void e(Object obj, long j, long j10) {
        this.f16827a.putLong(obj, j, j10);
    }

    public abstract void f(Object obj, long j, boolean z2);

    public abstract float g(Object obj, long j);

    public abstract boolean h(long j, Object obj);

    public final int i(long j, Object obj) {
        return this.f16827a.getInt(obj, j);
    }

    public final long j(long j, Object obj) {
        return this.f16827a.getLong(obj, j);
    }
}
