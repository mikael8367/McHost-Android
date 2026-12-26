package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n40 implements ei, u70, y7.k, t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i40 f10764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j40 f10765b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fs f10767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f10768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b9.a f10769f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f10766c = new HashSet();
    public final AtomicBoolean C = new AtomicBoolean(false);
    public final m40 D = new m40();
    public boolean E = false;
    public WeakReference F = new WeakReference(this);

    public n40(es esVar, j40 j40Var, Executor executor, i40 i40Var, b9.a aVar) {
        this.f10764a = i40Var;
        esVar.a();
        this.f10767d = new fs(0, esVar.f7708b);
        this.f10765b = j40Var;
        this.f10768e = executor;
        this.f10769f = aVar;
    }

    @Override // y7.k
    public final synchronized void M1() {
        this.D.f10460b = true;
        zzl();
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final synchronized void b(Context context) {
        this.D.f10462d = "u";
        zzl();
        c();
        this.E = true;
    }

    public final void c() {
        Iterator it = this.f10766c.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = "/untrackActiveViewUnit";
            String str2 = "/updateActiveView";
            i40 i40Var = this.f10764a;
            if (!zHasNext) {
                es esVar = i40Var.f8910b;
                h40 h40Var = i40Var.f8913e;
                ListenableFuture listenableFuture = esVar.f7708b;
                cs csVar = new cs(0, str2, h40Var);
                jy jyVar = ky.f9970h;
                r91 r91VarV = r41.V(listenableFuture, csVar, jyVar);
                esVar.f7708b = r91VarV;
                esVar.f7708b = r41.V(r91VarV, new cs(0, str, i40Var.f8914f), jyVar);
                return;
            }
            u00 u00Var = (u00) it.next();
            u00Var.t0("/updateActiveView", i40Var.f8913e);
            u00Var.t0("/untrackActiveViewUnit", i40Var.f8914f);
        }
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final synchronized void e(Context context) {
        this.D.f10460b = true;
        zzl();
    }

    @Override // com.google.android.gms.internal.ads.u70
    public final synchronized void k(Context context) {
        this.D.f10460b = false;
        zzl();
    }

    @Override // y7.k
    public final synchronized void m0() {
        this.D.f10460b = false;
        zzl();
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final synchronized void s(di diVar) {
        m40 m40Var = this.D;
        m40Var.f10459a = diVar.j;
        m40Var.f10463e = diVar;
        zzl();
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final synchronized void x() {
        if (this.C.compareAndSet(false, true)) {
            i40 i40Var = this.f10764a;
            es esVar = i40Var.f8910b;
            h40 h40Var = i40Var.f8913e;
            esVar.a();
            ListenableFuture listenableFuture = esVar.f7708b;
            bs bsVar = new bs(0, "/updateActiveView", h40Var);
            jy jyVar = ky.f9970h;
            esVar.f7708b = r41.T(listenableFuture, bsVar, jyVar);
            h40 h40Var2 = i40Var.f8914f;
            esVar.a();
            esVar.f7708b = r41.T(esVar.f7708b, new bs(0, "/untrackActiveViewUnit", h40Var2), jyVar);
            i40Var.f8912d = this;
            zzl();
        }
    }

    public final synchronized void zzl() {
        try {
            if (this.F.get() == null) {
                synchronized (this) {
                    c();
                    this.E = true;
                }
                return;
            }
            if (this.E || !this.C.get()) {
                return;
            }
            try {
                m40 m40Var = this.D;
                this.f10769f.getClass();
                m40Var.f10461c = SystemClock.elapsedRealtime();
                JSONObject jSONObjectZzb = this.f10765b.zzb(m40Var);
                Iterator it = this.f10766c.iterator();
                while (it.hasNext()) {
                    this.f10768e.execute(new l40(jSONObjectZzb, (u00) it.next()));
                }
                fs fsVar = this.f10767d;
                fsVar.getClass();
                bs bsVar = new bs(1, fsVar, jSONObjectZzb);
                ListenableFuture listenableFuture = fsVar.f8082b;
                jy jyVar = ky.f9970h;
                q91 q91VarT = r41.T(listenableFuture, bsVar, jyVar);
                q91VarT.a(new ka1(0, q91VarT, new mc1("ActiveViewListener.callActiveViewJs", 5)), jyVar);
                return;
            } catch (Exception e10) {
                z7.z.l("Failed to call ActiveViewJS", e10);
                return;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        throw th2;
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void g1() {
    }

    @Override // y7.k
    public final void i0() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }

    @Override // y7.k
    public final void zzh() {
    }

    @Override // y7.k
    public final void t2(int i4) {
    }
}
