package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wh0 extends uh implements kv {
    public final y10 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f14211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dl0 f14212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q20 f14213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f14214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rs0 f14215f;

    public wh0(Context context, ra1 ra1Var, mr mrVar, q20 q20Var, dl0 dl0Var, ArrayDeque arrayDeque, rs0 rs0Var, y10 y10Var) {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
        yl.a(context);
        this.f14210a = context;
        this.f14211b = ra1Var;
        this.f14212c = dl0Var;
        this.f14213d = q20Var;
        this.f14214e = arrayDeque;
        this.f14215f = rs0Var;
        this.C = y10Var;
    }

    public static bs0 m4(bs0 bs0Var, es0 es0Var, xr xrVar, qs0 qs0Var, ms0 ms0Var) {
        zr zrVarA = xrVar.a("AFMA_getAdDictionary", bp1.f6648c, o90.N);
        yv0.w(bs0Var, ms0Var);
        bs0 bs0VarQ = es0Var.a(bs0Var, cs0.BUILD_URL).h(zrVarA).q();
        if (!((Boolean) xm.f14593c.o()).booleanValue()) {
            return bs0VarQ;
        }
        ga1 ga1VarS = ga1.s(bs0VarQ);
        bc0 bc0Var = new bc0(11, qs0Var, ms0Var);
        ga1VarS.a(new ka1(0, ga1VarS, bc0Var), ky.f9970h);
        return bs0VarQ;
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void D3(qv qvVar, nv nvVar) {
        n4(j4(qvVar, Binder.getCallingUid()), nvVar, qvVar);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void K3(String str, nv nvVar) {
        n4(k4(str), nvVar, null);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void Y(String str) {
        yh0 yh0VarQ;
        Binder.getCallingUid();
        ul ulVar = yl.f14959dg;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            String str2 = (String) rVar.f34169c.a(yl.f14977eg);
            if (str2.isEmpty()) {
                return;
            }
            b1.p pVarD = b1.p.d(new u41(','));
            z7.z.k("AdRequestServiceImpl: Preconnecting");
            Iterator itD = ((i51) pVarD.f1848c).d(pVarD, str2);
            do {
                h51 h51Var = (h51) itD;
                if (!h51Var.hasNext()) {
                    return;
                }
                String str3 = (String) h51Var.next();
                Context context = this.f14210a;
                zq0 zq0Var = new zq0(20, context, str, "HEAD");
                HashMap map = new HashMap();
                map.put("User-Agent", u7.k.C.f33309c.E(context, str));
                try {
                    yh0VarQ = zq0Var.q(new xh0(str3, 30000, map, new byte[0], ""));
                } catch (Exception e10) {
                    throw new RemoteException(e10.getMessage());
                }
            } while (yh0VarQ.f14872a == 200);
            int i4 = yh0VarQ.f14872a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 32);
            sb2.append("Unexpected preconnect response: ");
            sb2.append(i4);
            throw new RemoteException(sb2.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void Y3(qv qvVar, nv nvVar) {
        Bundle bundle;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && (bundle = qvVar.I) != null) {
            u7.k.C.f33316k.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        n4(l4(qvVar, Binder.getCallingUid()), nvVar, qvVar);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        nv lvVar = null;
        ov ovVar = null;
        nv lvVar2 = null;
        nv lvVar3 = null;
        nv lvVar4 = null;
        switch (i4) {
            case 1:
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                }
                vh.f(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                qv qvVar = (qv) vh.b(parcel, qv.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    lvVar = iInterfaceQueryLocalInterface instanceof nv ? (nv) iInterfaceQueryLocalInterface : new lv(strongBinder2);
                }
                vh.f(parcel);
                v2(qvVar, lvVar);
                parcel2.writeNoException();
                return true;
            case 5:
                qv qvVar2 = (qv) vh.b(parcel, qv.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    lvVar4 = iInterfaceQueryLocalInterface2 instanceof nv ? (nv) iInterfaceQueryLocalInterface2 : new lv(strongBinder3);
                }
                vh.f(parcel);
                Y3(qvVar2, lvVar4);
                parcel2.writeNoException();
                return true;
            case 6:
                qv qvVar3 = (qv) vh.b(parcel, qv.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    lvVar3 = iInterfaceQueryLocalInterface3 instanceof nv ? (nv) iInterfaceQueryLocalInterface3 : new lv(strongBinder4);
                }
                vh.f(parcel);
                D3(qvVar3, lvVar3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    lvVar2 = iInterfaceQueryLocalInterface4 instanceof nv ? (nv) iInterfaceQueryLocalInterface4 : new lv(strongBinder5);
                }
                vh.f(parcel);
                K3(string, lvVar2);
                parcel2.writeNoException();
                return true;
            case 8:
                iv ivVar = (iv) vh.b(parcel, iv.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    ovVar = iInterfaceQueryLocalInterface5 instanceof ov ? (ov) iInterfaceQueryLocalInterface5 : new ov(strongBinder6, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener", 0);
                }
                vh.f(parcel);
                if (!((Boolean) qn.f12108a.o()).booleanValue()) {
                    if (ovVar != null) {
                        try {
                            Parcel parcelG1 = ovVar.g1();
                            parcelG1.writeString("");
                            vh.c(parcelG1, ivVar);
                            ovVar.G1(parcelG1, 1);
                        } catch (RemoteException e10) {
                            z7.z.l("Service can't call client", e10);
                        }
                    }
                    break;
                } else {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Pc)).booleanValue()) {
                        int callingUid = Binder.getCallingUid();
                        Context context = this.f14210a;
                        if (context != null && context.getPackageManager() != null) {
                            context.getPackageManager().getNameForUid(callingUid);
                        }
                    }
                    this.f14213d.getClass();
                    na1 na1Var = na1.f10830b;
                    na1Var.a(new ka1(0, na1Var, new bc0(this, ovVar, ivVar)), ky.f9970h);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                String string2 = parcel.readString();
                vh.f(parcel);
                Y(string2);
                parcel2.writeNoException();
                return true;
        }
    }

    public final bs0 i4(qv qvVar, int i4) {
        th0 th0VarO4;
        boolean z2;
        bs0 bs0VarQ;
        ql qlVar = ql.f12082f;
        hx hxVar = u7.k.C.f33323r;
        a8.a aVarE = a8.a.e();
        rs0 rs0Var = this.f14215f;
        Context context = this.f14210a;
        xr xrVarB = hxVar.b(context, aVarE, rs0Var);
        q20 q20Var = this.f14213d;
        q20Var.getClass();
        p20 p20Var = new p20(q20Var.f11837b, new a8.g(qvVar, i4, 7));
        zr zrVarA = xrVarB.a("google.afma.response.normalize", uh0.f13590d, mr.f10680c);
        Object obj = null;
        if (((Boolean) jn.f9443a.o()).booleanValue()) {
            th0VarO4 = o4(qvVar.D);
            if (th0VarO4 == null) {
                z7.z.k("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = qvVar.F;
            if (str != null && !str.isEmpty()) {
                z7.z.k("Request contained a PoolKey but split request is disabled.");
            }
            th0VarO4 = null;
        }
        ms0 ms0VarC = th0VarO4 == null ? ms0.c(context, 9) : th0VarO4.f13260d;
        qs0 qs0Var = (qs0) ((mt1) p20Var.f11502i).zzb();
        qs0Var.b(qvVar.f12171a.getStringArrayList("ad_types"));
        ai0 ai0Var = new ai0(qvVar.C, qs0Var, ms0VarC, this.C);
        zq0 zq0Var = new zq0(20, context, qvVar.f12172b.f274a, obj);
        es0 es0Var = (es0) ((mt1) p20Var.j).zzb();
        ms0 ms0VarC2 = ms0.c(context, 11);
        cs0 cs0Var = cs0.PRE_PROCESS;
        cs0 cs0Var2 = cs0.HTTP;
        if (th0VarO4 == null) {
            bs bsVar = new bs(8, p20Var, qvVar);
            o90 o90Var = o90.M;
            fj fjVarA = es0Var.a(r41.f(qvVar.f12171a), cs0.GMS_SIGNALS);
            ra1 ra1Var = es0Var.f7710a;
            bs0 bs0VarQ2 = fjVarA.h(bsVar).f(o90Var).q();
            bs0 bs0VarM4 = m4(bs0VarQ2, es0Var, xrVarB, qs0Var, ms0VarC);
            ms0 ms0VarC3 = ms0.c(context, 10);
            List listAsList = Arrays.asList(bs0VarM4, bs0VarQ2);
            a70 a70Var = new a70(bs0VarM4, qvVar, bs0VarQ2);
            ab.g gVarZ = r41.Z(listAsList);
            ca1 ca1VarF = gVarZ.f(ky.f9970h, qlVar);
            ca1 ca1VarF2 = gVarZ.f(ra1Var, a70Var);
            z2 = false;
            bs0 bs0VarQ3 = new fj(es0Var, cs0Var2, null, ca1VarF, listAsList, ca1VarF2).f(ai0Var).f(new ps0(ms0VarC3, 0)).f(zq0Var).q();
            yv0.N(bs0VarQ3, qs0Var, ms0VarC3, false);
            yv0.w(bs0VarQ3, ms0VarC2);
            List listAsList2 = Arrays.asList(bs0VarQ2, bs0VarM4, bs0VarQ3);
            mc0 mc0Var = new mc0(qvVar, bs0VarQ3, bs0VarQ2, bs0VarM4, 1);
            ab.g gVarZ2 = r41.Z(listAsList2);
            bs0VarQ = new fj(es0Var, cs0Var, null, gVarZ2.f(ky.f9970h, qlVar), listAsList2, gVarZ2.f(ra1Var, mc0Var)).h(zrVarA).q();
        } else {
            z2 = false;
            zh0 zh0Var = new zh0(th0VarO4.f13258b, th0VarO4.f13257a);
            ms0 ms0VarC4 = ms0.c(context, 10);
            bs0 bs0VarQ4 = es0Var.a(r41.f(zh0Var), cs0Var2).f(ai0Var).f(new ps0(ms0VarC4, 0)).f(zq0Var).q();
            yv0.N(bs0VarQ4, qs0Var, ms0VarC4, false);
            na1 na1VarF = r41.f(th0VarO4);
            yv0.w(bs0VarQ4, ms0VarC2);
            List listAsList3 = Arrays.asList(bs0VarQ4, na1VarF);
            a6.u uVar = new a6.u(9, bs0VarQ4, na1VarF, z2);
            ab.g gVarZ3 = r41.Z(listAsList3);
            bs0VarQ = new fj(es0Var, cs0Var, null, gVarZ3.f(ky.f9970h, qlVar), listAsList3, gVarZ3.f(es0Var.f7710a, uVar)).h(zrVarA).q();
        }
        yv0.N(bs0VarQ, qs0Var, ms0VarC2, z2);
        return bs0VarQ;
    }

    public final ListenableFuture j4(final qv qvVar, int i4) {
        if (!((Boolean) jn.f9443a.o()).booleanValue()) {
            return r41.z(new Exception("Split request is disabled."));
        }
        jr0 jr0Var = qvVar.E;
        if (jr0Var == null) {
            return r41.z(new Exception("Pool configuration missing from request."));
        }
        if (jr0Var.f9490d == 0 || jr0Var.f9491e == 0) {
            return r41.z(new Exception("Caching is disabled."));
        }
        hx hxVar = u7.k.C.f33323r;
        a8.a aVarE = a8.a.e();
        Context context = this.f14210a;
        xr xrVarB = hxVar.b(context, aVarE, this.f14215f);
        q20 q20Var = this.f14213d;
        q20Var.getClass();
        p20 p20Var = new p20(q20Var.f11837b, new a8.g(qvVar, i4, 7));
        es0 es0Var = (es0) ((mt1) p20Var.j).zzb();
        final bs0 bs0VarQ = es0Var.a(r41.f(qvVar.f12171a), cs0.GMS_SIGNALS).h(new bs(8, p20Var, qvVar)).f(o90.M).q();
        qs0 qs0Var = (qs0) ((mt1) p20Var.f11502i).zzb();
        final ms0 ms0VarC = ms0.c(context, 9);
        final bs0 bs0VarM4 = m4(bs0VarQ, es0Var, xrVarB, qs0Var, ms0VarC);
        List listAsList = Arrays.asList(bs0VarQ, bs0VarM4);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.sh0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                wh0 wh0Var = this.f12844a;
                bs0 bs0Var = bs0VarM4;
                bs0 bs0Var2 = bs0VarQ;
                qv qvVar2 = qvVar;
                ms0 ms0Var = ms0VarC;
                String str = ((rv) bs0Var.f6668c.get()).f12534i;
                th0 th0Var = new th0((rv) bs0Var.f6668c.get(), (JSONObject) bs0Var2.f6668c.get(), qvVar2.D, ms0Var);
                synchronized (wh0Var) {
                    synchronized (wh0Var) {
                        int iIntValue = ((Long) jn.f9444b.o()).intValue();
                        while (true) {
                            ArrayDeque arrayDeque = wh0Var.f14214e;
                            if (arrayDeque.size() >= iIntValue) {
                                arrayDeque.removeFirst();
                            }
                        }
                    }
                    return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
                }
                wh0Var.f14214e.addLast(th0Var);
                return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
            }
        };
        ab.g gVarZ = r41.Z(listAsList);
        return new fj(es0Var, cs0.GET_URL_AND_CACHE_KEY, null, gVarZ.f(ky.f9970h, ql.f12082f), listAsList, gVarZ.f(es0Var.f7710a, callable)).q();
    }

    public final ListenableFuture k4(String str) {
        if (((Boolean) jn.f9443a.o()).booleanValue()) {
            return o4(str) == null ? r41.z(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : r41.f(new rh0(0));
        }
        return r41.z(new Exception("Split request is disabled."));
    }

    public final ListenableFuture l4(qv qvVar, int i4) {
        hx hxVar = u7.k.C.f33323r;
        a8.a aVarE = a8.a.e();
        rs0 rs0Var = this.f14215f;
        Context context = this.f14210a;
        xr xrVarB = hxVar.b(context, aVarE, rs0Var);
        if (!((Boolean) on.f11374a.o()).booleanValue()) {
            return r41.z(new Exception("Signal collection disabled."));
        }
        q20 q20Var = this.f14213d;
        q20Var.getClass();
        a8.g gVar = new a8.g(qvVar, i4, 7);
        q20 q20Var2 = q20Var.f11837b;
        wo0 wo0Var = new wo0(0, gVar);
        q30 q30Var = new q30(wo0Var, 21);
        mt1 mt1Var = q20Var2.f11841d;
        e20 e20Var = q20Var2.f11847g;
        d50 d50Var = new d50(mt1Var, e20Var, 10);
        wo0 wo0Var2 = new wo0(1, gVar);
        wo0 wo0Var3 = new wo0(2, gVar);
        wo0 wo0Var4 = new wo0(3, gVar);
        j50 j50Var = new j50(e20Var, mt1Var, wo0Var2, wo0Var3, wo0Var4, 14);
        sn0 sn0Var = new sn0(1);
        mn0 mn0Var = new mn0(e20Var, 9);
        mt1 mt1Var2 = q20Var2.F;
        fx fxVar = new fx(wo0Var, mt1Var2, mt1Var, 28);
        j50 j50Var2 = new j50(mt1Var2, wo0Var4, wo0Var, mt1Var, new wo0(5, gVar), 15);
        mt1 mt1VarA = mt1.a(new mn0(q20Var2.f11878x, 13));
        wo0 wo0Var5 = new wo0(4, gVar);
        mt1 mt1VarA2 = mt1.a(s80.C);
        mt1 mt1VarA3 = mt1.a(iz.f9215l);
        mt1 mt1VarA4 = mt1.a(yv0.g0);
        mt1 mt1VarA5 = mt1.a(r41.H);
        int i10 = pt1.f11738b;
        LinkedHashMap linkedHashMapD = hn1.d(4);
        linkedHashMapD.put(cs0.GMS_SIGNALS, mt1VarA2);
        linkedHashMapD.put(cs0.BUILD_URL, mt1VarA3);
        linkedHashMapD.put(cs0.HTTP, mt1VarA4);
        linkedHashMapD.put(cs0.PRE_PROCESS, mt1VarA5);
        mt1 mt1VarA6 = mt1.a(new fx(wo0Var5, q20Var2.f11847g, new pt1(linkedHashMapD), 10));
        int i11 = st1.f12923c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(mt1VarA6);
        mt1 mt1VarA7 = mt1.a(new kn0(q20Var2.f11841d, new j70(new st1(list, arrayList), 25)));
        mt1 mt1Var3 = q20Var2.Q0;
        Context context2 = q20Var2.f11835a.f6100b;
        nn1.c(context2);
        Object objZzb = mt1Var3.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        String string = ((qv) gVar.f296c).f12171a.getString("ms");
        if (string == null) {
            string = "";
        }
        rm0 rm0Var = new rm0(5, jyVar, string);
        jy jyVar2 = ky.f9963a;
        nn1.c(jyVar2);
        List list2 = qvVar.f12175e;
        nn1.c(list2);
        rm0 rm0Var2 = new rm0(6, jyVar2, list2);
        jt1 jt1VarB = mt1.b(j50Var);
        jt1 jt1VarB2 = mt1.b(mn0Var);
        mt1.b(q30Var);
        jt1 jt1VarB3 = mt1.b(d50Var);
        jt1 jt1VarB4 = mt1.b(sn0Var);
        mt1.b(j50Var2);
        jt1 jt1VarB5 = mt1.b(fxVar);
        nn1.c(jyVar2);
        qs0 qs0Var = (qs0) mt1VarA.zzb();
        HashSet hashSet = new HashSet();
        hashSet.add((so0) objZzb);
        hashSet.add(rm0Var);
        hashSet.add(rm0Var2);
        ul ulVar = yl.Z6;
        wl wlVar = v7.r.f34166e.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            hashSet.add((ho0) jt1VarB.zzb());
        }
        if (((Boolean) wlVar.a(yl.f14896a7)).booleanValue()) {
            hashSet.add((ho0) jt1VarB2.zzb());
        }
        if (((Boolean) wlVar.a(yl.f14932c7)).booleanValue()) {
            hashSet.add((ho0) jt1VarB3.zzb());
        }
        if (((Boolean) wlVar.a(yl.f14950d7)).booleanValue()) {
            hashSet.add((ho0) jt1VarB4.zzb());
        }
        if (((Boolean) wlVar.a(yl.f15015h4)).booleanValue()) {
            hashSet.add((ho0) jt1VarB5.zzb());
        }
        hx hxVar2 = new hx(context2, jyVar2, hashSet, qs0Var);
        zr zrVarA = xrVarB.a("google.afma.request.getSignals", bp1.f6648c, mr.f10680c);
        ms0 ms0VarC = ms0.c(context, 22);
        es0 es0Var = (es0) mt1VarA7.zzb();
        Bundle bundle = qvVar.f12171a;
        fj fjVarH = es0Var.a(r41.f(bundle), cs0.GET_SIGNALS).f(new ps0(ms0VarC, 0)).h(new bs(9, hxVar2, qvVar));
        bs0 bs0VarQ = ((es0) fjVarH.f8026f).a(fjVarH.q(), cs0.JS_SIGNALS).h(zrVarA).q();
        qs0 qs0Var2 = (qs0) mt1VarA.zzb();
        qs0Var2.b(bundle.getStringArrayList("ad_types"));
        qs0Var2.d(bundle.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS));
        yv0.N(bs0VarQ, qs0Var2, ms0VarC, true);
        if (((Boolean) cn.j.o()).booleanValue()) {
            dl0 dl0Var = this.f14212c;
            Objects.requireNonNull(dl0Var);
            bs0VarQ.a(new vh0(dl0Var, 0), this.f14211b);
        }
        return bs0VarQ;
    }

    public final void n4(ListenableFuture listenableFuture, nv nvVar, qv qvVar) {
        q91 q91VarT = r41.T(listenableFuture, new o30(7), ky.f9963a);
        u50 u50Var = new u50(6, this, qvVar, nvVar);
        q91VarT.a(new ka1(0, q91VarT, u50Var), ky.f9970h);
    }

    public final synchronized th0 o4(String str) {
        Iterator it = this.f14214e.iterator();
        while (it.hasNext()) {
            th0 th0Var = (th0) it.next();
            if (th0Var.f13259c.equals(str)) {
                it.remove();
                return th0Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void v2(qv qvVar, nv nvVar) {
        Bundle bundle;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && (bundle = qvVar.I) != null) {
            u7.k.C.f33316k.getClass();
            bundle.putLong("service-connected", System.currentTimeMillis());
        }
        bs0 bs0VarI4 = i4(qvVar, Binder.getCallingUid());
        n4(bs0VarI4, nvVar, qvVar);
        if (((Boolean) cn.f6934i.o()).booleanValue()) {
            dl0 dl0Var = this.f14212c;
            Objects.requireNonNull(dl0Var);
            bs0VarI4.a(new vh0(dl0Var, 1), this.f14211b);
        }
    }
}
