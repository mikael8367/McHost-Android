package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y50 f6544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mn0 f6545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q30 f6546d;

    public /* synthetic */ bd0(y50 y50Var, mn0 mn0Var, q30 q30Var, int i4) {
        this.f6543a = i4;
        this.f6544b = y50Var;
        this.f6545c = mn0Var;
        this.f6546d = q30Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f6543a) {
            case 0:
                return new ad0((String) this.f6544b.f14767b.f15754d, (db0) this.f6545c.zzb(), this.f6546d.a());
            default:
                return new cd0((String) this.f6544b.f14767b.f15754d, (db0) this.f6545c.zzb(), this.f6546d.a());
        }
    }
}
