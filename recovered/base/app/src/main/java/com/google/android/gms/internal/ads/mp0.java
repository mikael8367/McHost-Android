package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mp0 implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hx f10669b;

    public /* synthetic */ mp0(hx hxVar, int i4) {
        this.f10668a = i4;
        this.f10669b = hxVar;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final /* synthetic */ Object apply(Object obj) {
        int i4 = this.f10668a;
        hx hxVar = this.f10669b;
        switch (i4) {
            case 0:
                int i10 = z7.z.f37050b;
                a8.m.d("", (oh0) obj);
                z7.z.k("Failed to get a cache key, reverting to legacy flow.");
                np0 np0Var = new np0(null, hxVar.s());
                hxVar.f8824e = np0Var;
                return np0Var;
            default:
                qv qvVar = (qv) obj;
                np0 np0Var2 = new np0(qvVar, new nr0(qvVar.F));
                hxVar.f8824e = np0Var2;
                return np0Var2;
        }
    }
}
