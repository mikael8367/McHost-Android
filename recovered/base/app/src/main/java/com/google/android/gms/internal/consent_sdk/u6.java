package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f16118a;

    public u6(Unsafe unsafe) {
        this.f16118a = unsafe;
    }

    public abstract double a(Object obj, long j);

    public abstract float b(Object obj, long j);

    public abstract void c(Object obj, long j, boolean z2);

    public abstract void d(Object obj, long j, byte b10);

    public abstract void e(Object obj, long j, double d10);

    public abstract void f(Object obj, long j, float f10);

    public abstract boolean g(Object obj, long j);
}
