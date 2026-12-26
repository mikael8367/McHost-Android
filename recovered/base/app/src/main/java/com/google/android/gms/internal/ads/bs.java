package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bs implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6665c;

    public /* synthetic */ bs(int i4, Object obj, Object obj2) {
        this.f6663a = i4;
        this.f6664b = obj;
        this.f6665c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) throws JSONException, ur {
        mk0 mk0Var;
        ListenableFuture listenableFutureI;
        int i4 = 16;
        kr0 kr0Var = null;
        int i10 = 7;
        int i11 = 2;
        boolean z2 = false;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i12 = 1;
        switch (this.f6663a) {
            case 0:
                rr rrVar = (rr) obj;
                rrVar.g((String) this.f6664b, (tp) this.f6665c);
                return r41.f(rrVar);
            case 1:
                fs fsVar = (fs) this.f6664b;
                Object obj2 = this.f6665c;
                my myVar = new my();
                z7.d0 d0Var = u7.k.C.f33309c;
                String string = UUID.randomUUID().toString();
                sp.j.a(string, new dq(fsVar, myVar));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", string);
                jSONObject.put("args", (JSONObject) obj2);
                br brVar = (br) ((rr) obj);
                brVar.getClass();
                brVar.zzc("google.afma.activeView.handleUpdate", jSONObject.toString());
                return myVar;
            case 2:
                w30 w30Var = (w30) this.f6664b;
                Uri.Builder builder = (Uri.Builder) this.f6665c;
                ((jy) w30Var.f14054e).k(new pa.k0(i4, w30Var, (Throwable) obj));
                builder.appendQueryParameter((String) v7.r.f34166e.f34169c.a(yl.Wb), "9");
                return r41.f(builder.toString());
            case 3:
                c60 c60Var = (c60) this.f6664b;
                qv qvVar = (qv) obj;
                qvVar.E = (jr0) this.f6665c;
                zq0 zq0Var = c60Var.f6808h;
                return zq0Var.A(qvVar, new vf((jh0) zq0Var.f15753c, 24), new dl0(zq0Var, 26), new xg0(qvVar, 2));
            case 4:
                xc0 xc0Var = (xc0) this.f6664b;
                JSONObject jSONObject2 = (JSONObject) this.f6665c;
                u00 u00Var = (u00) obj;
                uq uqVar = xc0Var.f14509a.f12488b;
                lj ljVar = new lj(u00Var);
                if (uqVar != null) {
                    u00Var.f0(new y0(5, 0, 0));
                } else {
                    u00Var.f0(new y0(4, 0, 0));
                }
                u00Var.P().C = new wc0(xc0Var, u00Var, ljVar, 1);
                u00Var.b("google.afma.nativeAds.renderVideo", jSONObject2);
                return ljVar;
            case 5:
                ch0 ch0Var = (ch0) this.f6664b;
                zr zrVar = (zr) this.f6665c;
                JSONObject jSONObject3 = (JSONObject) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.X2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, ch0Var.f6880i, "scar-preloader-processing-done");
                }
                return zrVar.a(jSONObject3);
            case 6:
                ch0 ch0Var2 = (ch0) this.f6664b;
                List list = (List) this.f6665c;
                Exception exc = (Exception) obj;
                u7.k.C.f33314h.e("PreloadedLoader.getTypeTwoAdResponseString", exc);
                if (exc instanceof TimeoutException) {
                    mk0Var = new mk0(1, "Timed out waiting for ad response.");
                } else if (exc instanceof mk0) {
                    mk0Var = (mk0) exc;
                } else {
                    mk0Var = new mk0(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
                }
                String message = mk0Var.getMessage() == null ? "" : mk0Var.getMessage();
                if (list != null && !list.isEmpty()) {
                    String str = "0.6.0.0";
                    if (!TextUtils.isEmpty(message)) {
                        if (message.contains("Timed out waiting for ad response.")) {
                            message = "timeout";
                            str = "0.2.0.0";
                        } else if (message.contains("Received HTTP error code from ad server:")) {
                            List listO = b1.p.d(new u41(':')).o(message);
                            if (listO.size() == 2) {
                                message = (String) listO.get(1);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(vt0.b(vt0.b((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
                    }
                    ch0Var2.j.a(arrayList, null);
                }
                return r41.z(mk0Var);
            case 7:
                return ((nh0) ((rt1) this.f6664b).zzb()).b((qv) this.f6665c);
            case 8:
                Bundle bundle = (Bundle) obj;
                p20 p20Var = (p20) this.f6664b;
                q30 q30Var = (q30) p20Var.f11496c;
                q20 q20Var = (q20) p20Var.f11495b;
                Context context = q20Var.f11835a.f6100b;
                nn1.c(context);
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                nn1.c(jyVar);
                nn1.c(((qv) ((wo0) q30Var.f11890b).f14269b.f296c).f12174d);
                uo0 uo0Var = new uo0();
                mt1 mt1Var = q20Var.f11841d;
                fm0 fm0Var = new fm0(uo0Var, 0L, (ScheduledExecutorService) mt1Var.zzb());
                d50 d50Var = (d50) p20Var.f11497d;
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) d50Var.f7146b.zzb();
                ((e20) d50Var.f7147c).a();
                fm0 fm0Var2 = new fm0(new am0(scheduledExecutorService, 7), ((Long) v7.r.f34166e.f34169c.a(yl.f15215t5)).longValue(), (ScheduledExecutorService) mt1Var.zzb());
                fm0 fm0Var3 = new fm0(((j50) p20Var.f11498e).c(), 0L, (ScheduledExecutorService) mt1Var.zzb());
                nn1.c(jyVar);
                fm0 fm0Var4 = new fm0(new gn0(jyVar, 5), 0L, (ScheduledExecutorService) mt1Var.zzb());
                mn0 mn0Var = (mn0) p20Var.f11499f;
                nn1.c(jyVar);
                ((e20) mn0Var.f10657b).a();
                gn0 gn0Var = new gn0(jyVar, 4);
                a8.g gVar = (a8.g) p20Var.f11494a;
                nn1.c(jyVar);
                List list2 = ((qv) gVar.f296c).f12175e;
                nn1.c(list2);
                rm0 rm0Var = new rm0(6, jyVar, list2);
                a8.g gVar2 = (a8.g) p20Var.f11494a;
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                qv qvVar2 = (qv) gVar2.f296c;
                String string2 = qvVar2.f12171a.getString("ms");
                if (string2 == null) {
                    string2 = "";
                }
                PackageInfo packageInfo = qvVar2.f12176f;
                return new hx(context, jyVar, b71.i(fm0Var, fm0Var2, fm0Var3, fm0Var4, gn0Var, rm0Var, new rm0(5, jyVar2, string2), (ho0) q20Var.Q0.zzb(), ((fx) p20Var.f11500g).d(), ((j50) p20Var.f11501h).d()), (qs0) ((mt1) p20Var.f11502i).zzb()).f(((qv) this.f6665c).I, v7.p.f34156g.f34157a.m(bundle));
            case 9:
                return ((hx) this.f6664b).f(((qv) this.f6665c).I, v7.p.f34156g.f34157a.m((Bundle) obj));
            case 10:
                zj0 zj0Var = (zj0) this.f6664b;
                kd0 kd0Var = (kd0) this.f6665c;
                JSONObject jSONObject4 = (JSONObject) obj;
                br0 br0Var = zj0Var.f15689d;
                na1 na1VarF = r41.f(kd0Var);
                synchronized (br0Var) {
                    br0Var.f6660a.addFirst(na1VarF);
                }
                if (!jSONObject4.optBoolean("success")) {
                    throw new ur("process json failed", 0);
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.X2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, zj0Var.f15691f, "rendering-native-ads-preprocess-end");
                }
                return r41.f(jSONObject4.getJSONObject("json").getJSONArray("ads"));
            case 11:
                zj0 zj0Var2 = (zj0) this.f6664b;
                hq0 hq0Var = (hq0) this.f6665c;
                kd0 kd0Var2 = (kd0) obj;
                ul ulVar = yl.X2;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, zj0Var2.f15691f, "rendering-native-ads-preprocess-start");
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("isNonagon", true);
                if (((Boolean) rVar.f34169c.a(yl.f15036ia)).booleanValue() && b9.b.i()) {
                    jSONObject5.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("response", hq0Var.f8762s.f10303c);
                jSONObject6.put("sdk_params", jSONObject5);
                return r41.T(kd0Var2.a("google.afma.nativeAds.preProcessJson", jSONObject6), new bs(10, zj0Var2, kd0Var2), zj0Var2.f15687b);
            case 12:
                nq0 nq0Var = (nq0) obj;
                ((kr0) this.f6664b).f9909b = nq0Var;
                Iterator it2 = ((List) nq0Var.f10971b.f8821b).iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((hq0) it2.next()).f8729a.iterator();
                    z2 = z2;
                    while (it3.hasNext()) {
                        if (!((String) it3.next()).contains("FirstPartyRenderer")) {
                            return na1.f10830b;
                        }
                        z2 = true;
                    }
                }
                if (z2) {
                    return ((c60) this.f6665c).c(r41.f(nq0Var));
                }
                return na1.f10830b;
            case 13:
                zq0 zq0Var2 = (zq0) this.f6664b;
                c70 c70Var = (c70) this.f6665c;
                np0 np0Var = (np0) obj;
                zq0 zq0Var3 = (zq0) zq0Var2.f15752b;
                lr0 lr0Var = np0Var.f10963b;
                qv qvVar3 = np0Var.f10962a;
                synchronized (zq0Var3) {
                    try {
                        fr0 fr0Var = (fr0) ((ConcurrentHashMap) zq0Var3.f15752b).get(lr0Var);
                        if (fr0Var != null) {
                            sr0 sr0Var = fr0Var.f8080d;
                            sr0Var.getClass();
                            u7.k.C.f33316k.getClass();
                            sr0Var.f12917d = System.currentTimeMillis();
                            sr0Var.f12914a++;
                            fr0Var.a();
                            LinkedList linkedList = fr0Var.f8077a;
                            if (!linkedList.isEmpty() && (kr0Var = (kr0) linkedList.remove()) != null) {
                                sr0Var.f12915b++;
                                ((rr0) sr0Var.f12919f).f12510a = true;
                            }
                            if (kr0Var == null) {
                                ((ma) zq0Var3.f15754d).f10523d++;
                            }
                            rr0 rr0Var = (rr0) fr0Var.f8080d.f12919f;
                            rr0 rr0VarClone = rr0Var.clone();
                            rr0Var.f12510a = false;
                            rr0Var.f12511b = 0;
                            if (kr0Var != null) {
                                ok okVarZ = tk.z();
                                mk mkVarA = nk.A();
                                mkVarA.c();
                                ((nk) mkVarA.f6964b).B();
                                pk pkVarZ = qk.z();
                                boolean z12 = rr0VarClone.f12510a;
                                pkVarZ.c();
                                ((qk) pkVarZ.f6964b).B(z12);
                                int i13 = rr0VarClone.f12511b;
                                pkVarZ.c();
                                ((qk) pkVarZ.f6964b).C(i13);
                                mkVarA.c();
                                ((nk) mkVarA.f6964b).C((qk) pkVarZ.e());
                                okVarZ.c();
                                ((tk) okVarZ.f6964b).A((nk) mkVarA.e());
                                kr0Var.f9908a.zza().f6806f.A((tk) okVarZ.e());
                            }
                            zq0Var3.z();
                        } else {
                            ((ma) zq0Var3.f15754d).f10522c++;
                            zq0Var3.z();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (kr0Var != null && qvVar3 != null) {
                    c60 c60VarZza = c70Var.zza();
                    zq0 zq0Var4 = c60VarZza.f6808h;
                    bs0 bs0VarQ = c60VarZza.f6803c.a(zq0Var4.A(qvVar3, new ry0(zq0Var4, 22), new wy0(zq0Var4, 27), o30.f11158f), cs0.NOTIFY_CACHE_HIT).q();
                    bs0VarQ.a(new ka1(z10 ? 1 : 0, bs0VarQ, new vf(c60VarZza, i4)), c60VarZza.j);
                    bs0VarQ.a(new ka1(z8 ? 1 : 0, bs0VarQ, (ap0) zq0Var2.f15754d), (Executor) zq0Var2.f15753c);
                }
                return r41.f(new kp0(lr0Var, qvVar3, kr0Var));
            case 14:
                return ((i01) ((zy0) this.f6664b).f15854b.f10412f.get()).b((Context) this.f6665c);
            default:
                n8 n8Var = (n8) this.f6665c;
                qv qvVar4 = (qv) obj;
                String str2 = qvVar4.f12174d;
                z7.d0 d0Var2 = u7.k.C.f33309c;
                if (z7.d0.e(str2)) {
                    listenableFutureI = r41.z(new oh0(1));
                } else {
                    listenableFutureI = (((Boolean) v7.r.f34166e.f34169c.a(yl.K8)).booleanValue() || ((Boolean) nn.f10947a.o()).booleanValue()) ? ((jy) ((ra1) n8Var.f10803d)).I(new a6.u(i10, n8Var, qvVar4, z11 ? 1 : 0)) : ((dh0) n8Var.f10804e).c(qvVar4);
                }
                return r41.T(r41.Q((ga1) r41.R(ga1.s(listenableFutureI), ((Integer) v7.r.f34166e.f34169c.a(yl.Q6)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) n8Var.f10801b), Throwable.class, new wg0(n8Var, qvVar4, Binder.getCallingUid(), i12), (ra1) n8Var.f10802c), new h8.e(qvVar4, i11), (Executor) this.f6664b);
        }
    }
}
