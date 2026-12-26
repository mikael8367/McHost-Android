package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i20 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e20 f8883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f8884c;

    public i20(e20 e20Var, mt1 mt1Var) {
        this.f8882a = 2;
        this.f8884c = mt1Var;
        this.f8883b = e20Var;
    }

    public fl0 a() {
        se0 se0Var = (se0) this.f8884c.zzb();
        this.f8883b.a();
        return new fl0(se0Var, 6);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8882a) {
            case 0:
                try {
                    return d9.b.a(this.f8883b.a()).c(0, ((ApplicationInfo) this.f8884c.zzb()).packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            case 1:
                return new a8.p(this.f8883b.a(), (String) this.f8884c.zzb());
            case 2:
                return a();
            default:
                Context contextA = this.f8883b.a();
                xe0 xe0Var = (xe0) this.f8884c.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new h8.q(contextA, xe0Var, jyVar);
        }
    }

    public /* synthetic */ i20(e20 e20Var, mt1 mt1Var, int i4) {
        this.f8882a = i4;
        this.f8883b = e20Var;
        this.f8884c = mt1Var;
    }
}
