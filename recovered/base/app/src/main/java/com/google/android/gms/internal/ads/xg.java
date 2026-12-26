package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14569h;

    public xg(hg hgVar, zd zdVar, int i4) {
        super(hgVar, "+itqyWABhjkXWCrP+LwEc7+wh38E9mu5dWERZiHrTPoJ6fPCVtHVwfYISIenqwzi", "LLeJbxD3ywwWaUj9EY4DZz0z20ls4UWdNUANUE/kGMo=", zdVar, i4, 61);
        this.f14569h = hgVar.f8649o.f6866a;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        long jLongValue = ((Long) this.f6570e.invoke(null, this.f6566a.f8636a, Boolean.valueOf(this.f14569h))).longValue();
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            zdVar.c();
            ((ne) zdVar.f6964b).f0(jLongValue);
        }
    }
}
