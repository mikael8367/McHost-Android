package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zn0 implements x91, iv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f15723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f15724f;

    public /* synthetic */ zn0(bo0 bo0Var, String str, List list, Bundle bundle, boolean z2, boolean z8) {
        this.f15721c = bo0Var;
        this.f15722d = str;
        this.f15723e = list;
        this.f15724f = bundle;
        this.f15719a = z2;
        this.f15720b = z8;
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public void a(tb tbVar) {
        iv1 iv1Var = (iv1) this.f15724f;
        if (iv1Var != null) {
            iv1Var.a(tbVar);
            tbVar = ((iv1) this.f15724f).zzj();
        }
        ((ew1) this.f15721c).a(tbVar);
    }

    public void b() {
        ((Handler) this.f15723e).removeCallbacksAndMessages(null);
        if (this.f15719a) {
            ((CaptureActivity) this.f15721c).unregisterReceiver((lg) this.f15722d);
            this.f15719a = false;
        }
    }

    public void c(yy1 yy1Var) {
        iv1 iv1Var;
        iv1 iv1VarQ0 = yy1Var.q0();
        if (iv1VarQ0 == null || iv1VarQ0 == (iv1Var = (iv1) this.f15724f)) {
            return;
        }
        if (iv1Var != null) {
            throw ku1.a(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f15724f = iv1VarQ0;
        this.f15723e = yy1Var;
        ((by1) iv1VarQ0).a((tb) ((ew1) this.f15721c).f7755e);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.x91
    public ListenableFuture zza() {
        qt qtVar;
        qt qtVarB;
        final bo0 bo0Var = (bo0) this.f15721c;
        String str = (String) this.f15722d;
        final List list = (List) this.f15723e;
        final Bundle bundle = (Bundle) this.f15724f;
        boolean z2 = this.f15719a;
        boolean z8 = this.f15720b;
        final my myVar = new my();
        if (z8) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15277x2)).booleanValue()) {
                try {
                    qtVarB = bo0Var.f6632g.b(str);
                } catch (RemoteException e10) {
                    z7.z.l("Couldn't create RTB adapter : ", e10);
                    qtVar = null;
                }
            } else {
                hl0 hl0Var = bo0Var.f6631f;
                hl0Var.getClass();
                try {
                    hl0Var.f8677a.put(str, hl0Var.f8678b.b(str));
                } catch (RemoteException e11) {
                    z7.z.l("Couldn't create RTB adapter : ", e11);
                }
                ConcurrentHashMap concurrentHashMap = hl0Var.f8677a;
                qtVarB = concurrentHashMap.containsKey(str) ? (qt) concurrentHashMap.get(str) : null;
            }
            qtVar = qtVarB;
        } else {
            qtVarB = bo0Var.f6632g.b(str);
            qtVar = qtVarB;
        }
        if (qtVar == null) {
            ul ulVar = yl.f15111n2;
            v7.r rVar = v7.r.f34166e;
            if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                throw null;
            }
            int i4 = ll0.f10246e;
            synchronized (ll0.class) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(MediationMetaData.KEY_NAME, str);
                        jSONObject.put("signal_error", "Adapter failed to instantiate");
                        if (((Boolean) rVar.f34169c.a(yl.f15212t2)).booleanValue()) {
                            jSONObject.put("signal_error_code", 1);
                        }
                        myVar.b(jSONObject);
                    } catch (JSONException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return myVar;
        }
        u7.k.C.f33316k.getClass();
        final ll0 ll0Var = new ll0(str, qtVar, myVar, SystemClock.elapsedRealtime());
        ul ulVar2 = yl.f15195s2;
        v7.r rVar2 = v7.r.f34166e;
        if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
            bo0Var.f6627b.schedule(new g40(ll0Var, 21), ((Long) rVar2.f34169c.a(yl.f15078l2)).longValue(), TimeUnit.MILLISECONDS);
        }
        if (z2) {
            if (!((Boolean) rVar2.f34169c.a(yl.z2)).booleanValue()) {
                qtVar.C2(new e9.b(bo0Var.f6629d), bo0Var.f6634i, bundle, (Bundle) list.get(0), bo0Var.f6630e.f12492f, ll0Var);
                return myVar;
            }
            final qt qtVar2 = qtVar;
            ((jy) bo0Var.f6626a).k(new Runnable() { // from class: com.google.android.gms.internal.ads.ao0
                @Override // java.lang.Runnable
                public final void run() {
                    bo0 bo0Var2 = bo0Var;
                    qt qtVar3 = qtVar2;
                    Bundle bundle2 = bundle;
                    List list2 = list;
                    ll0 ll0Var2 = ll0Var;
                    try {
                        qtVar3.C2(new e9.b(bo0Var2.f6629d), bo0Var2.f6634i, bundle2, (Bundle) list2.get(0), bo0Var2.f6630e.f12492f, ll0Var2);
                    } catch (RemoteException e12) {
                        myVar.c(e12);
                    }
                }
            });
            return myVar;
        }
        synchronized (ll0Var) {
            if (ll0Var.f10250d) {
                return myVar;
            }
            try {
                if (((Boolean) rVar2.f34169c.a(yl.f15212t2)).booleanValue()) {
                    ll0Var.f10248b.put("signal_error_code", 0);
                }
            } catch (JSONException unused2) {
            }
            ll0Var.f10247a.b(ll0Var.f10248b);
            ll0Var.f10250d = true;
            return myVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public long zzg() {
        if (this.f15719a) {
            return ((ew1) this.f15721c).zzg();
        }
        iv1 iv1Var = (iv1) this.f15724f;
        iv1Var.getClass();
        return iv1Var.zzg();
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public boolean zzh() {
        if (this.f15719a) {
            return false;
        }
        iv1 iv1Var = (iv1) this.f15724f;
        iv1Var.getClass();
        return iv1Var.zzh();
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public tb zzj() {
        iv1 iv1Var = (iv1) this.f15724f;
        return iv1Var != null ? iv1Var.zzj() : (tb) ((ew1) this.f15721c).f7755e;
    }

    public zn0(dv1 dv1Var) {
        this.f15722d = dv1Var;
        ew1 ew1Var = new ew1();
        ew1Var.f7755e = tb.f13197d;
        this.f15721c = ew1Var;
        this.f15719a = true;
    }

    public zn0(CaptureActivity captureActivity, se.g gVar) {
        this.f15719a = false;
        this.f15721c = captureActivity;
        this.f15724f = gVar;
        this.f15722d = new lg(this, 6);
        this.f15723e = new Handler();
    }
}
