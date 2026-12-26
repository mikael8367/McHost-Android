package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gx implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f8436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ot1 f8437c;

    public /* synthetic */ gx(mt1 mt1Var, ot1 ot1Var, int i4) {
        this.f8435a = i4;
        this.f8436b = mt1Var;
        this.f8437c = ot1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8435a) {
            case 0:
                return new oa0(23, (b9.a) this.f8437c.f11405a, (ex) this.f8436b.zzb());
            case 1:
                return new je0((pj) this.f8436b.zzb(), (tp0) this.f8437c.f11405a);
            case 2:
                Context context = (Context) this.f8436b.zzb();
                t20 t20Var = (t20) this.f8437c.f11405a;
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new hj0(context, t20Var, jyVar, 0);
            case 3:
                return new jj0((Context) this.f8436b.zzb(), (t20) this.f8437c.f11405a, 0);
            case 4:
                return new pj0((Context) this.f8436b.zzb(), (v20) this.f8437c.f11405a);
            case 5:
                return new jj0((Context) this.f8436b.zzb(), (y20) this.f8437c.f11405a, 1);
            default:
                return new jj0((Context) this.f8436b.zzb(), (b30) this.f8437c.f11405a, 2);
        }
    }

    public gx(ot1 ot1Var, mt1 mt1Var) {
        this.f8435a = 0;
        this.f8437c = ot1Var;
        this.f8436b = mt1Var;
    }
}
