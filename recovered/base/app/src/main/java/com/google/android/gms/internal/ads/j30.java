package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j30 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f9262b;

    public /* synthetic */ j30(rt1 rt1Var, int i4) {
        this.f9261a = i4;
        this.f9262b = rt1Var;
    }

    public jh0 a() {
        Context contextA = ((e20) this.f9262b).a();
        jh0 jh0Var = new jh0();
        jh0Var.D = 1;
        jh0Var.f8661f = new ij(contextA, u7.k.C.f33325t.n(), jh0Var, jh0Var, 2);
        return jh0Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f9261a) {
            case 0:
                return new z7.r(((e20) this.f9262b).a());
            case 1:
                return new m30(((b20) this.f9262b).zzb(), 0);
            case 2:
                return new m30(((b20) this.f9262b).zzb(), 1);
            case 3:
                return new n30((gg0) this.f9262b.zzb(), 0);
            case 4:
                return new r30((gg0) this.f9262b.zzb(), 0);
            case 5:
                return new t30(((e20) this.f9262b).a());
            case 6:
                return new m30(((b20) this.f9262b).zzb(), 2);
            case 7:
                return new r30((g8.d) this.f9262b.zzb(), 1);
            case 8:
                return new p30((gq0) this.f9262b.zzb(), 1);
            case 9:
                hx hxVarM = hx.m(((h30) this.f9262b).f8521a.a());
                return new r30(new oa0(23, (b9.a) hxVarM.f8821b, (ex) ((mt1) hxVarM.f8823d).zzb()), 2);
            case 10:
                return new m30(((b20) this.f9262b).zzb(), 3);
            case 11:
                return new n30((gg0) this.f9262b.zzb(), 1);
            case 12:
                return new es(((xr) this.f9262b.zzb()).f14629a);
            case 13:
                return new s90(new y40((o80) ((n50) this.f9262b).f10780a.f15778a, 0), ky.f9970h);
            case 14:
                return new s90((vg0) this.f9262b.zzb(), ky.f9970h);
            case 15:
                return new s90((k60) this.f9262b.zzb(), ky.f9970h);
            case 16:
                return new s90((k60) this.f9262b.zzb(), ky.f9970h);
            case 17:
                return ((v40) this.f9262b).zzb();
            case 18:
                a8.a aVarA = ((k20) this.f9262b).a();
                z7.d0 d0Var = u7.k.C.f33309c;
                return new ci(UUID.randomUUID().toString(), aVarA, "native", new JSONObject(), true);
            case 19:
                String packageName = ((e20) this.f9262b).a().getPackageName();
                nn1.c(packageName);
                return packageName;
            case 20:
                Context contextA = ((e20) this.f9262b).a();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new dh0(contextA, jyVar, 1);
            case 21:
                return a();
            case 22:
                return new dl0(((m20) this.f9262b).zzb(), 27);
            case 23:
                return new bi0(((e20) this.f9262b).a());
            case 24:
                return new ui0(((e20) this.f9262b).a());
            case 25:
                return new xl(((e20) this.f9262b).a(), 1);
            case 26:
                return new hl0((ge0) this.f9262b.zzb());
            case 27:
                return new rl0((se0) this.f9262b.zzb());
            case 28:
                return new am0((Set) this.f9262b.zzb(), 1);
            default:
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new pm0(jyVar2, ((e20) this.f9262b).a(), 0);
        }
    }
}
