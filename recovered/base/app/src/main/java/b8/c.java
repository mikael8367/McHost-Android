package b8;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.jg0;
import com.google.android.gms.internal.ads.qe0;
import com.google.android.gms.internal.ads.sw;
import com.google.android.gms.internal.ads.y7;
import com.google.android.gms.internal.ads.yw;
import com.google.android.gms.internal.ads.zq;
import com.google.android.gms.internal.consent_sdk.e7;
import com.google.android.gms.internal.measurement.r1;
import com.google.android.gms.internal.measurement.t9;
import com.google.android.gms.internal.measurement.u9;
import com.google.android.gms.internal.measurement.v6;
import com.google.android.gms.internal.measurement.v9;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import da.e;
import da.g;
import h8.v;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import l.j;
import l.k;
import p7.f;
import w8.z;
import x9.a4;
import x9.b4;
import x9.c3;
import x9.e0;
import x9.e4;
import x9.g4;
import x9.h0;
import x9.j1;
import x9.k2;
import x9.l0;
import x9.m;
import x9.p1;
import x9.q;
import x9.r3;
import x9.s3;
import x9.t0;
import x9.t3;
import x9.u;
import x9.v2;
import x9.w2;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2196e;

    public /* synthetic */ c(int i4, Object obj, Object obj2, Object obj3, Object obj4, boolean z2) {
        this.f2192a = i4;
        this.f2196e = obj;
        this.f2194c = obj2;
        this.f2193b = obj3;
        this.f2195d = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:113:0x03f6 A[LOOP:1: B:111:0x03f0->B:113:0x03f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0446 A[Catch: r1 -> 0x04ae, LOOP:2: B:116:0x043c->B:118:0x0446, LOOP_END, TryCatch #5 {r1 -> 0x04ae, blocks: (B:115:0x042f, B:116:0x043c, B:118:0x0446, B:119:0x047c, B:121:0x0497), top: B:187:0x042f }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0497 A[Catch: r1 -> 0x04ae, TRY_LEAVE, TryCatch #5 {r1 -> 0x04ae, blocks: (B:115:0x042f, B:116:0x043c, B:118:0x0446, B:119:0x047c, B:121:0x0497), top: B:187:0x042f }] */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        r3 r3Var;
        t9 t9Var;
        int i4;
        long jElapsedRealtime;
        switch (this.f2192a) {
            case 0:
                b bVar = (b) this.f2196e;
                f fVar = (f) this.f2195d;
                Context context = (Context) this.f2194c;
                try {
                    new zq(context, (String) this.f2193b).c(fVar.f29738a, bVar);
                    return;
                } catch (IllegalStateException e10) {
                    dv.a(context).b("InterstitialAd.load", e10);
                    return;
                }
            case 1:
                ((Activity) this.f2194c).startActivityForResult(we.c.n((String) this.f2193b, (String) this.f2195d, (HashMap) this.f2196e), 0);
                return;
            case 2:
                ea.f fVar2 = (ea.f) this.f2194c;
                String str = (String) this.f2193b;
                String str2 = (String) this.f2195d;
                Bundle bundle2 = (Bundle) this.f2196e;
                try {
                    g gVar = (g) fVar2.f20773b.f20820k;
                    if (gVar == null) {
                        return;
                    }
                    ((e) gVar).i4(fVar2.f20772a.getPackageName(), str, str2, bundle2, fVar2.f20775d);
                    return;
                } catch (DeadObjectException e11) {
                    Log.e("HsdpClientImpl", "hsdpService is dead", e11);
                    return;
                } catch (RemoteException e12) {
                    Log.e("HsdpClientImpl", "Failed to call hsdpService.show", e12);
                    return;
                }
            case 3:
                v vVar = (v) this.f2194c;
                qe0 qe0Var = (qe0) this.f2193b;
                ArrayDeque arrayDeque = (ArrayDeque) this.f2195d;
                ArrayDeque arrayDeque2 = (ArrayDeque) this.f2196e;
                vVar.d(qe0Var, arrayDeque, "to");
                vVar.d(qe0Var, arrayDeque2, "of");
                return;
            case 4:
                l.g gVar2 = (l.g) ((xc.c) this.f2196e).f35910b;
                k kVar = (k) this.f2193b;
                l.f fVar3 = (l.f) this.f2194c;
                if (fVar3 != null) {
                    gVar2.V = true;
                    fVar3.f26146b.c(false);
                    gVar2.V = false;
                }
                if (kVar.isEnabled() && kVar.hasSubMenu()) {
                    ((j) this.f2195d).p(kVar, null, 4);
                    return;
                }
                return;
            case 5:
                b bVar2 = (b) this.f2196e;
                f fVar4 = (f) this.f2195d;
                Context context2 = (Context) this.f2194c;
                try {
                    new sw(context2, (String) this.f2193b).c(fVar4.f29738a, bVar2);
                    return;
                } catch (IllegalStateException e13) {
                    dv.a(context2).b("RewardedAd.load", e13);
                    return;
                }
            case 6:
                jg0 jg0Var = (jg0) this.f2196e;
                f fVar5 = (f) this.f2195d;
                Context context3 = (Context) this.f2194c;
                try {
                    new yw(context3, (String) this.f2193b).b(fVar5.f29738a, jg0Var);
                    return;
                } catch (IllegalStateException e14) {
                    dv.a(context3).b("RewardedInterstitialAd.load", e14);
                    return;
                }
            case 7:
                jg0 jg0Var2 = (jg0) this.f2196e;
                f fVar6 = (f) this.f2195d;
                Context context4 = (Context) this.f2194c;
                try {
                    new y7(context4, (String) this.f2193b, fVar6.f29738a, jg0Var2).b();
                    return;
                } catch (IllegalStateException e15) {
                    dv.a(context4).b("AppOpenAd.load", e15);
                    return;
                }
            case 8:
                p1 p1Var = (p1) this.f2194c;
                String str3 = (String) this.f2193b;
                s3 s3Var = (s3) this.f2195d;
                l0 l0Var = (l0) this.f2196e;
                z3 z3Var = p1Var.f35676a;
                z3Var.V();
                z3Var.h().x();
                z3Var.l0();
                m mVar = z3Var.f35878c;
                z3.T(mVar);
                Object obj = null;
                List<a4> listD = mVar.D(str3, s3Var, ((Integer) e0.B.a(null)).intValue());
                ArrayList arrayList = new ArrayList();
                for (a4 a4Var : listD) {
                    String str4 = a4Var.f35367c;
                    long j = a4Var.f35372h;
                    long j10 = a4Var.f35365a;
                    if (z3Var.s(str3, str4)) {
                        int i10 = a4Var.f35373i;
                        if (i10 > 0) {
                            if (i10 <= ((Integer) e0.f35506z.a(obj)).intValue()) {
                                long jMin = Math.min(((Long) e0.f35502x.a(obj)).longValue() * (1 << (i10 - 1)), ((Long) e0.f35504y.a(obj)).longValue());
                                z3Var.f().getClass();
                                if (System.currentTimeMillis() >= jMin + j) {
                                    bundle = new Bundle();
                                    for (Map.Entry entry : a4Var.f35368d.entrySet()) {
                                        bundle.putString((String) entry.getKey(), (String) entry.getValue());
                                    }
                                    long j11 = a4Var.f35365a;
                                    u9 u9Var = a4Var.f35366b;
                                    r3Var = new r3(j11, u9Var.a(), a4Var.f35367c, bundle, a4Var.f35369e.f35701a, a4Var.f35371g, "");
                                    try {
                                        t9Var = (t9) b4.k0(u9.A(), r3Var.f35727b);
                                        for (i4 = 0; i4 < ((u9) t9Var.f17106b).u(); i4++) {
                                            v9 v9Var = (v9) ((u9) t9Var.f17106b).v(i4).k();
                                            z3Var.f().getClass();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            v9Var.c();
                                            ((w9) v9Var.f17106b).j0(jCurrentTimeMillis);
                                            t9Var.c();
                                            ((u9) t9Var.f17106b).C(i4, (w9) v9Var.f());
                                        }
                                        r3Var.f35727b = ((u9) t9Var.f()).a();
                                        if (Log.isLoggable(z3Var.c().J(), 2)) {
                                            b4 b4Var = z3Var.C;
                                            z3.T(b4Var);
                                            r3Var.C = b4Var.a0((u9) t9Var.f());
                                        }
                                        arrayList.add(r3Var);
                                    } catch (r1 unused) {
                                        z3Var.c().E.f(str3, "Failed to parse queued batch. appId");
                                    }
                                }
                            }
                            z3Var.c().J.h("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str3, Long.valueOf(j10), Long.valueOf(j));
                        } else {
                            bundle = new Bundle();
                            while (r8.hasNext()) {
                                bundle.putString((String) entry.getKey(), (String) entry.getValue());
                            }
                            long j12 = a4Var.f35365a;
                            u9 u9Var2 = a4Var.f35366b;
                            r3Var = new r3(j12, u9Var2.a(), a4Var.f35367c, bundle, a4Var.f35369e.f35701a, a4Var.f35371g, "");
                            t9Var = (t9) b4.k0(u9.A(), r3Var.f35727b);
                            while (i4 < ((u9) t9Var.f17106b).u()) {
                                v9 v9Var2 = (v9) ((u9) t9Var.f17106b).v(i4).k();
                                z3Var.f().getClass();
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                v9Var2.c();
                                ((w9) v9Var2.f17106b).j0(jCurrentTimeMillis2);
                                t9Var.c();
                                ((u9) t9Var.f17106b).C(i4, (w9) v9Var2.f());
                            }
                            r3Var.f35727b = ((u9) t9Var.f()).a();
                            if (Log.isLoggable(z3Var.c().J(), 2)) {
                                b4 b4Var2 = z3Var.C;
                                z3.T(b4Var2);
                                r3Var.C = b4Var2.a0((u9) t9Var.f());
                            }
                            arrayList.add(r3Var);
                        }
                        obj = null;
                    } else {
                        z3Var.c().J.h("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str3, Long.valueOf(j10), a4Var.f35367c);
                    }
                }
                try {
                    l0Var.H2(new t3(arrayList));
                    z3Var.c().J.g("[sgtm] Sending queued upload batches to client. appId, count", str3, Integer.valueOf(arrayList.size()));
                    return;
                } catch (RemoteException e16) {
                    z3Var.c().f35750f.g("[sgtm] Failed to return upload batches for app", str3, e16);
                    return;
                }
            case 9:
                c3 c3VarO = ((AppMeasurementDynamiteService) this.f2196e).f18181a.o();
                v6 v6Var = (v6) this.f2194c;
                u uVar = (u) this.f2195d;
                String str5 = (String) this.f2193b;
                c3VarO.x();
                c3VarO.y();
                j1 j1Var = (j1) c3VarO.f20791a;
                e4 e4Var = j1Var.E;
                j1.j(e4Var);
                if (v8.f.f34210b.d(((j1) e4Var.f20791a).f35593a, 12451000) == 0) {
                    c3VarO.N(new c(13, c3VarO, uVar, str5, v6Var, false));
                    return;
                }
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.e("Not bundling data. Service unavailable or out of date");
                e4 e4Var2 = j1Var.E;
                j1.j(e4Var2);
                e4Var2.o0(v6Var, new byte[0]);
                return;
            case 10:
                p1 p1Var2 = (p1) this.f2194c;
                Bundle bundle3 = (Bundle) this.f2195d;
                String str6 = (String) this.f2193b;
                g4 g4Var = (g4) this.f2196e;
                z3 z3Var2 = p1Var2.f35676a;
                if (bundle3.isEmpty()) {
                    m mVar2 = z3Var2.f35878c;
                    z3.T(mVar2);
                    mVar2.x();
                    mVar2.y();
                    try {
                        mVar2.q0().execSQL("delete from default_event_params where app_id=?", new String[]{str6});
                        return;
                    } catch (SQLiteException e17) {
                        t0 t0Var2 = ((j1) mVar2.f20791a).f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.f(e17, "Error clearing default event params");
                        return;
                    }
                }
                m mVar3 = z3Var2.f35878c;
                z3.T(mVar3);
                j1 j1Var2 = (j1) mVar3.f20791a;
                mVar3.x();
                mVar3.y();
                q qVar = new q((j1) mVar3.f20791a, "", str6, "dep", 0L, 0L, 0L, bundle3);
                b4 b4Var3 = mVar3.f35702b.C;
                z3.T(b4Var3);
                byte[] bArrA = b4Var3.Z(qVar).a();
                t0 t0Var3 = j1Var2.f35599f;
                j1.l(t0Var3);
                t0Var3.J.g("Saving default event parameters, appId, data size", str6, Integer.valueOf(bArrA.length));
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str6);
                contentValues.put("parameters", bArrA);
                try {
                    if (mVar3.q0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        j1.l(t0Var3);
                        t0Var3.f35750f.f(t0.G(str6), "Failed to insert default event parameters (got -1). appId");
                    }
                } catch (SQLiteException e18) {
                    j1.l(t0Var3);
                    t0Var3.f35750f.g("Error storing default event parameters. appId", t0.G(str6), e18);
                }
                m mVar4 = z3Var2.f35878c;
                z3.T(mVar4);
                long j13 = g4Var.Z;
                try {
                    if (mVar4.W("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str6, String.valueOf(j13)}, 0L) <= 0 && mVar4.W("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str6, String.valueOf(j13)}, 0L) > 0) {
                        m mVar5 = z3Var2.f35878c;
                        z3.T(mVar5);
                        mVar5.S(str6, Long.valueOf(j13), null, bundle3);
                        return;
                    }
                    return;
                } catch (SQLiteException e19) {
                    t0 t0Var4 = ((j1) mVar4.f20791a).f35599f;
                    j1.l(t0Var4);
                    t0Var4.f35750f.f(e19, "Error checking backfill conditions");
                    return;
                }
            case 11:
                String str7 = (String) this.f2193b;
                String str8 = (String) this.f2195d;
                c3 c3VarO2 = ((j1) ((k2) this.f2196e).f20791a).o();
                AtomicReference atomicReference = (AtomicReference) this.f2194c;
                c3VarO2.x();
                c3VarO2.y();
                c3VarO2.N(new e7(c3VarO2, (Serializable) atomicReference, str7, (Object) str8, (Object) c3VarO2.P(false), 3));
                return;
            case 12:
                c3 c3VarO3 = ((AppMeasurementDynamiteService) this.f2196e).f18181a.o();
                v6 v6Var2 = (v6) this.f2194c;
                String str9 = (String) this.f2193b;
                String str10 = (String) this.f2195d;
                c3VarO3.x();
                c3VarO3.y();
                c3VarO3.N(new e7(c3VarO3, (Serializable) str9, str10, (Object) c3VarO3.P(false), (Object) v6Var2, 4));
                return;
            case 13:
                v6 v6Var3 = (v6) this.f2195d;
                c3 c3Var = (c3) this.f2196e;
                byte[] bArrZ2 = null;
                try {
                    try {
                        h0 h0Var = c3Var.f35411d;
                        if (h0Var != null) {
                            bArrZ2 = h0Var.Z2((String) this.f2193b, (u) this.f2194c);
                            c3Var.M();
                            e4 e4Var3 = ((j1) c3Var.f20791a).E;
                            j1.j(e4Var3);
                            e4Var3.o0(v6Var3, bArrZ2);
                            return;
                        }
                        j1 j1Var3 = (j1) c3Var.f20791a;
                        t0 t0Var5 = j1Var3.f35599f;
                        j1.l(t0Var5);
                        t0Var5.f35750f.e("Discarding data. Failed to send event to service to bundle");
                        e4 e4Var4 = j1Var3.E;
                        j1.j(e4Var4);
                        e4Var4.o0(v6Var3, null);
                        return;
                    } catch (Throwable th2) {
                        e4 e4Var5 = ((j1) c3Var.f20791a).E;
                        j1.j(e4Var5);
                        e4Var5.o0(v6Var3, null);
                        throw th2;
                    }
                } catch (RemoteException e20) {
                    t0 t0Var6 = ((j1) c3Var.f20791a).f35599f;
                    j1.l(t0Var6);
                    t0Var6.f35750f.f(e20, "Failed to send event to the service to bundle");
                }
                break;
            case 14:
                c3 c3Var2 = (c3) this.f2194c;
                AtomicReference atomicReference2 = (AtomicReference) this.f2193b;
                g4 g4Var2 = (g4) this.f2195d;
                Bundle bundle4 = (Bundle) this.f2196e;
                synchronized (atomicReference2) {
                    try {
                        h0 h0Var2 = c3Var2.f35411d;
                        if (h0Var2 != null) {
                            h0Var2.P3(g4Var2, bundle4, new v2(c3Var2, atomicReference2));
                            c3Var2.M();
                            return;
                        } else {
                            t0 t0Var7 = ((j1) c3Var2.f20791a).f35599f;
                            j1.l(t0Var7);
                            t0Var7.f35750f.e("Failed to request trigger URIs; not connected to service");
                            return;
                        }
                    } catch (RemoteException e21) {
                        t0 t0Var8 = ((j1) c3Var2.f20791a).f35599f;
                        j1.l(t0Var8);
                        t0Var8.f35750f.f(e21, "Failed to request trigger URIs; remote exception");
                        atomicReference2.notifyAll();
                    }
                }
                break;
            case 15:
                c3 c3Var3 = (c3) this.f2194c;
                AtomicReference atomicReference3 = (AtomicReference) this.f2193b;
                g4 g4Var3 = (g4) this.f2195d;
                s3 s3Var2 = (s3) this.f2196e;
                synchronized (atomicReference3) {
                    try {
                        h0 h0Var3 = c3Var3.f35411d;
                        if (h0Var3 != null) {
                            h0Var3.n3(g4Var3, s3Var2, new w2(c3Var3, atomicReference3));
                            c3Var3.M();
                            return;
                        } else {
                            t0 t0Var9 = ((j1) c3Var3.f20791a).f35599f;
                            j1.l(t0Var9);
                            t0Var9.f35750f.e("[sgtm] Failed to get upload batches; not connected to service");
                            return;
                        }
                    } catch (RemoteException e22) {
                        t0 t0Var10 = ((j1) c3Var3.f20791a).f35599f;
                        j1.l(t0Var10);
                        t0Var10.f35750f.f(e22, "[sgtm] Failed to get upload batches; remote exception");
                        atomicReference3.notifyAll();
                    }
                }
                break;
            default:
                z3 z3Var3 = (z3) ((n6.a) this.f2196e).f28395b;
                e4 e4VarK0 = z3Var3.k0();
                z3Var3.f().getClass();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (z3Var3.e0().K(null, e0.f35463e1)) {
                    z3Var3.f().getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = 0;
                }
                long j14 = jElapsedRealtime;
                Bundle bundle5 = (Bundle) this.f2195d;
                String str11 = (String) this.f2194c;
                String str12 = (String) this.f2193b;
                u uVarF0 = e4VarK0.f0(str11, bundle5, "auto", jCurrentTimeMillis3, j14, false);
                z.h(uVarF0);
                z3Var3.e(str12, uVarF0);
                return;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f2192a = i4;
        this.f2194c = obj;
        this.f2193b = obj2;
        this.f2195d = obj3;
        this.f2196e = obj4;
    }

    public /* synthetic */ c(p1 p1Var, Bundle bundle, String str, g4 g4Var) {
        this.f2192a = 10;
        this.f2194c = p1Var;
        this.f2195d = bundle;
        this.f2193b = str;
        this.f2196e = g4Var;
    }

    public c(AppMeasurementDynamiteService appMeasurementDynamiteService, v6 v6Var, u uVar, String str) {
        this.f2192a = 9;
        this.f2194c = v6Var;
        this.f2195d = uVar;
        this.f2193b = str;
        this.f2196e = appMeasurementDynamiteService;
    }

    public c(n6.a aVar, String str, String str2, Bundle bundle) {
        this.f2192a = 16;
        this.f2193b = str;
        this.f2194c = str2;
        this.f2195d = bundle;
        this.f2196e = aVar;
    }

    public c(k2 k2Var, AtomicReference atomicReference, String str, String str2) {
        this.f2192a = 11;
        this.f2194c = atomicReference;
        this.f2193b = str;
        this.f2195d = str2;
        Objects.requireNonNull(k2Var);
        this.f2196e = k2Var;
    }
}
