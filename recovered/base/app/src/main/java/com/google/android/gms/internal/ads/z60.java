package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z60 implements y7.k {
    public final wt0 C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nq0 f15574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f15575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b9.a f15576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final se0 f15577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f15578f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15573a = new Object();
    public final jt0 D = kt0.z();
    public boolean E = false;
    public boolean F = false;

    public z60(nq0 nq0Var, hq0 hq0Var, b9.a aVar, se0 se0Var, ScheduledExecutorService scheduledExecutorService, wt0 wt0Var) {
        this.f15574b = nq0Var;
        this.f15575c = hq0Var;
        this.f15576d = aVar;
        this.f15577e = se0Var;
        this.f15578f = scheduledExecutorService;
        this.C = wt0Var;
    }

    @Override // y7.k
    public final void J0() {
        b(9);
    }

    @Override // y7.k
    public final void M1() {
        b(8);
    }

    @Override // y7.k
    public final void O3() {
        b(10);
    }

    @Override // y7.k
    public final void Z() {
        b(5);
    }

    public final void a() {
        synchronized (this.f15573a) {
            try {
                String strEncodeToString = Base64.encodeToString(((kt0) this.D.e()).b(), 1);
                ul ulVar = yl.Ke;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    se0 se0Var = this.f15577e;
                    String str = ((jq0) this.f15574b.f10971b.f8822c).f9467b;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        bc0 bc0VarA = se0Var.a();
                        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "pclma");
                        bc0VarA.v("pclmd", strEncodeToString);
                        bc0VarA.v("gqi", str);
                        bc0VarA.y();
                    }
                }
                if (((Boolean) rVar.f34169c.a(yl.Le)).booleanValue()) {
                    hq0 hq0Var = this.f15575c;
                    String str2 = hq0Var.J0;
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = hq0Var.F0;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = hq0Var.G0;
                        if (str4 == null) {
                            str4 = "";
                        }
                        this.C.b(String.valueOf(str2.replace("@label@", str3)).concat(str4).replace("@pclmd@", strEncodeToString), hq0Var.f8773x0, null, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(int i4) {
        synchronized (this.f15573a) {
            try {
                if (!this.F && this.E) {
                    jt0 jt0Var = this.D;
                    js0 js0VarZ = ks0.z();
                    js0VarZ.c();
                    ((ks0) js0VarZ.f6964b).B(i4);
                    this.f15576d.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    js0VarZ.c();
                    ((ks0) js0VarZ.f6964b).A(jCurrentTimeMillis);
                    ks0 ks0Var = (ks0) js0VarZ.e();
                    jt0Var.c();
                    ((kt0) jt0Var.f6964b).A(ks0Var);
                    if (i4 == 10) {
                        a();
                        this.F = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // y7.k
    public final void g1() {
        b(7);
    }

    @Override // y7.k
    public final void m0() {
        b(6);
    }

    @Override // y7.k
    public final void u0() {
        b(4);
    }

    @Override // y7.k
    public final void z1() {
        b(3);
    }

    @Override // y7.k
    public final void i0() {
    }

    @Override // y7.k
    public final void zzh() {
    }

    @Override // y7.k
    public final void t2(int i4) {
    }
}
