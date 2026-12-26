package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e70 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d70 f7575b;

    public /* synthetic */ e70(d70 d70Var, int i4) {
        this.f7574a = i4;
        this.f7575b = d70Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7574a) {
            case 0:
                return this.f7575b.f7174c;
            case 1:
                return this.f7575b.f7175d;
            default:
                return this.f7575b.a();
        }
    }
}
