package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d20 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e20 f7117b;

    public /* synthetic */ d20(e20 e20Var, int i4) {
        this.f7116a = i4;
        this.f7117b = e20Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7116a) {
            case 0:
                ApplicationInfo applicationInfo = this.f7117b.a().getApplicationInfo();
                nn1.c(applicationInfo);
                return applicationInfo;
            case 1:
                Context contextA = this.f7117b.a();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15105md)).booleanValue()) {
                    return a8.f.j(contextA);
                }
                return null;
            case 2:
                return new pw0(this.f7117b.a(), u7.k.C.f33325t.n());
            case 3:
                return zq0.n(this.f7117b.a());
            case 4:
                return new wf0(this.f7117b.a());
            case 5:
                return new qg0(this.f7117b.a());
            case 6:
                return new rg0(this.f7117b.a());
            case 7:
                Context contextA2 = this.f7117b.a();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new ji0(contextA2, jyVar);
            case 8:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new pm0(jyVar2, this.f7117b.a(), 2);
            case 9:
                Context contextA3 = this.f7117b.a();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new pm0(contextA3, jyVar3, 6);
            default:
                return new so0(this.f7117b.a());
        }
    }
}
