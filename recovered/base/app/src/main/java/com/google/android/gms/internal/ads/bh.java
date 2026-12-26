package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class bh implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hg f6566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zd f6569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Method f6570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6572g;

    public bh(hg hgVar, String str, String str2, zd zdVar, int i4, int i10) {
        this.f6566a = hgVar;
        this.f6567b = str;
        this.f6568c = str2;
        this.f6569d = zdVar;
        this.f6571f = i4;
        this.f6572g = i10;
    }

    public abstract void a();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i4;
        try {
            long jNanoTime = System.nanoTime();
            hg hgVar = this.f6566a;
            Method methodD = hgVar.d(this.f6567b, this.f6568c);
            this.f6570e = methodD;
            if (methodD == null) {
                return null;
            }
            a();
            nf nfVar = hgVar.f8645k;
            if (nfVar == null || (i4 = this.f6571f) == Integer.MIN_VALUE) {
                return null;
            }
            nfVar.a(this.f6572g, i4, (System.nanoTime() - jNanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
