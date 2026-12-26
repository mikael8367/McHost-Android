package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nj0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f10912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ot1 f10914d;

    public /* synthetic */ nj0(mt1 mt1Var, ot1 ot1Var, rt1 rt1Var, int i4) {
        this.f10911a = i4;
        this.f10912b = mt1Var;
        this.f10914d = ot1Var;
        this.f10913c = rt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10911a) {
            case 0:
                return new hj0((Context) this.f10912b.zzb(), (v20) this.f10914d.f11405a, (Executor) this.f10913c.zzb(), 1);
            case 1:
                Context context = (Context) this.f10912b.zzb();
                a8.a aVarA = ((k20) this.f10913c).a();
                y20 y20Var = (y20) this.f10914d.f11405a;
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new pj0(context, aVarA, y20Var, jyVar);
            case 2:
                return new hj0((Context) this.f10912b.zzb(), (o20) this.f10914d.f11405a, (Executor) this.f10913c.zzb(), 2);
            case 3:
                return new pj0((Context) this.f10912b.zzb(), (o20) this.f10914d.f11405a, ((k20) this.f10913c).a());
            case 4:
                return new pk0((Context) this.f10912b.zzb(), (Executor) this.f10913c.zzb(), (b30) this.f10914d.f11405a, 0);
            default:
                return new pk0((Context) this.f10912b.zzb(), (Executor) this.f10913c.zzb(), (b30) this.f10914d.f11405a, 1);
        }
    }

    public /* synthetic */ nj0(mt1 mt1Var, rt1 rt1Var, ot1 ot1Var, int i4) {
        this.f10911a = i4;
        this.f10912b = mt1Var;
        this.f10913c = rt1Var;
        this.f10914d = ot1Var;
    }
}
