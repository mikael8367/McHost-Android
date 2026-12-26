package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fx implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f8115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f8116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f8117d;

    public /* synthetic */ fx(rt1 rt1Var, rt1 rt1Var2, rt1 rt1Var3, int i4) {
        this.f8114a = i4;
        this.f8115b = rt1Var;
        this.f8116c = rt1Var2;
        this.f8117d = rt1Var3;
    }

    public n8 a() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f8115b.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        jy jyVar2 = ky.f9964b;
        nn1.c(jyVar2);
        Context contextA = ((e20) ((j30) this.f8116c).f9262b).a();
        nn1.c(jyVar);
        return new n8(scheduledExecutorService, jyVar, jyVar2, new dh0(contextA, jyVar, 1), mt1.b((x30) this.f8117d), 3);
    }

    public hx b() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        rc0 rc0VarA = ((fb0) this.f8115b).a();
        ox oxVar = (ox) this.f8116c;
        nn1.c(jyVar);
        return new hx(jyVar, rc0VarA, new zq0(16, jyVar, ((fb0) oxVar.f11422b).a(), (qe0) ((mt1) oxVar.f11423c).zzb()), (qe0) ((mt1) this.f8117d).zzb(), 13);
    }

    public dm0 c() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(jyVar, ((e20) this.f8115b).a(), ((g70) this.f8116c).a(), (ViewGroup) ((ry0) ((q30) this.f8117d).f11890b).f12567b, 0);
    }

    public jm0 d() {
        nn1.c(((qv) ((wo0) this.f8115b).f14269b.f296c).f12174d);
        ey eyVar = (ey) this.f8116c.zzb();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f8117d.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new jm0(eyVar, scheduledExecutorService, jyVar);
    }

    public dm0 e() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(jyVar, (ViewGroup) ((ry0) ((q30) this.f8115b).f11890b).f12567b, (Context) ((mt1) this.f8116c).zzb(), ((st1) this.f8117d).zzb());
    }

    public dm0 f() {
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        return new dm0(jyVar, ((e20) this.f8115b).a(), (tg0) ((mt1) this.f8116c).zzb(), (String) ((mt1) this.f8117d).zzb(), 8);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Set setSingleton;
        switch (this.f8114a) {
            case 0:
                z7.b0 b0Var = (z7.b0) ((ot1) this.f8116c).f11405a;
                return new ex(b0Var);
            case 1:
                a8.a aVarA = ((k20) this.f8115b).a();
                JSONObject jSONObject = (JSONObject) ((mt1) this.f8116c).zzb();
                String str = (String) ((nt1) this.f8117d).zzb();
                boolean zEquals = "native".equals(str);
                z7.d0 d0Var = u7.k.C.f33309c;
                return new ci(UUID.randomUUID().toString(), aVarA, str, jSONObject, zEquals);
            case 2:
                return new e50((u00) ((a50) this.f8115b).f6142b.f8824e, (se0) this.f8116c.zzb(), ((y50) this.f8117d).a());
            case 3:
                Context context = (Context) this.f8115b.zzb();
                a8.a aVarA2 = ((k20) this.f8116c).a();
                hq0 hq0VarA = ((y50) this.f8117d).a();
                ax axVar = hq0VarA.A;
                if (axVar == null) {
                    return null;
                }
                lq0 lq0Var = hq0VarA.f8762s;
                return new zw(context, aVarA2, axVar, lq0Var != null ? lq0Var.f10302b : null);
            case 4:
                p70 p70Var = new p70(((j70) this.f8115b).f9311b.zzb());
                Set setZzb = ((st1) this.f8116c).zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new q70(p70Var, setZzb, jyVar, (ScheduledExecutorService) this.f8117d.zzb());
            case 5:
                return new j80(((st1) this.f8115b).zzb(), ((y50) this.f8116c).a(), ((y50) this.f8117d).b());
            case 6:
                return new t90((Context) this.f8115b.zzb(), ((st1) this.f8116c).zzb(), ((y50) this.f8117d).a());
            case 7:
                ib0 ib0VarA = ((q30) this.f8115b).a();
                jb0 jb0Var = (jb0) ((xa0) this.f8116c).f14504b.zzb();
                nn1.c(jb0Var);
                Executor executor = (Executor) this.f8117d.zzb();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new fc0(ib0VarA, jb0Var, executor, jyVar2);
            case 8:
                return b();
            case 9:
                int i4 = ((g70) this.f8117d).a().f12501p.f12355b;
                if (i4 != 0) {
                    return i4 + (-1) != 0 ? ((mm) this.f8116c).b() : ((mm) this.f8115b).b();
                }
                throw null;
            case 10:
                String str2 = ((qv) ((wo0) this.f8115b).f14269b.f296c).D;
                nn1.c(str2);
                Context contextA = ((e20) this.f8116c).a();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                Map mapZzb = ((pt1) this.f8117d).zzb();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15183r6)).booleanValue()) {
                    pj pjVar = new pj(new b1.p(contextA, 4));
                    synchronized (pjVar) {
                        if (pjVar.f11665c) {
                            try {
                                ll llVar = pjVar.f11664b;
                                llVar.c();
                                ((ml) llVar.f6964b).A(str2);
                            } catch (NullPointerException e10) {
                                u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e10);
                            }
                        }
                        break;
                    }
                    setSingleton = Collections.singleton(new s90(new le0(pjVar, mapZzb), jyVar3));
                } else {
                    setSingleton = Collections.EMPTY_SET;
                }
                nn1.c(setSingleton);
                return setSingleton;
            case 11:
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new xe0(jyVar4, (a8.p) this.f8115b.zzb(), ((i8.a) this.f8116c).zzb(), new a8.h(3), ((e20) this.f8117d).a());
            case 12:
                Context contextA2 = ((e20) this.f8115b).a();
                WeakReference weakReference = ((c20) this.f8116c).f6763b.f6102d;
                nn1.c(weakReference);
                ig0 ig0Var = (ig0) ((mt1) this.f8117d).zzb();
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new og0(contextA2, weakReference, ig0Var, jyVar5);
            case 13:
                return a();
            case 14:
                return c();
            case 15:
                d20 d20Var = (d20) this.f8115b;
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                pm0 pm0Var = new pm0(jyVar6, d20Var.f7117b.a(), 2);
                b9.a aVar = (b9.a) ((mt1) this.f8116c).zzb();
                nn1.c(jyVar6);
                return new fn0(pm0Var, ((Long) um.f13627c.o()).longValue(), aVar, jyVar6, (se0) ((mt1) this.f8117d).zzb());
            case 16:
                Context contextA3 = ((d20) this.f8115b).f7117b.a();
                jy jyVar7 = ky.f9963a;
                nn1.c(jyVar7);
                pm0 pm0Var2 = new pm0(contextA3, jyVar7, 6);
                b9.a aVar2 = (b9.a) ((mt1) this.f8116c).zzb();
                nn1.c(jyVar7);
                return new fn0(pm0Var2, 2147483647L, aVar2, jyVar7, (se0) ((mt1) this.f8117d).zzb());
            case 17:
                dm0 dm0VarF = ((fx) this.f8115b).f();
                b9.a aVar3 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar8 = ky.f9963a;
                nn1.c(jyVar8);
                return new fn0(dm0VarF, ((Long) um.f13628d.o()).longValue(), aVar3, jyVar8, (se0) ((mt1) this.f8117d).zzb());
            case 18:
                am0 am0Var = new am0(((e20) ((cm0) this.f8115b).f6919a).a(), 0);
                b9.a aVar4 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar9 = ky.f9963a;
                nn1.c(jyVar9);
                return new fn0(am0Var, 2147483647L, aVar4, jyVar9, (se0) ((mt1) this.f8117d).zzb());
            case 19:
                rm0 rm0VarZzb = ((sm0) this.f8115b).zzb();
                b9.a aVar5 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar10 = ky.f9963a;
                nn1.c(jyVar10);
                return new fn0(rm0VarZzb, ((Long) um.f13625a.o()).longValue(), aVar5, jyVar10, (se0) ((mt1) this.f8117d).zzb());
            case 20:
                rm0 rm0VarZzb2 = ((ym0) this.f8115b).zzb();
                b9.a aVar6 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar11 = ky.f9963a;
                nn1.c(jyVar11);
                return new fn0(rm0VarZzb2, 2147483647L, aVar6, jyVar11, (se0) ((mt1) this.f8117d).zzb());
            case 21:
                pm0 pm0VarZzb = ((an0) this.f8115b).zzb();
                b9.a aVar7 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar12 = ky.f9963a;
                nn1.c(jyVar12);
                return new fn0(pm0VarZzb, ((Long) um.f13626b.o()).longValue(), aVar7, jyVar12, (se0) ((mt1) this.f8117d).zzb());
            case 22:
                rm0 rm0VarZzb3 = ((qn0) this.f8115b).zzb();
                b9.a aVar8 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar13 = ky.f9963a;
                nn1.c(jyVar13);
                return new fn0(rm0VarZzb3, ((Long) um.f13629e.o()).longValue(), aVar8, jyVar13, (se0) ((mt1) this.f8117d).zzb());
            case 23:
                jm0 jm0VarZzb = ((xn0) this.f8115b).zzb();
                b9.a aVar9 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar14 = ky.f9963a;
                nn1.c(jyVar14);
                return new fn0(jm0VarZzb, 2147483647L, aVar9, jyVar14, (se0) ((mt1) this.f8117d).zzb());
            case 24:
                dm0 dm0VarZzb = ((eo0) this.f8115b).zzb();
                b9.a aVar10 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar15 = ky.f9963a;
                nn1.c(jyVar15);
                return new fn0(dm0VarZzb, ((Long) um.f13631g.o()).longValue(), aVar10, jyVar15, (se0) ((mt1) this.f8117d).zzb());
            case 25:
                pm0 pm0VarZzb2 = ((mo0) this.f8115b).zzb();
                b9.a aVar11 = (b9.a) ((mt1) this.f8116c).zzb();
                jy jyVar16 = ky.f9963a;
                nn1.c(jyVar16);
                return new fn0(pm0VarZzb2, ((Long) um.f13632h.o()).longValue(), aVar11, jyVar16, (se0) ((mt1) this.f8117d).zzb());
            case 26:
                return e();
            case 27:
                return f();
            case 28:
                return d();
            default:
                return new fq0((cq0) ((mt1) this.f8115b).zzb(), (yp0) ((mt1) this.f8116c).zzb(), (oq0) ((mt1) this.f8117d).zzb());
        }
    }
}
