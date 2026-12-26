package com.google.android.gms.internal.ads;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xs implements c8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14637d;

    public xs(HashSet hashSet, boolean z2, int i4, boolean z8) {
        this.f14637d = hashSet;
        this.f14635b = z2;
        this.f14634a = i4;
        this.f14636c = z8;
    }

    @Override // c8.f
    public int a() {
        return this.f14634a;
    }

    @Override // c8.f
    public boolean b() {
        return this.f14636c;
    }

    @Override // c8.f
    public boolean c() {
        return this.f14635b;
    }

    @Override // c8.f
    public Set d() {
        return (Set) this.f14637d;
    }

    public void e(String str) {
        ((x9.t0) this.f14637d).H(this.f14634a, this.f14635b, this.f14636c, str, null, null, null);
    }

    public void f(Object obj, String str) {
        ((x9.t0) this.f14637d).H(this.f14634a, this.f14635b, this.f14636c, str, obj, null, null);
    }

    public void g(String str, Object obj, Object obj2) {
        ((x9.t0) this.f14637d).H(this.f14634a, this.f14635b, this.f14636c, str, obj, obj2, null);
    }

    public void h(String str, Object obj, Object obj2, Object obj3) {
        ((x9.t0) this.f14637d).H(this.f14634a, this.f14635b, this.f14636c, str, obj, obj2, obj3);
    }

    public xs(x9.t0 t0Var, int i4, boolean z2, boolean z8) {
        this.f14637d = t0Var;
        this.f14634a = i4;
        this.f14635b = z2;
        this.f14636c = z8;
    }
}
