package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ow0 implements w8.b, w8.c, t.e {
    public final Object C;
    public final Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f11419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11420f;

    public ow0(Context context, lh lhVar, String str, String str2, kw0 kw0Var) {
        this.f11417c = str;
        this.f11419e = lhVar;
        this.f11418d = str2;
        this.D = kw0Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.C = handlerThread;
        handlerThread.start();
        this.f11415a = System.currentTimeMillis();
        ax0 ax0Var = new ax0(context, handlerThread.getLooper(), this, this, 19621000);
        this.f11416b = ax0Var;
        this.f11420f = new LinkedBlockingQueue();
        ax0Var.c();
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        try {
            i(4012, this.f11415a, null);
            ((LinkedBlockingQueue) this.f11420f).put(new gx0());
        } catch (InterruptedException unused) {
        }
    }

    @Override // t.e
    public boolean a() {
        return false;
    }

    @Override // t.e
    public long b() {
        return this.f11415a;
    }

    @Override // t.e
    public t.c1 c() {
        return (t.c1) this.f11417c;
    }

    @Override // t.e
    public t.n d(long j) {
        return !e(j) ? ((af.y2) this.f11416b).i(j, (t.n) this.f11419e, (t.n) this.f11420f) : (t.n) this.C;
    }

    @Override // t.e
    public Object f(long j) {
        if (e(j)) {
            return this.D;
        }
        kg.c cVar = ((t.c1) this.f11417c).f32355b;
        af.y2 y2Var = (af.y2) this.f11416b;
        t.n nVar = (t.n) this.f11419e;
        t.n nVar2 = (t.n) this.f11420f;
        if (((t.n) y2Var.f944b) == null) {
            y2Var.f944b = nVar.c();
        }
        t.n nVar3 = (t.n) y2Var.f944b;
        String str = "valueVector";
        if (nVar3 == null) {
            kotlin.jvm.internal.m.l("valueVector");
            throw null;
        }
        int iB = nVar3.b();
        int i4 = 0;
        while (i4 < iB) {
            t.n nVar4 = (t.n) y2Var.f944b;
            if (nVar4 == null) {
                kotlin.jvm.internal.m.l(str);
                throw null;
            }
            n6.a aVar = (n6.a) y2Var.f943a;
            float fA = nVar.a(i4);
            long j10 = j / 1000000;
            s.g0 g0VarA = ((s.h0) aVar.f28395b).a(nVar2.a(i4));
            String str2 = str;
            long j11 = g0VarA.f31719c;
            nVar4.e(i4, (Math.signum(g0VarA.f31717a) * g0VarA.f31718b * s.b.a(j11 > 0 ? j10 / j11 : 1.0f).f31684a) + fA);
            i4++;
            str = str2;
        }
        String str3 = str;
        t.n nVar5 = (t.n) y2Var.f944b;
        if (nVar5 != null) {
            return cVar.invoke(nVar5);
        }
        kotlin.jvm.internal.m.l(str3);
        throw null;
    }

    @Override // t.e
    public Object g() {
        return this.D;
    }

    public void h() {
        ax0 ax0Var = (ax0) this.f11416b;
        if (ax0Var != null) {
            if (ax0Var.q() || ax0Var.r()) {
                ax0Var.e();
            }
        }
    }

    public void i(int i4, long j, Exception exc) {
        kw0 kw0Var = (kw0) this.D;
        if (kw0Var != null) {
            kw0Var.c(i4, System.currentTimeMillis() - j, exc);
        }
    }

    @Override // w8.b
    public void m(int i4) {
        try {
            i(4011, this.f11415a, null);
            ((LinkedBlockingQueue) this.f11420f).put(new gx0());
        } catch (InterruptedException unused) {
        }
    }

    @Override // w8.b
    public void onConnected() {
        dx0 dx0Var;
        long j = this.f11415a;
        HandlerThread handlerThread = (HandlerThread) this.C;
        try {
            dx0Var = (dx0) ((ax0) this.f11416b).m();
        } catch (DeadObjectException | IllegalStateException unused) {
            dx0Var = null;
        }
        if (dx0Var != null) {
            try {
                fx0 fx0Var = new fx0(1, 1, ((lh) this.f11419e).f10224a, (String) this.f11417c, (String) this.f11418d);
                Parcel parcelG1 = dx0Var.g1();
                vh.c(parcelG1, fx0Var);
                Parcel parcelZ1 = dx0Var.z1(parcelG1, 3);
                gx0 gx0Var = (gx0) vh.b(parcelZ1, gx0.CREATOR);
                parcelZ1.recycle();
                i(5011, j, null);
                ((LinkedBlockingQueue) this.f11420f).put(gx0Var);
            } catch (Throwable th2) {
                try {
                    i(2010, j, new Exception(th2));
                } finally {
                    h();
                    handlerThread.quit();
                }
            }
        }
    }

    public ow0(t.r rVar, t.c1 c1Var, Object obj, t.n nVar) {
        n6.a aVar = rVar.f32447a;
        af.y2 y2Var = new af.y2();
        y2Var.f943a = aVar;
        this.f11416b = y2Var;
        this.f11417c = c1Var;
        this.f11418d = obj;
        t.n nVar2 = (t.n) c1Var.f32354a.invoke(obj);
        this.f11419e = nVar2;
        this.f11420f = t.c.g(nVar);
        kg.c cVar = c1Var.f32355b;
        if (((t.n) y2Var.f946d) == null) {
            y2Var.f946d = nVar2.c();
        }
        t.n nVar3 = (t.n) y2Var.f946d;
        if (nVar3 != null) {
            int iB = nVar3.b();
            int i4 = 0;
            while (i4 < iB) {
                t.n nVar4 = (t.n) y2Var.f946d;
                if (nVar4 == null) {
                    kotlin.jvm.internal.m.l("targetVector");
                    throw null;
                }
                n6.a aVar2 = (n6.a) y2Var.f943a;
                float fA = nVar2.a(i4);
                float fA2 = nVar.a(i4);
                s.h0 h0Var = (s.h0) aVar2.f28395b;
                double dB = h0Var.b(fA2);
                double d10 = s.i0.f31723a;
                int i10 = i4;
                nVar4.e(i10, (Math.signum(fA2) * ((float) (Math.exp((d10 / (d10 - 1.0d)) * dB) * ((double) (h0Var.f31721a * h0Var.f31722b))))) + fA);
                i4 = i10 + 1;
            }
            t.n nVar5 = (t.n) y2Var.f946d;
            if (nVar5 != null) {
                this.D = cVar.invoke(nVar5);
                af.y2 y2Var2 = (af.y2) this.f11416b;
                t.n nVar6 = (t.n) this.f11419e;
                if (((t.n) y2Var2.f945c) == null) {
                    y2Var2.f945c = nVar6.c();
                }
                t.n nVar7 = (t.n) y2Var2.f945c;
                if (nVar7 != null) {
                    int iB2 = nVar7.b();
                    long jMax = 0;
                    for (int i11 = 0; i11 < iB2; i11++) {
                        n6.a aVar3 = (n6.a) y2Var2.f943a;
                        nVar6.getClass();
                        jMax = Math.max(jMax, ((long) (Math.exp(((s.h0) aVar3.f28395b).b(nVar.a(i11)) / (((double) s.i0.f31723a) - 1.0d)) * 1000.0d)) * 1000000);
                    }
                    this.f11415a = jMax;
                    t.n nVarG = t.c.g(((af.y2) this.f11416b).i(jMax, (t.n) this.f11419e, nVar));
                    this.C = nVarG;
                    int iB3 = nVarG.b();
                    for (int i12 = 0; i12 < iB3; i12++) {
                        t.n nVar8 = (t.n) this.C;
                        float fA3 = nVar8.a(i12);
                        ((af.y2) this.f11416b).getClass();
                        ((af.y2) this.f11416b).getClass();
                        nVar8.e(i12, cf.l3.m(fA3, -0.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                    }
                    return;
                }
                kotlin.jvm.internal.m.l("velocityVector");
                throw null;
            }
            kotlin.jvm.internal.m.l("targetVector");
            throw null;
        }
        kotlin.jvm.internal.m.l("targetVector");
        throw null;
    }
}
