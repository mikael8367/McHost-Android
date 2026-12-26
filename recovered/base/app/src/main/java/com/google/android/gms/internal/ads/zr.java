package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zr implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f15759e;

    public zr(qr qrVar, String str, wr wrVar, vr vrVar) {
        this.f15755a = 0;
        this.f15759e = qrVar;
        this.f15756b = str;
        this.f15758d = wrVar;
        this.f15757c = vrVar;
    }

    public ListenableFuture a(Object obj) {
        my myVar = new my();
        or orVarB = ((qr) this.f15759e).b();
        z7.z.k("callJs > getEngine: Promise created");
        orVarB.p(new hx(8, this, orVarB, obj, myVar, false), new zu(this, myVar, orVarB));
        return myVar;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) throws d10 {
        ListenableFuture listenableFutureZ;
        na1 na1VarF;
        switch (this.f15755a) {
            case 0:
                return a(obj);
            case 1:
                w30 w30Var = (w30) this.f15757c;
                Uri.Builder builder = (Uri.Builder) this.f15758d;
                String str = (String) this.f15756b;
                InputEvent inputEvent = (InputEvent) this.f15759e;
                if (((Integer) obj).intValue() != 1) {
                    builder.appendQueryParameter((String) v7.r.f34166e.f34169c.a(yl.Wb), "10");
                    return r41.f(builder.toString());
                }
                Uri.Builder builderBuildUpon = builder.build().buildUpon();
                ul ulVar = yl.Xb;
                wl wlVar = v7.r.f34166e.f34169c;
                builderBuildUpon.appendQueryParameter((String) wlVar.a(ulVar), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                builderBuildUpon.appendQueryParameter((String) wlVar.a(yl.Wb), "12");
                if (str.contains((CharSequence) wlVar.a(yl.Yb))) {
                    builderBuildUpon.authority((String) wlVar.a(yl.Zb));
                }
                ui0 ui0Var = w30Var.f14052c;
                Uri uriBuild = builderBuildUpon.build();
                ui0Var.getClass();
                try {
                    v4.a aVar = ui0Var.f13594a;
                    Objects.requireNonNull(aVar);
                    listenableFutureZ = aVar.d(uriBuild, inputEvent);
                    break;
                } catch (Exception e10) {
                    listenableFutureZ = r41.z(e10);
                }
                return r41.T(ga1.s(listenableFutureZ), new mq(builder, 2), w30Var.f14055f);
            case 2:
                rc0 rc0Var = (rc0) this.f15757c;
                String str2 = (String) this.f15756b;
                bx bxVar = (bx) this.f15758d;
                u7.a aVar2 = (u7.a) this.f15759e;
                rc0Var.getClass();
                mr mrVar = u7.k.C.f33310d;
                u00 u00VarE = mr.e(rc0Var.f12375a, new y0(0, 0, 0), "native-omid", false, false, rc0Var.f12377c, null, rc0Var.f12378d, null, rc0Var.f12379e, rc0Var.f12380f, null, null, rc0Var.f12389p, rc0Var.f12390q, rc0Var.f12386m);
                lj ljVar = new lj(u00VarE);
                u00VarE.P().C = new wy0(ljVar, 22);
                u00VarE.loadData(Base64.encodeToString(str2.getBytes(), 1), "text/html", "base64");
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Jf)).booleanValue()) {
                    if (bxVar != null) {
                        u00VarE.P().U = bxVar;
                    }
                    u00VarE.P().S = aVar2;
                }
                return ljVar;
            case 3:
                zq0 zq0Var = (zq0) this.f15757c;
                return r41.T(((qh0) this.f15758d).b((qv) this.f15759e), (y91) this.f15756b, (ra1) zq0Var.f15752b);
            case 4:
                nk0 nk0Var = (nk0) this.f15757c;
                hq0 hq0Var = (hq0) this.f15758d;
                nq0 nq0Var = (nq0) this.f15759e;
                vi0 vi0Var = (vi0) this.f15756b;
                ms0 ms0VarC = ms0.c(nk0Var.j, 12);
                ms0VarC.i(hq0Var.E);
                ms0VarC.zza();
                ListenableFuture listenableFutureR = r41.R(vi0Var.a(nq0Var, hq0Var), hq0Var.R, TimeUnit.MILLISECONDS, nk0Var.f10920f);
                nk0Var.f10922h.b(nq0Var, hq0Var, listenableFutureR, nk0Var.f10917c);
                yv0.N(listenableFutureR, nk0Var.f10924k, ms0VarC, false);
                return listenableFutureR;
            case 5:
                iv0 iv0Var = (iv0) this.f15757c;
                tk0 tk0Var = (tk0) this.f15758d;
                zq0 zq0Var2 = (zq0) this.f15759e;
                ip0 ip0Var = (ip0) this.f15756b;
                kr0 kr0Var = (kr0) obj;
                synchronized (iv0Var) {
                    try {
                        iv0Var.f9184b = true;
                        kr0Var.f9908a = (c70) ((vf) tk0Var.f13270b).f13881b;
                        if (iv0Var.f9183a) {
                            na1VarF = r41.f(new qr0(kr0Var, ip0Var));
                        } else {
                            zq0Var2.r(ip0Var.f9126g, kr0Var);
                            na1VarF = na1.f10830b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return na1VarF;
            case 6:
                return ((i01) ((zy0) this.f15757c).f15854b.f10412f.get()).a((Context) this.f15758d, (View) this.f15759e, (Activity) this.f15756b);
            default:
                return ((i01) ((zy0) this.f15757c).f15854b.f10412f.get()).d((Context) this.f15758d, (String) this.f15756b, (View) this.f15759e);
        }
    }

    public /* synthetic */ zr(rc0 rc0Var, String str, zw zwVar, u7.a aVar) {
        this.f15755a = 2;
        this.f15757c = rc0Var;
        this.f15756b = str;
        this.f15758d = zwVar;
        this.f15759e = aVar;
    }

    public /* synthetic */ zr(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f15755a = i4;
        this.f15757c = obj;
        this.f15758d = obj2;
        this.f15759e = obj3;
        this.f15756b = obj4;
    }

    public /* synthetic */ zr(Object obj, Object obj2, String str, Object obj3, int i4) {
        this.f15755a = i4;
        this.f15757c = obj;
        this.f15758d = obj2;
        this.f15756b = str;
        this.f15759e = obj3;
    }
}
