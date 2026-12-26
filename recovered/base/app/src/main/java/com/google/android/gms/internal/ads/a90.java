package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a90 implements r80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6189b;

    @Override // com.google.android.gms.internal.ads.r80
    public final synchronized void h(nq0 nq0Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14909b2)).booleanValue()) {
            try {
                jq0 jq0Var = (jq0) nq0Var.f10971b.f8822c;
                this.f6188a = jq0Var.f9468c;
                this.f6189b = jq0Var.f9469d;
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
    }
}
