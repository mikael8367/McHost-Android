package t1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements s1.a1 {
    public boolean C;
    public d1.g D;
    public final ea.m E = new ea.m(z0.f32755c);
    public final xc.c F = new xc.c(6);
    public long G = d1.p0.f19338b;
    public final e1 H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f32724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.a f32725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f32727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32728f;

    public v1(s sVar, b0.d dVar, s1.f0 f0Var) {
        this.f32723a = sVar;
        this.f32724b = dVar;
        this.f32725c = f0Var;
        this.f32727e = new q1(sVar.getDensity());
        e1 t1Var = Build.VERSION.SDK_INT >= 29 ? new t1() : new r1(sVar);
        t1Var.q();
        t1Var.h(false);
        this.H = t1Var;
    }

    @Override // s1.a1
    public final void a(b0.d dVar, s1.f0 f0Var) {
        l(false);
        this.f32728f = false;
        this.C = false;
        this.G = d1.p0.f19338b;
        this.f32724b = dVar;
        this.f32725c = f0Var;
    }

    @Override // s1.a1
    public final void b(float[] fArr) {
        d1.c0.e(fArr, this.E.b(this.H));
    }

    @Override // s1.a1
    public final void c(d1.s sVar) {
        Canvas canvasA = d1.e.a(sVar);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        e1 e1Var = this.H;
        if (zIsHardwareAccelerated) {
            i();
            boolean z2 = e1Var.J() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.C = z2;
            if (z2) {
                sVar.r();
            }
            e1Var.e(canvasA);
            if (this.C) {
                sVar.h();
                return;
            }
            return;
        }
        float f10 = e1Var.f();
        float fU = e1Var.u();
        float fD = e1Var.D();
        float fC = e1Var.c();
        if (e1Var.a() < 1.0f) {
            d1.g gVarG = this.D;
            if (gVarG == null) {
                gVarG = d1.h0.g();
                this.D = gVarG;
            }
            gVarG.q(e1Var.a());
            canvasA.saveLayer(f10, fU, fD, fC, (Paint) gVarG.f19306c);
        } else {
            sVar.g();
        }
        sVar.o(f10, fU);
        sVar.j(this.E.b(e1Var));
        if (e1Var.E() || e1Var.t()) {
            this.f32727e.a(sVar);
        }
        kg.c cVar = this.f32724b;
        if (cVar != null) {
            cVar.invoke(sVar);
        }
        sVar.q();
        l(false);
    }

    @Override // s1.a1
    public final boolean d(long j) {
        float fD = c1.c.d(j);
        float fE = c1.c.e(j);
        e1 e1Var = this.H;
        if (e1Var.t()) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= fD && fD < ((float) e1Var.getWidth()) && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= fE && fE < ((float) e1Var.getHeight());
        }
        if (e1Var.E()) {
            return this.f32727e.c(j);
        }
        return true;
    }

    @Override // s1.a1
    public final void destroy() {
        n0.f fVar;
        Reference referencePoll;
        e1 e1Var = this.H;
        if (e1Var.o()) {
            e1Var.j();
        }
        this.f32724b = null;
        this.f32725c = null;
        this.f32728f = true;
        l(false);
        s sVar = this.f32723a;
        sVar.R = true;
        if (sVar.f32677a0 != null) {
            q2.r rVar = g2.L;
        }
        j7 j7Var = sVar.I0;
        do {
            ReferenceQueue referenceQueue = (ReferenceQueue) j7Var.f16543c;
            fVar = (n0.f) j7Var.f16542b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                fVar.l(referencePoll);
            }
        } while (referencePoll != null);
        fVar.b(new WeakReference(this, (ReferenceQueue) j7Var.f16543c));
    }

    @Override // s1.a1
    public final void e(d1.j0 j0Var, m2.l lVar, m2.b bVar) {
        kg.a aVar;
        int i4 = j0Var.f19320a | this.I;
        int i10 = i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE;
        if (i10 != 0) {
            this.G = j0Var.E;
        }
        e1 e1Var = this.H;
        boolean zE = e1Var.E();
        q1 q1Var = this.f32727e;
        boolean z2 = false;
        boolean z8 = zE && q1Var.f32652i;
        if ((i4 & 1) != 0) {
            e1Var.x(j0Var.f19321b);
        }
        if ((i4 & 2) != 0) {
            e1Var.l(j0Var.f19322c);
        }
        if ((i4 & 4) != 0) {
            e1Var.s(j0Var.f19323d);
        }
        if ((i4 & 8) != 0) {
            e1Var.A();
        }
        if ((i4 & 16) != 0) {
            e1Var.v();
        }
        if ((i4 & 32) != 0) {
            e1Var.m(j0Var.f19324e);
        }
        if ((i4 & 64) != 0) {
            e1Var.z(d1.h0.u(j0Var.f19325f));
        }
        if ((i4 & 128) != 0) {
            e1Var.H(d1.h0.u(j0Var.C));
        }
        if ((i4 & 1024) != 0) {
            e1Var.C();
        }
        if ((i4 & 256) != 0) {
            e1Var.r();
        }
        if ((i4 & 512) != 0) {
            e1Var.w();
        }
        if ((i4 & 2048) != 0) {
            e1Var.G(j0Var.D);
        }
        if (i10 != 0) {
            long j = this.G;
            int i11 = d1.p0.f19339c;
            e1Var.g(Float.intBitsToFloat((int) (j >> 32)) * e1Var.getWidth());
            e1Var.k(Float.intBitsToFloat((int) (this.G & 4294967295L)) * e1Var.getHeight());
        }
        boolean z10 = j0Var.G;
        zb.d dVar = d1.h0.f19312a;
        boolean z11 = z10 && j0Var.F != dVar;
        if ((i4 & 24576) != 0) {
            e1Var.F(z11);
            e1Var.h(j0Var.G && j0Var.F == dVar);
        }
        if ((131072 & i4) != 0) {
            e1Var.d();
        }
        if ((32768 & i4) != 0) {
            e1Var.y();
        }
        boolean zD = this.f32727e.d(j0Var.F, j0Var.f19323d, z11, j0Var.f19324e, lVar, bVar);
        if (q1Var.f32651h) {
            e1Var.p(q1Var.b());
        }
        if (z11 && q1Var.f32652i) {
            z2 = true;
        }
        s sVar = this.f32723a;
        if (z8 == z2 && (!z2 || !zD)) {
            v2.f32729a.a(sVar);
        } else if (!this.f32726d && !this.f32728f) {
            sVar.invalidate();
            l(true);
        }
        if (!this.C && e1Var.J() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (aVar = this.f32725c) != null) {
            aVar.invoke();
        }
        if ((i4 & 7963) != 0) {
            this.E.d();
        }
        this.I = j0Var.f19320a;
    }

    @Override // s1.a1
    public final void f(long j) {
        int i4 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        long j10 = this.G;
        int i11 = d1.p0.f19339c;
        float f10 = i4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) * f10;
        e1 e1Var = this.H;
        e1Var.g(fIntBitsToFloat);
        float f11 = i10;
        e1Var.k(Float.intBitsToFloat((int) (4294967295L & this.G)) * f11);
        if (e1Var.i(e1Var.f(), e1Var.u(), e1Var.f() + i4, e1Var.u() + i10)) {
            long jA = kb.a2.a(f10, f11);
            q1 q1Var = this.f32727e;
            if (!c1.f.a(q1Var.f32647d, jA)) {
                q1Var.f32647d = jA;
                q1Var.f32651h = true;
            }
            e1Var.p(q1Var.b());
            if (!this.f32726d && !this.f32728f) {
                this.f32723a.invalidate();
                l(true);
            }
            this.E.d();
        }
    }

    @Override // s1.a1
    public final void g(float[] fArr) {
        float[] fArrA = this.E.a(this.H);
        if (fArrA != null) {
            d1.c0.e(fArr, fArrA);
        }
    }

    @Override // s1.a1
    public final void h(long j) {
        e1 e1Var = this.H;
        int iF = e1Var.f();
        int iU = e1Var.u();
        int i4 = m2.i.f28111c;
        int i10 = (int) (j >> 32);
        int i11 = (int) (j & 4294967295L);
        if (iF == i10 && iU == i11) {
            return;
        }
        if (iF != i10) {
            e1Var.b(i10 - iF);
        }
        if (iU != i11) {
            e1Var.n(i11 - iU);
        }
        v2.f32729a.a(this.f32723a);
        this.E.d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // s1.a1
    public final void i() {
        d1.g0 g0Var;
        boolean z2 = this.f32726d;
        e1 e1Var = this.H;
        if (z2 || !e1Var.o()) {
            if (e1Var.E()) {
                q1 q1Var = this.f32727e;
                if (q1Var.f32652i) {
                    q1Var.e();
                    g0Var = q1Var.f32650g;
                } else {
                    g0Var = null;
                }
            } else {
                g0Var = null;
            }
            kg.c cVar = this.f32724b;
            if (cVar != null) {
                e1Var.B(this.F, g0Var, cVar);
            }
            l(false);
        }
    }

    @Override // s1.a1
    public final void invalidate() {
        if (this.f32726d || this.f32728f) {
            return;
        }
        this.f32723a.invalidate();
        l(true);
    }

    @Override // s1.a1
    public final long j(boolean z2, long j) {
        e1 e1Var = this.H;
        ea.m mVar = this.E;
        if (!z2) {
            return d1.c0.b(mVar.b(e1Var), j);
        }
        float[] fArrA = mVar.a(e1Var);
        return fArrA != null ? d1.c0.b(fArrA, j) : c1.c.f2937c;
    }

    @Override // s1.a1
    public final void k(c1.b bVar, boolean z2) {
        e1 e1Var = this.H;
        ea.m mVar = this.E;
        if (!z2) {
            d1.c0.c(mVar.b(e1Var), bVar);
            return;
        }
        float[] fArrA = mVar.a(e1Var);
        if (fArrA != null) {
            d1.c0.c(fArrA, bVar);
            return;
        }
        bVar.f2932a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2933b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2934c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2935d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final void l(boolean z2) {
        if (z2 != this.f32726d) {
            this.f32726d = z2;
            this.f32723a.q(this, z2);
        }
    }
}
