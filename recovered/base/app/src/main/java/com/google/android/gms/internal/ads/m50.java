package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zu f10476b;

    public /* synthetic */ m50(zu zuVar, int i4) {
        this.f10475a = i4;
        this.f10476b = zuVar;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10475a) {
            case 0:
                a90 a90Var = (a90) this.f10476b.f15779b;
                return a90Var != null ? new s90(a90Var, ky.f9970h) : new s90(new l50(), ky.f9970h);
            default:
                return (a90) this.f10476b.f15779b;
        }
    }
}
