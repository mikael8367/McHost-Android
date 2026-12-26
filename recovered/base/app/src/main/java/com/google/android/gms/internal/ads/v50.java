package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v50 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13801d;

    public /* synthetic */ v50(int i4, Object obj, Object obj2, Object obj3) {
        this.f13798a = i4;
        this.f13799b = obj;
        this.f13800c = obj2;
        this.f13801d = obj3;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        qe0 qe0Var;
        switch (this.f13798a) {
            case 0:
                x50 x50Var = (x50) this.f13799b;
                n8 n8Var = (n8) this.f13800c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f13801d;
                q50 q50Var = (q50) obj;
                x50Var.getClass();
                if (q50Var != null) {
                    n8Var.mo41zzb(q50Var);
                }
                return r41.R(listenableFuture, ((Long) pn.f11713a.o()).longValue(), TimeUnit.MILLISECONDS, x50Var.f14444b);
            case 1:
                xc0 xc0Var = (xc0) this.f13799b;
                u7.a aVar = (u7.a) this.f13800c;
                bx bxVar = (bx) this.f13801d;
                u00 u00VarA = xc0Var.f14511c.a(v7.e3.e(), null, null);
                lj ljVar = new lj(u00VarA);
                xc0Var.a(u00VarA, aVar, bxVar);
                u00VarA.P().D = new dl0(ljVar, 22);
                u00VarA.loadUrl((String) v7.r.f34166e.f34169c.a(yl.U4));
                return ljVar;
            case 2:
                kd0 kd0Var = (kd0) this.f13799b;
                String str = (String) this.f13800c;
                JSONObject jSONObject = (JSONObject) this.f13801d;
                u00 u00Var = (u00) obj;
                qp qpVar = kd0Var.f9790h;
                qpVar.getClass();
                my myVar = new my();
                z7.d0 d0Var = u7.k.C.f33309c;
                String string = UUID.randomUUID().toString();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Gc)).booleanValue()) {
                    qpVar.a(string, new cq(qpVar, new WeakReference(myVar), str));
                } else {
                    qpVar.a(string, new dq(qpVar, myVar));
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", string);
                    jSONObject2.put("args", jSONObject);
                    u00Var.b(str, jSONObject2);
                    break;
                } catch (Exception e10) {
                    boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.Hc)).booleanValue();
                    if (zBooleanValue) {
                        synchronized (qpVar.f12122b) {
                            ((HashMap) qpVar.f12123c).remove(string);
                        }
                    }
                    String str2 = true != zBooleanValue ? "rl_exception" : "rl_exception_cleanup";
                    se0 se0Var = u7.k.C.f33314h.f7772i;
                    if (se0Var != null) {
                        bc0 bc0VarA = se0Var.a();
                        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, str2);
                        bc0VarA.v("fn", str);
                        bc0VarA.y();
                    }
                    myVar.c(e10);
                }
                return myVar;
            case 3:
                dj0 dj0Var = (dj0) this.f13799b;
                hq0 hq0Var = (hq0) this.f13800c;
                nq0 nq0Var = (nq0) this.f13801d;
                qe0 qe0Var2 = dj0Var.f7303i;
                ul ulVar = yl.Y2;
                wl wlVar = v7.r.f34166e.f34169c;
                if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var2, "rendering-webview-creation-start");
                }
                yd0 yd0Var = dj0Var.f7296b;
                rq0 rq0Var = dj0Var.f7297c;
                final u00 u00VarA2 = yd0Var.a(rq0Var.f12492f, hq0Var, (jq0) nq0Var.f10971b.f8822c);
                u00VarA2.N0(hq0Var.W);
                if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var2, "rendering-webview-creation-end");
                }
                my myVar2 = new my();
                t20 t20Var = dj0Var.f7295a;
                zq0 zq0Var = new zq0(nq0Var, hq0Var, (String) null);
                a8.a aVar2 = dj0Var.f7299e;
                boolean z2 = dj0Var.f7301g;
                vp vpVar = dj0Var.f7300f;
                r20 r20Var = new r20(t20Var.f13042c, t20Var.f13043d, zq0Var, new oa0(28, new fj0(aVar2, myVar2, hq0Var, u00VarA2, rq0Var, z2, vpVar, dj0Var.f7302h, dj0Var.j), u00VarA2), new r9(hq0Var.f8730a0, 1));
                mt1 mt1Var = r20Var.K0;
                if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var2, "rendering-ad-component-creation-end");
                }
                final int i4 = 0;
                ((xd0) mt1Var.zzb()).a(u00VarA2, false, true != z2 ? null : vpVar, qe0Var2);
                myVar2.b(r20Var);
                ((s70) r20Var.f12260x0.zzb()).r1(new t70() { // from class: com.google.android.gms.internal.ads.cj0
                    @Override // com.google.android.gms.internal.ads.t70
                    public final /* synthetic */ void x() {
                        switch (i4) {
                            case 0:
                                u00 u00Var2 = u00VarA2;
                                if (u00Var2.P() != null) {
                                    u00Var2.P().z();
                                }
                                break;
                            case 1:
                                u00 u00Var3 = u00VarA2;
                                if (u00Var3.P() != null) {
                                    u00Var3.P().z();
                                }
                                break;
                            case 2:
                                u00 u00Var4 = u00VarA2;
                                if (u00Var4.P() != null) {
                                    u00Var4.P().z();
                                }
                                break;
                            default:
                                u00 u00Var5 = u00VarA2;
                                if (u00Var5.P() != null) {
                                    u00Var5.P().z();
                                }
                                break;
                        }
                    }
                }, ky.f9970h);
                lq0 lq0Var = hq0Var.f8762s;
                String strA = lq0Var.f10301a;
                if (((Boolean) wlVar.a(yl.A6)).booleanValue() && ((si0) r20Var.f12259w0.zzb()).a()) {
                    strA = p10.a(strA, p10.b(hq0Var));
                }
                return r41.V(xd0.b(u00VarA2, lq0Var.f10302b, strA, qe0Var2, (qs0) t20Var.f13045f.zzb()), new q60(1, u00VarA2, hq0Var, r20Var), dj0Var.f7298d);
            case 4:
                mj0 mj0Var = (mj0) this.f13799b;
                nq0 nq0Var2 = (nq0) this.f13800c;
                hq0 hq0Var2 = (hq0) this.f13801d;
                Executor executor = mj0Var.f10620e;
                qe0 qe0Var3 = mj0Var.f10622g;
                ul ulVar2 = yl.Y2;
                wl wlVar2 = v7.r.f34166e.f34169c;
                if (((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var3, "rendering-webview-creation-start");
                }
                Context context = mj0Var.f10617b;
                v7.e3 e3VarN = bp1.n(context, hq0Var2.f8766u);
                final u00 u00VarA3 = mj0Var.f10618c.a(e3VarN, hq0Var2, (jq0) nq0Var2.f10971b.f8822c);
                u00VarA3.N0(hq0Var2.W);
                View viewA = (((Boolean) wlVar2.a(yl.f15102m9)).booleanValue() && hq0Var2.g0) ? h50.a(context, u00VarA3.B(), hq0Var2) : new ae0(context, u00VarA3.B(), (z7.g) mj0Var.f10621f.apply(hq0Var2));
                if (((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var3, "rendering-webview-creation-end");
                }
                v20 v20Var = mj0Var.f10616a;
                u20 u20Var = new u20(v20Var.f13754d, v20Var.f13756e, new zq0(nq0Var2, hq0Var2, (String) null), new hx(viewA, u00VarA3, new kj0(u00VarA3), e3VarN.E ? new iq0(-3, 0, true) : new iq0(e3VarN.f34069e, e3VarN.f34066b, false)));
                mt1 mt1Var2 = u20Var.N0;
                if (((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var3, "rendering-ad-component-creation-end");
                }
                ((xd0) mt1Var2.zzb()).a(u00VarA3, false, null, qe0Var3);
                s70 s70Var = (s70) u20Var.B0.zzb();
                final int i10 = 1;
                t70 t70Var = new t70() { // from class: com.google.android.gms.internal.ads.cj0
                    @Override // com.google.android.gms.internal.ads.t70
                    public final /* synthetic */ void x() {
                        switch (i10) {
                            case 0:
                                u00 u00Var2 = u00VarA3;
                                if (u00Var2.P() != null) {
                                    u00Var2.P().z();
                                }
                                break;
                            case 1:
                                u00 u00Var3 = u00VarA3;
                                if (u00Var3.P() != null) {
                                    u00Var3.P().z();
                                }
                                break;
                            case 2:
                                u00 u00Var4 = u00VarA3;
                                if (u00Var4.P() != null) {
                                    u00Var4.P().z();
                                }
                                break;
                            default:
                                u00 u00Var5 = u00VarA3;
                                if (u00Var5.P() != null) {
                                    u00Var5.P().z();
                                }
                                break;
                        }
                    }
                };
                jy jyVar = ky.f9970h;
                s70Var.r1(t70Var, jyVar);
                lq0 lq0Var2 = hq0Var2.f8762s;
                String strA2 = lq0Var2.f10301a;
                if (((Boolean) wlVar2.a(yl.A6)).booleanValue() && ((si0) u20Var.f13438z0.zzb()).a()) {
                    strA2 = p10.a(strA2, p10.b(hq0Var2));
                }
                my myVarB = xd0.b(u00VarA3, lq0Var2.f10302b, strA2, qe0Var3, (qs0) v20Var.f13765l.zzb());
                za1 za1Var = myVarB.f10714a;
                if (hq0Var2.M) {
                    za1Var.a(new e10(u00VarA3, 7), executor);
                }
                za1Var.a(new ka1(28, mj0Var, u00VarA3), executor);
                return r41.V(myVarB, new pv(u20Var, 2), jyVar);
            case 5:
                return r41.f(h50.a(((hj0) this.f13799b).f8668b, (View) this.f13800c, (hq0) this.f13801d));
            case 6:
                return r41.f(h50.a(((pj0) this.f13799b).f11667b, (View) this.f13800c, (hq0) this.f13801d));
            case 7:
                vj0 vj0Var = (vj0) this.f13799b;
                hq0 hq0Var3 = (hq0) this.f13800c;
                nq0 nq0Var3 = (nq0) this.f13801d;
                qe0 qe0Var4 = vj0Var.j;
                ul ulVar3 = yl.Y2;
                wl wlVar3 = v7.r.f34166e.f34169c;
                if (((Boolean) wlVar3.a(ulVar3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var4, "rendering-webview-creation-start");
                }
                yd0 yd0Var2 = vj0Var.f13901c;
                rq0 rq0Var2 = vj0Var.f13902d;
                final u00 u00VarA4 = yd0Var2.a(rq0Var2.f12492f, hq0Var3, (jq0) nq0Var3.f10971b.f8822c);
                u00VarA4.N0(hq0Var3.W);
                if (((Boolean) wlVar3.a(ulVar3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var4, "rendering-webview-creation-end");
                }
                my myVar3 = new my();
                y20 y20Var = (y20) vj0Var.f13909l;
                zq0 zq0Var2 = new zq0(nq0Var3, hq0Var3, (String) null);
                Context context2 = vj0Var.f13900b;
                a8.a aVar3 = vj0Var.f13904f;
                boolean z8 = vj0Var.f13906h;
                vp vpVar2 = vj0Var.f13905g;
                x20 x20Var = new x20(y20Var.f14722b, y20Var.f14723c, zq0Var2, new oa0(28, new uj0(context2, aVar3, myVar3, hq0Var3, u00VarA4, rq0Var2, z8, vpVar2, vj0Var.f13907i, vj0Var.f13908k), u00VarA4));
                mt1 mt1Var3 = x20Var.M0;
                myVar3.b(x20Var);
                if (((Boolean) wlVar3.a(ulVar3)).booleanValue()) {
                    qe0Var = qe0Var4;
                    hc.u(u7.k.C.f33316k, qe0Var, "rendering-ad-component-creation-end");
                } else {
                    qe0Var = qe0Var4;
                }
                final int i11 = 2;
                ((s70) x20Var.f14401w0.zzb()).r1(new t70() { // from class: com.google.android.gms.internal.ads.cj0
                    @Override // com.google.android.gms.internal.ads.t70
                    public final /* synthetic */ void x() {
                        switch (i11) {
                            case 0:
                                u00 u00Var2 = u00VarA4;
                                if (u00Var2.P() != null) {
                                    u00Var2.P().z();
                                }
                                break;
                            case 1:
                                u00 u00Var3 = u00VarA4;
                                if (u00Var3.P() != null) {
                                    u00Var3.P().z();
                                }
                                break;
                            case 2:
                                u00 u00Var4 = u00VarA4;
                                if (u00Var4.P() != null) {
                                    u00Var4.P().z();
                                }
                                break;
                            default:
                                u00 u00Var5 = u00VarA4;
                                if (u00Var5.P() != null) {
                                    u00Var5.P().z();
                                }
                                break;
                        }
                    }
                }, ky.f9970h);
                lq0 lq0Var3 = hq0Var3.f8762s;
                String strA3 = lq0Var3.f10301a;
                if (((Boolean) wlVar3.a(yl.A6)).booleanValue() && ((si0) x20Var.f14400v0.zzb()).a()) {
                    strA3 = p10.a(strA3, p10.b(hq0Var3));
                }
                ((xd0) mt1Var3.zzb()).a(u00VarA4, true, true != z8 ? null : vpVar2, qe0Var);
                return r41.V(xd0.b(u00VarA4, lq0Var3.f10302b, strA3, qe0Var, (qs0) y20Var.f14729i.zzb()), new q60(2, u00VarA4, hq0Var3, x20Var), vj0Var.f13903e);
            case 8:
                zj0 zj0Var = (zj0) this.f13799b;
                nq0 nq0Var4 = (nq0) this.f13800c;
                hq0 hq0Var4 = (hq0) this.f13801d;
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() == 0) {
                    return r41.z(new ug0(3));
                }
                int i12 = ((rq0) nq0Var4.f10970a.f8039b).f12497l;
                if (i12 <= 1) {
                    return r41.V(zj0Var.c(nq0Var4, hq0Var4, jSONArray.getJSONObject(0)), k6.j, zj0Var.f15687b);
                }
                int length = jSONArray.length();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Z2)).booleanValue()) {
                    zj0Var.f15691f.b("nsl", String.valueOf(length));
                }
                zj0Var.f15689d.a(Math.min(length, i12));
                ArrayList arrayList = new ArrayList(i12);
                for (int i13 = 0; i13 < i12; i13++) {
                    if (i13 < length) {
                        arrayList.add(zj0Var.c(nq0Var4, hq0Var4, jSONArray.getJSONObject(i13)));
                    } else {
                        arrayList.add(r41.z(new ug0(3)));
                    }
                }
                return r41.f(arrayList);
            default:
                vj0 vj0Var2 = (vj0) this.f13799b;
                hq0 hq0Var5 = (hq0) this.f13800c;
                nq0 nq0Var5 = (nq0) this.f13801d;
                qe0 qe0Var5 = vj0Var2.j;
                ul ulVar4 = yl.Y2;
                wl wlVar4 = v7.r.f34166e.f34169c;
                if (((Boolean) wlVar4.a(ulVar4)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var5, "rendering-webview-creation-start");
                }
                yd0 yd0Var3 = vj0Var2.f13901c;
                rq0 rq0Var3 = vj0Var2.f13902d;
                final u00 u00VarA5 = yd0Var3.a(rq0Var3.f12492f, hq0Var5, (jq0) nq0Var5.f10971b.f8822c);
                u00VarA5.N0(hq0Var5.W);
                if (((Boolean) wlVar4.a(ulVar4)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var5, "rendering-webview-creation-end");
                }
                my myVar4 = new my();
                b30 b30Var = (b30) vj0Var2.f13909l;
                zq0 zq0Var3 = new zq0(nq0Var5, hq0Var5, (String) null);
                Context context3 = vj0Var2.f13900b;
                a8.a aVar4 = vj0Var2.f13904f;
                vp vpVar3 = vj0Var2.f13905g;
                boolean z10 = vj0Var2.f13906h;
                oi0 oi0Var = vj0Var2.f13907i;
                qe0 qe0Var6 = vj0Var2.j;
                a30 a30Var = new a30(b30Var.f6424c, b30Var.f6426d, zq0Var3, new rd0(new uk0(context3, yd0Var3, rq0Var3, aVar4, hq0Var5, myVar4, u00VarA5, vpVar3, z10, oi0Var, qe0Var6, vj0Var2.f13908k), u00VarA5, 0));
                mt1 mt1Var4 = a30Var.M0;
                myVar4.b(a30Var);
                if (((Boolean) wlVar4.a(ulVar4)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var6, "rendering-ad-component-creation-end");
                }
                u00VarA5.C0("/reward", new jp((y90) a30Var.L0.zzb(), 5));
                final int i14 = 3;
                ((s70) a30Var.f6125w0.zzb()).r1(new t70() { // from class: com.google.android.gms.internal.ads.cj0
                    @Override // com.google.android.gms.internal.ads.t70
                    public final /* synthetic */ void x() {
                        switch (i14) {
                            case 0:
                                u00 u00Var2 = u00VarA5;
                                if (u00Var2.P() != null) {
                                    u00Var2.P().z();
                                }
                                break;
                            case 1:
                                u00 u00Var3 = u00VarA5;
                                if (u00Var3.P() != null) {
                                    u00Var3.P().z();
                                }
                                break;
                            case 2:
                                u00 u00Var4 = u00VarA5;
                                if (u00Var4.P() != null) {
                                    u00Var4.P().z();
                                }
                                break;
                            default:
                                u00 u00Var5 = u00VarA5;
                                if (u00Var5.P() != null) {
                                    u00Var5.P().z();
                                }
                                break;
                        }
                    }
                }, ky.f9970h);
                ((xd0) mt1Var4.zzb()).a(u00VarA5, true, true != z10 ? null : vpVar3, qe0Var6);
                lq0 lq0Var4 = hq0Var5.f8762s;
                String strA4 = lq0Var4.f10301a;
                if (((Boolean) wlVar4.a(yl.A6)).booleanValue() && ((si0) a30Var.f6124v0.zzb()).a()) {
                    strA4 = p10.a(strA4, p10.b(hq0Var5));
                }
                return r41.V(xd0.b(u00VarA5, lq0Var4.f10302b, strA4, qe0Var6, (qs0) b30Var.f6429g.zzb()), new q60(3, u00VarA5, hq0Var5, a30Var), vj0Var2.f13903e);
        }
    }

    public /* synthetic */ v50(vi0 vi0Var, hq0 hq0Var, nq0 nq0Var, o90 o90Var, int i4) {
        this.f13798a = i4;
        this.f13799b = vi0Var;
        this.f13800c = hq0Var;
        this.f13801d = nq0Var;
    }
}
