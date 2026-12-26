package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pj0 implements bj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11666a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11670e;

    public pj0(Context context, a8.a aVar, y20 y20Var, jy jyVar) {
        this.f11667b = context;
        this.f11669d = aVar;
        this.f11668c = y20Var;
        this.f11670e = jyVar;
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final Object a(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws mk0, uq0 {
        View view;
        int i4 = this.f11666a;
        Object obj = this.f11668c;
        Object obj2 = null;
        switch (i4) {
            case 0:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15102m9)).booleanValue() && hq0Var.g0) {
                    try {
                        qs qsVar = (qs) this.f11670e;
                        Parcel parcelZ1 = qsVar.z1(qsVar.g1(), 1);
                        e9.a aVarZ1 = e9.b.z1(parcelZ1.readStrongBinder());
                        parcelZ1.recycle();
                        view = (View) e9.b.G1(aVarZ1);
                        qs qsVar2 = (qs) this.f11670e;
                        Parcel parcelZ2 = qsVar2.z1(qsVar2.g1(), 2);
                        ClassLoader classLoader = vh.f13893a;
                        boolean z2 = parcelZ2.readInt() != 0;
                        parcelZ2.recycle();
                        if (view == null) {
                            throw new uq0(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                        }
                        if (z2) {
                            try {
                                view = (View) r41.T(na1.f10830b, new v50(6, this, view, hq0Var), ky.f9968f).get();
                            } catch (InterruptedException | ExecutionException e10) {
                                throw new uq0(e10);
                            }
                        }
                    } catch (RemoteException e11) {
                        throw new uq0(e11);
                    }
                    break;
                } else {
                    view = (View) this.f11669d;
                }
                v20 v20Var = (v20) obj;
                zq0 zq0Var = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                hx hxVar = new hx(view, (u00) null, new ry0(yi0Var, 24), (iq0) hq0Var.f8766u.get(0));
                q20 q20Var = v20Var.f13754d;
                v20 v20Var2 = v20Var.f13756e;
                u20 u20Var = new u20(q20Var, v20Var2, zq0Var, hxVar);
                ((t90) u20Var.M0.zzb()).A1(view);
                ((sj0) yi0Var.f14878c).j4(new yk0((i70) u20Var.f13437y0.zzb(), (u90) u20Var.E0.zzb(), (s70) u20Var.B0.zzb(), (y70) u20Var.f13436x0.zzb(), u20Var.T(), (z80) v20Var2.U.zzb(), (i80) u20Var.H0.zzb(), (ca0) u20Var.I0.zzb(), (w80) u20Var.J0.zzb(), (q70) u20Var.K0.zzb()));
                return u20Var.U();
            case 1:
                zq0 zq0Var2 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                oa0 oa0Var = new oa0(28, new zq0(24, this, yi0Var, hq0Var, false), obj2);
                y20 y20Var = (y20) obj;
                q20 q20Var2 = y20Var.f14722b;
                y20 y20Var2 = y20Var.f14723c;
                x20 x20Var = new x20(q20Var2, y20Var2, zq0Var2, oa0Var);
                ((w70) x20Var.f14397s0.zzb()).r1(new v30((ar0) yi0Var.f14877b, 0), (Executor) this.f11670e);
                ((sj0) yi0Var.f14878c).j4(new bl0((i70) x20Var.A0.zzb(), (u90) x20Var.D0.zzb(), (s70) x20Var.f14401w0.zzb(), (y70) x20Var.f14404z0.zzb(), (a80) x20Var.E0.zzb(), (z80) y20Var2.S.zzb(), (i80) x20Var.G0.zzb(), (ca0) x20Var.H0.zzb(), (w80) x20Var.I0.zzb(), (q70) x20Var.K0.zzb()));
                return x20Var.T();
            default:
                ArrayList arrayList = ((rq0) nq0Var.f10970a.f8039b).f12494h;
                if (!arrayList.contains(Integer.toString(6))) {
                    throw new mk0(2, "Unified must be used for RTB.");
                }
                ib0 ib0VarL = ib0.l((us) this.f11669d);
                if (!arrayList.contains(Integer.toString(ib0VarL.q()))) {
                    throw new mk0(1, "No corresponding native ad listener");
                }
                o20 o20Var = (o20) obj;
                zq0 zq0Var3 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                wy0 wy0Var = new wy0(ib0VarL, 21);
                zq0 zq0Var4 = new zq0((ss) null, (rs) null, (us) this.f11669d);
                q20 q20Var3 = o20Var.f11114b;
                o20 o20Var2 = o20Var.f11115c;
                y50 y50Var = new y50(zq0Var3, 0);
                ha0 ha0Var = new ha0(3);
                y50 y50Var2 = new y50(zq0Var3, 3);
                mt1 mt1Var = o20Var2.f11120h;
                hi hiVar = q20Var3.I0;
                mt1 mt1VarA = mt1.a(new y60(mt1Var, y50Var, ha0Var, y50Var2, q20Var3.f11845f, q20Var3.f11856m, q20Var3.R));
                mt1 mt1VarA2 = mt1.a(new m60(mt1VarA, 8));
                int i10 = st1.f12923c;
                ArrayList arrayList2 = new ArrayList(1);
                ArrayList arrayList3 = new ArrayList(2);
                arrayList3.add(o20Var2.f11128q);
                arrayList3.add(o20Var2.f11129r);
                arrayList2.add(mt1VarA2);
                mt1 mt1VarA3 = mt1.a(new j70(new st1(arrayList2, arrayList3), 3));
                mt1 mt1VarA4 = mt1.a(s80.f12723e);
                mt1 mt1Var2 = q20Var3.f11839c;
                mt1 mt1VarA5 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 4));
                y50 y50Var3 = new y50(zq0Var3, 2);
                e20 e20Var = q20Var3.f11847g;
                mt1 mt1VarA6 = mt1.a(new x30(q20Var3.O, q20Var3.N, y50Var, y50Var3, mt1.a(new x30(e20Var, q20Var3.G, mt1.a(new j30(e20Var, 24)), mt1.a(r41.G), q20Var3.G0, q20Var3.f11841d)), o20Var2.f11117e));
                ha0 ha0Var2 = new ha0(5);
                mt1 mt1VarA7 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 9));
                mt1 mt1VarA8 = mt1.a(s80.f12724f);
                xa0 xa0Var = new xa0(mt1VarA8, 3);
                ArrayList arrayList4 = new ArrayList(2);
                ArrayList arrayList5 = new ArrayList(1);
                arrayList5.add(o20Var2.f11134w);
                arrayList4.add(mt1VarA7);
                arrayList4.add(xa0Var);
                mt1 mt1VarA9 = mt1.a(new fx(new st1(arrayList4, arrayList5), y50Var, y50Var2, 5));
                mt1 mt1VarA10 = mt1.a(new q30(y50Var2, 8));
                mt1 mt1VarA11 = mt1.a(new f40(q20Var3.f11847g, q20Var3.f11839c, q20Var3.f11841d, y50Var2, y50Var, o20Var2.f11124m, mt1VarA6, ha0Var2, ha0Var, q20Var3.K, o20Var2.f11125n, o20Var2.f11117e, o20Var2.f11133v, mt1VarA9, mt1VarA10, o20Var2.f11122k));
                h20 h20Var = new h20(mt1VarA11, 24);
                m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var3.f11838b0, 0)), 12);
                ArrayList arrayList6 = new ArrayList(4);
                ArrayList arrayList7 = new ArrayList(2);
                arrayList6.add(o20Var2.f11130s);
                arrayList7.add(o20Var2.f11131t);
                arrayList7.add(o20Var2.f11132u);
                arrayList6.add(mt1VarA5);
                arrayList6.add(h20Var);
                arrayList6.add(m60Var);
                mt1 mt1VarA12 = mt1.a(new j70(new st1(arrayList6, arrayList7), 4));
                mt1 mt1VarA13 = mt1.a(new y60(q20Var3.f11847g, q20Var3.F0, q20Var3.f11856m, y50Var2, y50Var, q20Var3.M, iz.f9214k));
                mt1 mt1VarA14 = mt1.a(new m60(mt1VarA13, 5));
                mt1 mt1VarA15 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 3));
                mt1 mt1Var3 = q20Var3.B0;
                g70 g70Var = o20Var2.f11116d;
                mt1 mt1VarA16 = mt1.a(new m60(mt1.a(new d50(mt1Var3, g70Var, 1)), 3));
                h20 h20Var2 = new h20(mt1VarA11, 23);
                ArrayList arrayList8 = new ArrayList(5);
                ArrayList arrayList9 = new ArrayList(3);
                arrayList8.add(o20Var2.f11135x);
                arrayList8.add(o20Var2.f11136y);
                arrayList9.add(o20Var2.f11137z);
                arrayList9.add(o20Var2.A);
                arrayList8.add(mt1VarA14);
                arrayList8.add(mt1VarA15);
                arrayList9.add(mt1VarA16);
                arrayList8.add(h20Var2);
                mt1 mt1VarA17 = mt1.a(new j70(new st1(arrayList8, arrayList9), 0));
                int i11 = 6;
                mt1 mt1VarA18 = mt1.a(new m60(mt1VarA13, i11));
                mt1 mt1VarA19 = mt1.a(new m60(mt1VarA, 7));
                mt1 mt1VarA20 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, i11));
                mt1 mt1VarA21 = mt1.a(new j30(o20Var2.f11119g, 14));
                h20 h20Var3 = new h20(mt1VarA9, 12);
                h20 h20Var4 = new h20(mt1VarA11, 26);
                ArrayList arrayList10 = new ArrayList(8);
                ArrayList arrayList11 = new ArrayList(2);
                arrayList10.add(o20Var2.B);
                arrayList10.add(o20Var2.C);
                arrayList11.add(o20Var2.D);
                arrayList11.add(o20Var2.E);
                arrayList10.add(mt1VarA18);
                arrayList10.add(mt1VarA19);
                arrayList10.add(mt1VarA20);
                arrayList10.add(mt1VarA21);
                arrayList10.add(h20Var3);
                arrayList10.add(h20Var4);
                mt1 mt1VarA22 = mt1.a(new j70(new st1(arrayList10, arrayList11), 2));
                h20 h20Var5 = new h20(mt1VarA11, 29);
                ArrayList arrayList12 = new ArrayList(1);
                ArrayList arrayList13 = new ArrayList(1);
                arrayList13.add(o20Var2.F);
                arrayList12.add(h20Var5);
                mt1 mt1VarA23 = mt1.a(new j70(new st1(arrayList12, arrayList13), 19));
                h20 h20Var6 = new h20(mt1.a(new z30(y50Var, q20Var3.O, 1)), 22);
                ArrayList arrayList14 = new ArrayList(1);
                new ArrayList(1).add(o20Var2.G);
                arrayList14.add(h20Var6);
                mt1 mt1VarA24 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 10));
                ArrayList arrayList15 = new ArrayList(1);
                ArrayList arrayList16 = new ArrayList(1);
                arrayList16.add(o20Var2.H);
                arrayList15.add(mt1VarA24);
                mt1 mt1VarA25 = mt1.a(new j70(new st1(arrayList15, arrayList16), 20));
                mt1 mt1VarA26 = mt1.a(new m60(mt1VarA, 9));
                h20 h20Var7 = new h20(mt1VarA11, 27);
                ArrayList arrayList17 = new ArrayList(7);
                ArrayList arrayList18 = new ArrayList(4);
                arrayList17.add(o20Var2.I);
                arrayList18.add(o20Var2.J);
                arrayList17.add(o20Var2.K);
                arrayList17.add(o20Var2.L);
                arrayList18.add(o20Var2.M);
                arrayList18.add(o20Var2.N);
                arrayList18.add(o20Var2.O);
                arrayList17.add(o20Var2.P);
                arrayList17.add(o20Var2.Q);
                arrayList17.add(mt1VarA26);
                arrayList17.add(h20Var7);
                mt1 mt1VarA27 = mt1.a(new j70(new st1(arrayList17, arrayList18), 5));
                m60 m60Var2 = new m60(mt1.a(new h20(mt1VarA12, 11)), 1);
                mt1 mt1VarA28 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 8));
                ArrayList arrayList19 = new ArrayList(2);
                ArrayList arrayList20 = new ArrayList(1);
                arrayList20.add(o20Var2.S);
                arrayList19.add(m60Var2);
                arrayList19.add(mt1VarA28);
                mt1 mt1VarA29 = mt1.a(new j70(new st1(arrayList19, arrayList20), 9));
                q30 q30Var = new q30(wy0Var, 13);
                ox oxVar = new ox(new ab0(q30Var, 1), mt1Var2, 15);
                ArrayList arrayList21 = new ArrayList(1);
                ArrayList arrayList22 = new ArrayList(1);
                arrayList22.add(o20Var2.T);
                arrayList21.add(oxVar);
                mt1 mt1VarA30 = mt1.a(new j70(new st1(arrayList21, arrayList22), 24));
                mt1 mt1VarA31 = mt1.a(new m60(mt1VarA13, 4));
                hc0 hc0Var = new hc0(zq0Var4, 0);
                hc0 hc0Var2 = new hc0(zq0Var4, 1);
                int i12 = 2;
                hc0 hc0Var3 = new hc0(zq0Var4, i12);
                mt1 mt1VarA32 = mt1.a(new m60(mt1VarA13, i12));
                h20 h20Var8 = new h20(mt1VarA11, 28);
                ArrayList arrayList23 = new ArrayList(2);
                ArrayList arrayList24 = new ArrayList(1);
                arrayList24.add(o20Var2.f11113a0);
                arrayList23.add(mt1VarA32);
                arrayList23.add(h20Var8);
                mt1 mt1VarA33 = mt1.a(new d60(hc0Var, hc0Var2, hc0Var3, mt1VarA22, mt1.a(new j70(new st1(arrayList23, arrayList24), 10)), mt1VarA17, mt1VarA25, o20Var2.f11120h, y50Var, q20Var3.f11848h, g70Var));
                xa0 xa0Var2 = new xa0(mt1VarA33, 6);
                ArrayList arrayList25 = new ArrayList(1);
                ArrayList arrayList26 = new ArrayList(1);
                arrayList25.add(mt1VarA31);
                arrayList26.add(xa0Var2);
                mt1 mt1VarA34 = mt1.a(new j70(new st1(arrayList25, arrayList26), 13));
                mt1 mt1VarA35 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 5));
                h20 h20Var9 = new h20(mt1VarA11, 25);
                ArrayList arrayList27 = new ArrayList(2);
                ArrayList arrayList28 = new ArrayList(1);
                arrayList28.add(o20Var2.U);
                arrayList27.add(mt1VarA35);
                arrayList27.add(h20Var9);
                j70 j70Var = new j70(new st1(arrayList27, arrayList28), 1);
                mt1 mt1VarA36 = mt1.a(new m60(mt1VarA13, 0));
                ArrayList arrayList29 = new ArrayList(1);
                List list = Collections.EMPTY_LIST;
                arrayList29.add(mt1VarA36);
                mt1 mt1VarA37 = mt1.a(new fx(j70Var, new st1(arrayList29, list), q20Var3.f11841d, 4));
                y50 y50Var4 = new y50(zq0Var3, 1);
                j50 j50Var = new j50(y50Var, y50Var4, o20Var2.f11121i, y50Var3, o20Var2.f11118f);
                ArrayList arrayList30 = new ArrayList(1);
                ArrayList arrayList31 = new ArrayList(1);
                arrayList31.add(o20Var2.W);
                arrayList30.add(o20Var2.X);
                st1 st1Var = new st1(arrayList30, arrayList31);
                int i13 = 6;
                d60 d60Var = new d60(y50Var2, y50Var, mt1VarA3, mt1VarA27, o20Var2.V, j50Var, mt1VarA4, new j70(st1Var, i13), mt1VarA23, mt1VarA10, q20Var3.f11865q0);
                xa0 xa0Var3 = new xa0(mt1VarA33, 5);
                mt1 mt1VarA38 = mt1.a(new q40(y50Var, 1));
                ha0 ha0Var3 = new ha0(i13);
                ha0 ha0Var4 = new ha0(7);
                mt1 mt1VarA39 = mt1.a(new q30(new ab0(q30Var, 0), 12));
                b20 b20Var = q20Var3.G;
                mt1 mt1Var4 = q20Var3.f11839c;
                sb0 sb0Var = new sb0(b20Var, g70Var, mt1VarA38, q30Var, ha0Var3, ha0Var4, mt1Var4, mt1VarA39);
                mn0 mn0Var = new mn0();
                mt1 mt1VarA40 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 1));
                mt1 mt1VarA41 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 0));
                mt1 mt1VarA42 = mt1.a(new mm((rt1) y50Var4, (rt1) mn0Var, (rt1) q30Var, (rt1) q20Var3.f11856m, 9));
                mt1 mt1VarA43 = mt1.a(new ox(mn0Var, q30Var, 17));
                e20 e20Var2 = q20Var3.f11847g;
                mn0.a(mn0Var, mt1.a(new fb0(d60Var, mt1Var4, q30Var, xa0Var3, sb0Var, mt1VarA38, o20Var2.j, mt1VarA40, mt1VarA41, mt1VarA42, mt1VarA43, mt1.a(new mm(e20Var2, q30Var, sb0Var, mn0Var, 8)), new nb0(e20Var2, g70Var), q20Var3.K, q20Var3.f11848h, e20Var2, mt1VarA39, mt1VarA8, q20Var3.P0)));
                ((sj0) yi0Var.f14878c).j4(new yk0((i70) mt1VarA17.zzb(), (u90) mt1VarA25.zzb(), (s70) mt1VarA22.zzb(), (y70) mt1VarA12.zzb(), (a80) mt1VarA27.zzb(), (z80) o20Var2.R.zzb(), (i80) mt1VarA29.zzb(), (ca0) mt1VarA30.zzb(), (w80) mt1VarA34.zzb(), (q70) mt1VarA37.zzb()));
                return (db0) mn0Var.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final void b(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws uq0 {
        switch (this.f11666a) {
            case 0:
                try {
                    Object obj = yi0Var.f14877b;
                    IInterface iInterface = yi0Var.f14878c;
                    qt qtVar = (qt) obj;
                    String str = hq0Var.Z;
                    JSONObject jSONObject = hq0Var.f8768v;
                    qtVar.K2(str);
                    boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15102m9)).booleanValue();
                    Context context = this.f11667b;
                    if (zBooleanValue && hq0Var.g0) {
                        String str2 = hq0Var.U;
                        String string = jSONObject.toString();
                        rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
                        qtVar.j1(str2, string, rq0Var.f12490d, new e9.b(context), new oj0(this, yi0Var), (ps) iInterface, rq0Var.f12492f);
                        return;
                    }
                    String str3 = hq0Var.U;
                    String string2 = jSONObject.toString();
                    rq0 rq0Var2 = (rq0) nq0Var.f10970a.f8039b;
                    qtVar.F1(str3, string2, rq0Var2.f12490d, new e9.b(context), new oj0(this, yi0Var), (ps) iInterface, rq0Var2.f12492f);
                    return;
                } catch (RemoteException e10) {
                    throw new uq0(e10);
                }
            case 1:
                ar0 ar0Var = (ar0) yi0Var.f14877b;
                rq0 rq0Var3 = (rq0) nq0Var.f10970a.f8039b;
                String string3 = hq0Var.f8768v.toString();
                String strY = kb.a2.y(hq0Var.f8762s);
                Context context2 = this.f11667b;
                ps psVar = (ps) yi0Var.f14878c;
                try {
                    ar0Var.f6316a.G2(new e9.b(context2), rq0Var3.f12490d, string3, strY, psVar);
                    return;
                } catch (Throwable th2) {
                    throw new uq0(th2);
                }
            default:
                try {
                    Object obj2 = yi0Var.f14877b;
                    IInterface iInterface2 = yi0Var.f14878c;
                    qt qtVar2 = (qt) obj2;
                    String str4 = hq0Var.Z;
                    JSONObject jSONObject2 = hq0Var.f8768v;
                    qtVar2.K2(str4);
                    int i4 = ((a8.a) this.f11670e).f276c;
                    int iIntValue = ((Integer) v7.r.f34166e.f34169c.a(yl.A2)).intValue();
                    Context context3 = this.f11667b;
                    if (i4 < iIntValue) {
                        qtVar2.d2(hq0Var.U, jSONObject2.toString(), ((rq0) nq0Var.f10970a.f8039b).f12490d, new e9.b(context3), new ak0(this, yi0Var), (ps) iInterface2);
                        return;
                    }
                    String str5 = hq0Var.U;
                    String string4 = jSONObject2.toString();
                    rq0 rq0Var4 = (rq0) nq0Var.f10970a.f8039b;
                    qtVar2.f2(str5, string4, rq0Var4.f12490d, new e9.b(context3), new ak0(this, yi0Var), (ps) iInterface2, rq0Var4.j);
                    return;
                } catch (RemoteException e11) {
                    throw new uq0(e11);
                }
        }
    }

    public pj0(Context context, o20 o20Var, a8.a aVar) {
        this.f11667b = context;
        this.f11668c = o20Var;
        this.f11670e = aVar;
    }

    public pj0(Context context, v20 v20Var) {
        this.f11667b = context;
        this.f11668c = v20Var;
    }
}
