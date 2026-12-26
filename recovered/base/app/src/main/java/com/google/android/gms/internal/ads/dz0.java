package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dz0 implements rt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7479b;

    public /* synthetic */ dz0(Object obj, int i4) {
        this.f7478a = i4;
        this.f7479b = obj;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* synthetic */ Object zzb() {
        switch (this.f7478a) {
            case 0:
                return new ps0((ai.a) ((ai.a) this.f7479b).f968a, 3);
            case 1:
                return new tk0((ai.a) ((ai.a) this.f7479b).f968a, 8);
            case 2:
                return new fl0((ai.a) ((ai.a) this.f7479b).f968a, 9);
            case 3:
                return new sq0((ai.a) ((ai.a) this.f7479b).f968a, 5);
            default:
                hx hxVar = (hx) this.f7479b;
                ai.a aVar = (ai.a) hxVar.f8821b;
                hx hxVar2 = (hx) hxVar.f8824e;
                com.google.android.gms.internal.consent_sdk.d dVar = new com.google.android.gms.internal.consent_sdk.d();
                dVar.f15907a = aVar;
                dVar.f15908b = hxVar2;
                return dVar;
        }
    }
}
