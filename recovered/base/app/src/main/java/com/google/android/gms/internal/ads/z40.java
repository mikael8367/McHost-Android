package com.google.android.gms.internal.ads;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z40 implements b80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a8.a f15550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hq0 f15551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rq0 f15552e;

    public /* synthetic */ z40(Context context, a8.a aVar, hq0 hq0Var, rq0 rq0Var, int i4) {
        this.f15548a = i4;
        this.f15549b = context;
        this.f15550c = aVar;
        this.f15551d = hq0Var;
        this.f15552e = rq0Var;
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        switch (this.f15548a) {
            case 0:
                JSONObject jSONObject = this.f15551d.C;
                u7.k.C.f33320o.d(this.f15549b, this.f15550c.f274a, jSONObject.toString(), this.f15552e.f12493g);
                break;
            default:
                JSONObject jSONObject2 = this.f15551d.C;
                u7.k.C.f33320o.d(this.f15549b, this.f15550c.f274a, jSONObject2.toString(), this.f15552e.f12493g);
                break;
        }
    }
}
