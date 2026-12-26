package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f7327e;

    public dm0(Context context, ra1 ra1Var, rq0 rq0Var, a8.a aVar) {
        this.f7323a = 6;
        this.f7325c = context;
        this.f7326d = ra1Var;
        this.f7324b = rq0Var;
        this.f7327e = aVar;
    }

    public static final int a(int i4, float f10) {
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0;
        }
        return (int) Math.ceil(i4 / f10);
    }

    public static final x2.c b(x2.c cVar, float f10) {
        return f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? x2.c.f35313e : x2.c.b((int) Math.ceil(cVar.f35314a / f10), (int) Math.ceil(cVar.f35315b / f10), (int) Math.ceil(cVar.f35316c / f10), (int) Math.ceil(cVar.f35317d / f10));
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        nm0 nm0Var;
        switch (this.f7323a) {
            case 0:
                yl.a((Context) this.f7325c);
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 7));
            case 1:
                return r41.V(((fn0) this.f7326d).zza(), new pv(this, 3), ky.f9970h);
            case 2:
                om0 om0Var = (om0) this.f7327e;
                ul ulVar = yl.f15286xd;
                v7.r rVar = v7.r.f34166e;
                wl wlVar = rVar.f34169c;
                wl wlVar2 = rVar.f34169c;
                if (((Boolean) wlVar.a(ulVar)).booleanValue() && (nm0Var = om0Var.f11364b) != null) {
                    return r41.f(nm0Var);
                }
                if (tt.n((String) wlVar2.a(yl.f15060k2)) || (!((Boolean) wlVar2.a(ulVar)).booleanValue() && (om0Var.f11363a.get() || !((sf0) this.f7324b).f12818b))) {
                    return r41.f(new nm0(0, new Bundle()));
                }
                om0Var.f11363a.set(true);
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 9));
            case 3:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 15));
            case 4:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 19));
            case 5:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 21));
            case 6:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 23));
            case 7:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 25));
            default:
                return ((jy) ((ra1) this.f7326d)).I(new sf(this, 28));
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f7323a) {
            case 0:
                return 3;
            case 1:
                return 7;
            case 2:
                return 1;
            case 3:
                return 17;
            case 4:
                return 22;
            case 5:
                return 26;
            case 6:
                return 53;
            case 7:
                return 35;
            default:
                return 38;
        }
    }

    public dm0(ra1 ra1Var, ViewGroup viewGroup, Context context, Set set) {
        this.f7323a = 4;
        this.f7326d = ra1Var;
        this.f7324b = set;
        this.f7327e = viewGroup;
        this.f7325c = context;
    }

    public /* synthetic */ dm0(ra1 ra1Var, Object obj, Object obj2, Object obj3, int i4) {
        this.f7323a = i4;
        this.f7326d = ra1Var;
        this.f7325c = obj;
        this.f7324b = obj2;
        this.f7327e = obj3;
    }

    public /* synthetic */ dm0(Object obj, rq0 rq0Var, Object obj2, Object obj3, int i4) {
        this.f7323a = i4;
        this.f7326d = obj;
        this.f7324b = rq0Var;
        this.f7325c = obj2;
        this.f7327e = obj3;
    }
}
