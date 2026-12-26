package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q30 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11890b;

    public /* synthetic */ q30(Object obj, int i4) {
        this.f11889a = i4;
        this.f11890b = obj;
    }

    public ib0 a() {
        ib0 ib0Var = (ib0) ((wy0) this.f11890b).f14356b;
        nn1.c(ib0Var);
        return ib0Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Object c71Var;
        int i4 = this.f11889a;
        byte b10 = 0;
        int i10 = 6;
        int i11 = 5;
        int i12 = 8;
        int i13 = 13;
        int i14 = 1;
        Object obj = this.f11890b;
        switch (i4) {
            case 0:
                return new p30(new xl(((e20) ((j30) obj).f9262b).a(), i14), b10);
            case 1:
                return (ViewGroup) ((ry0) obj).f12567b;
            case 2:
                return ((x40) obj).a();
            case 3:
                fx fxVar = (fx) obj;
                return new s90(new e50((u00) ((a50) fxVar.f8115b).f6142b.f8824e, (se0) fxVar.f8116c.zzb(), ((y50) fxVar.f8117d).a()), ky.f9963a);
            case 4:
                ox oxVar = (ox) obj;
                g50 g50Var = new g50((u00) ((a50) oxVar.f11422b).f6142b.f8824e, (Executor) oxVar.f11423c.zzb());
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15271we)).booleanValue()) {
                    s90 s90Var = new s90(g50Var, ky.f9963a);
                    int i15 = b71.f6498c;
                    c71Var = new c71(s90Var);
                } else {
                    int i16 = b71.f6498c;
                    c71Var = x71.F;
                }
                nn1.c(c71Var);
                return c71Var;
            case 5:
                return ((p60) obj).a();
            case 6:
                d50 d50Var = (d50) obj;
                return new o50(new ix(((e20) d50Var.f7146b).a(), ((g70) d50Var.f7147c).a().f12493g));
            case 7:
                return new r50(((pt1) obj).zzb());
            case 8:
                return new u60(((y50) obj).b());
            case 9:
                return (oa0) obj;
            case 10:
                mb0 mb0Var = (mb0) ((qa0) obj).f11967a.f11258b;
                nn1.c(mb0Var);
                Set setSingleton = mb0Var.f10539d != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
                nn1.c(setSingleton);
                return setSingleton;
            case 11:
                jb0 jb0Var = (jb0) ((xa0) obj).f14504b.zzb();
                nn1.c(jb0Var);
                JSONObject jSONObject = jb0Var.f9343b;
                if (jSONObject != null) {
                    return jSONObject;
                }
                try {
                    return new JSONObject(jb0Var.f9773a.f8776z);
                } catch (JSONException unused) {
                    return null;
                }
            case 12:
                za0 za0Var = new za0(((ab0) obj).f6194b.a());
                gb0 gb0Var = new gb0();
                gb0Var.f8243a = za0Var;
                return gb0Var;
            case 13:
                ib0 ib0Var = (ib0) ((wy0) obj).f14356b;
                nn1.c(ib0Var);
                return ib0Var;
            case 14:
                return new v30((u00) ((nt1) obj).zzb(), 1);
            case 15:
                return new s90(new v30((u00) ((nt1) ((q30) obj).f11890b).zzb(), 1), ky.f9968f);
            case 16:
                x10 x10Var = (x10) obj;
                w3.g gVar = (w3.g) x10Var.f14383b.zzb();
                ExecutorService executorService = ky.f9969g;
                nn1.c(executorService);
                return new ce0(new py0(gVar, new fl0(executorService, 8), (de0) x10Var.f14384c.zzb(), new ap0(i13, b10)));
            case 17:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                ox oxVar2 = (ox) obj;
                Set setSingleton2 = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15183r6)).booleanValue() ? Collections.singleton(new s90(new le0((pj) ((mt1) oxVar2.f11422b).zzb(), ((pt1) oxVar2.f11423c).zzb()), jyVar)) : Collections.EMPTY_SET;
                nn1.c(setSingleton2);
                return setSingleton2;
            case 18:
                d50 d50Var2 = (d50) obj;
                kh0 kh0Var = new kh0(((e20) d50Var2.f7146b).a(), (kx) d50Var2.f7147c.zzb());
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new s90(kh0Var, jyVar2);
            case 19:
                ox oxVar3 = (ox) obj;
                di0 di0Var = (di0) ((mt1) oxVar3.f11422b).zzb();
                ox oxVar4 = (ox) oxVar3.f11423c;
                le0 le0Var = new le0(di0Var, new ei0(((ox) oxVar4.f11422b).a(), ((b20) oxVar4.f11423c).zzb()));
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                return new s90(le0Var, jyVar3);
            case 20:
                return new am0(((e70) obj).f7575b.f7174c, 5);
            case 21:
                nn1.c(ky.f9963a);
                nn1.c(((qv) ((wo0) obj).f14269b.f296c).f12174d);
                return new uo0();
            case 22:
                final Context context = ((c20) obj).f6763b.f6100b;
                nn1.c(context);
                ExecutorService executorService2 = ky.f9969g;
                nn1.c(executorService2);
                return w3.h.c(zx0.f15826a, null, null, ug.e0.b(new ug.b1(executorService2)), new kg.a() { // from class: com.google.android.gms.internal.ads.ay0
                    @Override // kg.a
                    public final /* synthetic */ Object invoke() {
                        return cf.c1.d(context, "ad_quality_data.pb");
                    }
                }, 6);
            case 23:
                i01 i01Var = (i01) ((mt1) new hx((ai.a) ((ps0) ((dz0) obj).zzb()).f11737b).f8823d).zzb();
                nn1.c(i01Var);
                return i01Var;
            case 24:
                ai.a aVar = (ai.a) ((tk0) ((dz0) obj).zzb()).f13270b;
                ot1 ot1Var = (ot1) aVar.f969b;
                ot1 ot1Var2 = (ot1) aVar.f971d;
                mt1 mt1VarA = mt1.a(new lk0(ot1Var, ot1Var2, (mt1) aVar.f975h, 7));
                mt1 mt1VarA2 = mt1.a(new k40(ot1Var, mt1VarA, i13));
                mt1 mt1Var = (mt1) aVar.f976i;
                mt1 mt1Var2 = (mt1) aVar.f970c;
                ot1 ot1Var3 = (ot1) aVar.f972e;
                mt1 mt1VarA3 = mt1.a(new ya0(mt1VarA2, mt1Var, mt1Var2, ot1Var3, 1));
                mt1 mt1VarA4 = mt1.a(new om(mt1.a(new om(ot1Var, mt1VarA2, mt1Var)), ot1Var2, mt1Var, 3));
                mt1 mt1VarA5 = mt1.a(new mn0((mt1) aVar.f980n, 14));
                mt1 mt1VarA6 = mt1.a(r41.L);
                i01 i01Var2 = (i01) mt1.a(new mm(mt1.a(new a21(mt1VarA3, mt1.a(new p60(ot1Var, mt1VarA2, mt1VarA4, mt1Var, ot1Var2, mt1.a(new pz0(mt1VarA5, mt1VarA6, mt1Var, 1)), mt1VarA)), mt1VarA4, mt1Var, (mt1) aVar.f973f, ot1Var3, 0)), mt1.a(new a21(mt1.a(new o40(ot1Var, mt1.a(new lk0(ot1Var, ot1Var3, (mt1) aVar.f977k, i10)), mt1VarA, ot1Var3, mt1VarA6)), mt1VarA4, mt1VarA3, mt1Var, ot1Var2, ot1Var3, 1)), mt1VarA4, ot1Var3, 18)).zzb();
                nn1.c(i01Var2);
                return i01Var2;
            case 25:
                ai.a aVar2 = (ai.a) ((fl0) ((dz0) obj).zzb()).f8039b;
                mt1 mt1Var3 = (mt1) aVar2.f970c;
                mt1 mt1Var4 = (mt1) aVar2.f976i;
                ot1 ot1Var4 = (ot1) aVar2.f972e;
                mt1 mt1VarA7 = mt1.a(new lk0(mt1Var3, mt1Var4, ot1Var4, i12));
                mt1 mt1VarA8 = mt1.a(bp1.G);
                ot1 ot1Var5 = (ot1) aVar2.f969b;
                ot1 ot1Var6 = (ot1) aVar2.f971d;
                mt1 mt1VarA9 = mt1.a(new x30(ot1Var5, ot1Var6, ot1Var4, (mt1) aVar2.f974g, mt1Var4, mt1VarA8));
                mt1 mt1Var5 = (mt1) aVar2.f980n;
                mt1 mt1VarA10 = mt1.a(new mn0(mt1Var5, 15));
                mt1 mt1Var6 = (mt1) aVar2.f981o;
                mt1 mt1VarA11 = mt1.a(new o40(mt1.a(new om(mt1VarA10, mt1Var6, mt1Var4, 4)), mt1.a(new om(mt1.a(new mn0(mt1Var5, 16)), mt1Var6, mt1Var4, i11)), mt1.a(new om(mt1.a(new mn0(mt1Var5, 17)), mt1Var6, mt1Var4, i10)), ot1Var6, mt1Var4));
                i01 i01Var3 = (i01) mt1.a(new mm(mt1.a(new a21(mt1VarA7, mt1VarA9, mt1VarA11, mt1Var4, (mt1) aVar2.f973f, ot1Var4, 0)), mt1.a(new p60((mt1) aVar2.f975h, mt1VarA7, mt1VarA11, (mt1) aVar2.f977k, mt1Var4, ot1Var4, ot1Var6)), mt1VarA11, ot1Var4, 18)).zzb();
                nn1.c(i01Var3);
                return i01Var3;
            default:
                ai.a aVar3 = (ai.a) ((sq0) ((dz0) obj).zzb()).f12909b;
                mt1 mt1Var7 = (mt1) aVar3.f976i;
                mt1 mt1VarA12 = mt1.a(new mn0(mt1Var7, 18));
                mt1 mt1VarA13 = mt1.a(hf1.J);
                ot1 ot1Var7 = (ot1) aVar3.f971d;
                mt1 mt1VarA14 = mt1.a(new d50(ot1Var7, mt1Var7, i13));
                mt1 mt1Var8 = (mt1) aVar3.f973f;
                ot1 ot1Var8 = (ot1) aVar3.f972e;
                i01 i01Var4 = (i01) mt1.a(new mm(mt1.a(new a21(mt1VarA12, mt1VarA13, mt1VarA14, mt1Var7, mt1Var8, ot1Var8, 0)), mt1.a(new p60((mt1) aVar3.f975h, mt1VarA12, mt1VarA14, (mt1) aVar3.f977k, mt1Var7, ot1Var8, ot1Var7)), mt1VarA14, ot1Var8, 18)).zzb();
                nn1.c(i01Var4);
                return i01Var4;
        }
    }
}
