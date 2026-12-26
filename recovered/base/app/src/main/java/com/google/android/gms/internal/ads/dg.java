package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import android.view.View;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dg implements kx0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nw0 f7266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hx f7267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mg f7268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cg f7269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf f7270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pg f7271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e2 f7272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e9 f7273h;

    public dg(nw0 nw0Var, hx hxVar, mg mgVar, cg cgVar, vf vfVar, pg pgVar, e2 e2Var, e9 e9Var) {
        this.f7266a = nw0Var;
        this.f7267b = hxVar;
        this.f7268c = mgVar;
        this.f7269d = cgVar;
        this.f7270e = vfVar;
        this.f7271f = pgVar;
        this.f7272g = e2Var;
        this.f7273h = e9Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x011b A[Catch: all -> 0x00fb, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x00fb, blocks: (B:10:0x00ea, B:12:0x00f0, B:14:0x00f7, B:18:0x00fd, B:20:0x0108, B:22:0x010c, B:24:0x0117, B:26:0x011b), top: B:37:0x00ea }] */
    public final HashMap a() {
        long j;
        HashMap map = new HashMap();
        nw0 nw0Var = this.f7266a;
        Task task = (Task) this.f7267b.f8824e;
        ne neVar = qw0.f12183a;
        if (task.isSuccessful()) {
            neVar = (ne) task.getResult();
        }
        map.put("v", nw0Var.f11016a);
        map.put("gms", Boolean.valueOf(nw0Var.f11018c));
        map.put("gv", Long.valueOf(neVar.C0()));
        map.put("int", neVar.A0());
        map.put("attts", Long.valueOf(neVar.F0().A()));
        map.put("att", neVar.F0().E());
        map.put("attkid", neVar.F0().C());
        map.put("up", Boolean.valueOf(this.f7269d.f6866a));
        map.put("t", new Throwable());
        e2 e2Var = this.f7272g;
        map.put("tcq", Long.valueOf(e2Var.f7514a));
        map.put("tpq", Long.valueOf(e2Var.f7515b));
        map.put("tcv", Long.valueOf(e2Var.f7516c));
        map.put("tpv", Long.valueOf(e2Var.f7517d));
        map.put("tchv", Long.valueOf(e2Var.f7518e));
        map.put("tphv", Long.valueOf(e2Var.f7519f));
        map.put("tcc", Long.valueOf(e2Var.f7520g));
        map.put("tpc", Long.valueOf(e2Var.f7521h));
        vf vfVar = this.f7270e;
        if (vfVar != null) {
            synchronized (vf.class) {
                try {
                    NetworkCapabilities networkCapabilities = (NetworkCapabilities) vfVar.f13881b;
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(4)) {
                            j = 2;
                        } else if (((NetworkCapabilities) vfVar.f13881b).hasTransport(1)) {
                            j = 1;
                        } else {
                            j = ((NetworkCapabilities) vfVar.f13881b).hasTransport(0) ? 0L : -1L;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            map.put("nt", Long.valueOf(j));
        }
        pg pgVar = this.f7271f;
        map.put("vs", Long.valueOf(pgVar.f11651d ? pgVar.f11649b - pgVar.f11648a : -1L));
        long j10 = pgVar.f11650c;
        pgVar.f11650c = -1L;
        map.put("vf", Long.valueOf(j10));
        return map;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzb() {
        return a();
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzc() {
        HashMap mapA = a();
        e9 e9Var = this.f7273h;
        List list = e9Var.f7592a;
        e9Var.f7592a = Collections.EMPTY_LIST;
        mapA.put("vst", list);
        return mapA;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zzd() {
        HashMap mapA = a();
        mg mgVar = this.f7268c;
        if (mgVar.H <= -2) {
            WeakReference weakReference = mgVar.D;
            if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                mgVar.H = -3L;
            }
        }
        mapA.put("lts", Long.valueOf(mgVar.H));
        return mapA;
    }

    @Override // com.google.android.gms.internal.ads.kx0
    public final HashMap zze() {
        HashMap map = new HashMap();
        map.put("t", new Throwable());
        return map;
    }
}
