package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ij extends u7.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ int f9070z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij(Context context, Looper looper, int i4, w8.b bVar, w8.c cVar) {
        super(context, looper, i4, bVar, cVar);
        this.f9070z = 1;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public int a() {
        switch (this.f9070z) {
            case 2:
                return 254730000;
            default:
                return super.a();
        }
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        switch (this.f9070z) {
            case 0:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
                return iInterfaceQueryLocalInterface instanceof kj ? (kj) iInterfaceQueryLocalInterface : new kj(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService", 0);
            case 1:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
                return iInterfaceQueryLocalInterface2 instanceof kq ? (kq) iInterfaceQueryLocalInterface2 : new kq(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService", 0);
            default:
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                return iInterfaceQueryLocalInterface3 instanceof kv ? (kv) iInterfaceQueryLocalInterface3 : new jv(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService", 0);
        }
    }

    @Override // w8.e
    public v8.d[] h() {
        switch (this.f9070z) {
            case 0:
                return p7.u.f29771c;
            default:
                return super.h();
        }
    }

    @Override // w8.e
    public final String n() {
        switch (this.f9070z) {
            case 0:
                return "com.google.android.gms.ads.internal.cache.ICacheService";
            case 1:
                return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
            default:
                return "com.google.android.gms.ads.internal.request.IAdRequestService";
        }
    }

    @Override // w8.e
    public final String o() {
        switch (this.f9070z) {
            case 0:
                return "com.google.android.gms.ads.service.CACHE";
            case 1:
                return "com.google.android.gms.ads.service.HTTP";
            default:
                return "com.google.android.gms.ads.service.START";
        }
    }

    public boolean v() {
        w8.h0 h0Var = this.f34765w;
        v8.d[] dVarArr = h0Var == null ? null : h0Var.f34786b;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue()) {
            v8.d dVar = p7.u.f29770b;
            int length = dVarArr != null ? dVarArr.length : 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (w8.z.l(dVarArr[i4], dVar)) {
                    if (i4 >= 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ij(Context context, Looper looper, w8.b bVar, w8.c cVar, int i4) {
        this.f9070z = i4;
        switch (i4) {
            case 2:
                int i10 = wv.f14329a;
                Context applicationContext = context.getApplicationContext();
                super(applicationContext != null ? applicationContext : context, looper, 8, bVar, cVar);
                break;
            default:
                int i11 = wv.f14329a;
                Context applicationContext2 = context.getApplicationContext();
                super(applicationContext2 == null ? context : applicationContext2, looper, 123, bVar, cVar);
                break;
        }
    }
}
