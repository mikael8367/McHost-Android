package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ox implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f11423c;

    public /* synthetic */ ox(Object obj, rt1 rt1Var, int i4) {
        this.f11421a = i4;
        this.f11422b = obj;
        this.f11423c = rt1Var;
    }

    public bc0 a() {
        return new bc0(4, new bi0(((e20) ((j30) this.f11422b).f9262b).a()), (ra1) this.f11423c.zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        View view;
        switch (this.f11421a) {
            case 0:
                Context context = (Context) ((ot1) this.f11422b).f11405a;
                gx gxVar = (gx) this.f11423c;
                return new nx(context, new oa0(23, (b9.a) gxVar.f8437c.f11405a, (ex) gxVar.f8436b.zzb()));
            case 1:
                return new com.google.android.gms.common.api.internal.n(((pt1) this.f11422b).zzb(), ((pt1) this.f11423c).zzb());
            case 2:
                return ((hx) this.f11422b).r(((st1) this.f11423c).zzb());
            case 3:
                return new fm0(((fx) this.f11422b).c(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15139oe)).intValue(), (ScheduledExecutorService) this.f11423c.zzb());
            case 4:
                return new fm0(new am0(((td0) this.f11422b).f13210b.a(), 2), ((Integer) v7.r.f34166e.f34169c.a(yl.f15222te)).intValue(), (ScheduledExecutorService) this.f11423c.zzb());
            case 5:
                return new fm0(((fx) this.f11422b).e(), ((Integer) v7.r.f34166e.f34169c.a(yl.f15156pe)).intValue(), (ScheduledExecutorService) this.f11423c.zzb());
            case 6:
                Boolean bool = (Boolean) v7.r.f34166e.f34169c.a(yl.R6);
                bool.booleanValue();
                return true == bool.booleanValue() ? ((x40) this.f11422b).c() : ((mm) this.f11423c).b();
            case 7:
                return new g50((u00) ((a50) this.f11422b).f6142b.f8824e, (Executor) this.f11423c.zzb());
            case 8:
                String str = (String) ((mt1) this.f11423c).zzb();
                aj0 aj0Var = ((d70) this.f11422b).f7177f;
                return aj0Var != null ? aj0Var : new aj0(str);
            case 9:
                ((e20) this.f11423c).a();
                Context context2 = ((d70) this.f11422b).f7172a;
                nn1.c(context2);
                return context2;
            case 10:
                Set setZzb = ((st1) this.f11423c).zzb();
                g90 g90Var = (g90) this.f11422b;
                if (g90Var.f8235p == null) {
                    g90Var.f8235p = new m70(setZzb);
                }
                m70 m70Var = g90Var.f8235p;
                nn1.c(m70Var);
                return m70Var;
            case 11:
                return new da0((ce0) ((rt1) this.f11422b).zzb(), ((y50) this.f11423c).f14767b.t());
            case 12:
                Set setA = ((oa0) this.f11422b).A((s60) ((mt1) this.f11423c).zzb());
                nn1.c(setA);
                return setA;
            case 13:
                return new s90(new y40((u00) ((oa0) this.f11422b).f11259c, 1), (Executor) this.f11423c.zzb());
            case 14:
                hq0 hq0VarA = ((y50) this.f11422b).a();
                JSONObject jSONObject = (JSONObject) ((wa0) this.f11423c).f14148b.f8821b;
                nn1.c(jSONObject);
                return new jb0(hq0VarA, jSONObject);
            case 15:
                return new s90(new od0(((ab0) this.f11422b).f6194b.a()), (Executor) this.f11423c.zzb());
            case 16:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new zq0(16, jyVar, ((fb0) this.f11422b).a(), (qe0) ((mt1) this.f11423c).zzb());
            case 17:
                db0 db0Var = (db0) ((mn0) this.f11422b).zzb();
                ib0 ib0VarA = ((q30) this.f11423c).a();
                zc0 zc0Var = new zc0("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
                synchronized (ib0VarA) {
                    view = ib0VarA.f8995o;
                }
                zc0Var.f15620a = view;
                zc0Var.f15621b = ib0VarA.r();
                zc0Var.f15622c = db0Var;
                zc0Var.f15623d = false;
                zc0Var.f15624e = false;
                if (ib0VarA.h() != null) {
                    ib0VarA.h().S(zc0Var);
                }
                return zc0Var;
            case 18:
                return new pd0((y70) ((mt1) this.f11422b).zzb(), ((y50) this.f11423c).a());
            case 19:
                return new ge0(zq0.n(((d20) this.f11422b).f7117b.a()), (fe0) ((mt1) this.f11423c).zzb());
            case 20:
                return new le0((pj) ((mt1) this.f11422b).zzb(), ((pt1) this.f11423c).zzb());
            case 21:
                return new if0((w20) ((ot1) this.f11422b).f11405a, new wy0((hq) ((hf0) this.f11423c).f8629b.f11405a, 24));
            case 22:
                jy jyVar2 = ky.f9964b;
                nn1.c(jyVar2);
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new hx(jyVar2, jyVar3, new dh0((Context) ((af0) this.f11422b).f6209b.zzb(), jyVar3, 0), mt1.b((x30) this.f11423c), 16);
            case 23:
                Map map = ((qt1) this.f11422b).f10312a;
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new lh0(map, jyVar4, new q80(((j70) this.f11423c).f9311b.zzb()));
            case 24:
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new zq0(17, jyVar5, ((j30) this.f11422b).a(), mt1.b((x30) this.f11423c));
            case 25:
                return a();
            case 26:
                return new ci0(((j50) this.f11422b).b(), ((b20) this.f11423c).zzb());
            case 27:
                return new ei0(((ox) this.f11422b).a(), ((b20) this.f11423c).zzb());
            case 28:
                di0 di0Var = (di0) ((mt1) this.f11422b).zzb();
                ox oxVar = (ox) this.f11423c;
                return new le0(di0Var, new ei0(((ox) oxVar.f11422b).a(), ((b20) oxVar.f11423c).zzb()));
            default:
                nb0 nb0Var = (nb0) this.f11422b;
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                rq0 rq0VarA = nb0Var.f10836b.a();
                return new fm0(new hm0(jyVar6, rq0VarA, 0), ((Integer) v7.r.f34166e.f34169c.a(yl.f15090le)).intValue(), (ScheduledExecutorService) this.f11423c.zzb());
        }
    }
}
