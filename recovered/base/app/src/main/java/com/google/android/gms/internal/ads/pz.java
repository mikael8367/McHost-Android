package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pz extends ea.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u00 f11793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yz f11794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f11796e;

    public pz(u00 u00Var, yz yzVar, String str, String[] strArr) {
        super(5);
        this.f11793b = u00Var;
        this.f11794c = yzVar;
        this.f11795d = str;
        this.f11796e = strArr;
        u7.k.C.A.f12196a.add(this);
    }

    @Override // ea.l
    public final void v() {
        try {
            this.f11794c.j(this.f11795d, this.f11796e);
        } finally {
            z7.d0.f36977l.post(new g(this, 22));
        }
    }

    @Override // ea.l
    public final ListenableFuture w() {
        return (((Boolean) v7.r.f34166e.f34169c.a(yl.P2)).booleanValue() && (this.f11794c instanceof c00)) ? ky.f9968f.I(new sf(this, 2)) : super.w();
    }
}
