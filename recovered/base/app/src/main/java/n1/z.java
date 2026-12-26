package n1;

import cf.hj;
import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import f0.r0;
import kb.a2;
import t1.e2;
import ug.b2;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements m2.b, ag.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ug.m f28356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f28357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.m f28358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f28359d = i.f28310b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f28360e;

    public z(a0 a0Var, ug.m mVar) {
        this.f28360e = a0Var;
        this.f28356a = mVar;
        this.f28357b = a0Var;
    }

    @Override // m2.b
    public final long H(float f10) {
        return this.f28357b.H(f10);
    }

    @Override // m2.b
    public final float N(int i4) {
        return this.f28357b.N(i4);
    }

    @Override // m2.b
    public final float O(float f10) {
        return f10 / this.f28357b.b();
    }

    @Override // m2.b
    public final float W(float f10) {
        return this.f28357b.b() * f10;
    }

    public final Object a(i iVar, cg.a aVar) {
        ug.m mVar = new ug.m(1, hj.l(aVar));
        mVar.s();
        this.f28359d = iVar;
        this.f28358c = mVar;
        Object objR = mVar.r();
        bg.a aVar2 = bg.a.f2840a;
        return objR;
    }

    @Override // m2.b
    public final float b() {
        return this.f28357b.b();
    }

    @Override // m2.b
    public final int d0(float f10) {
        return this.f28357b.d0(f10);
    }

    public final long e() {
        a0 a0Var = this.f28360e;
        a0Var.getClass();
        long jI0 = a0Var.i0(s1.f.A(a0Var).P.c());
        long j = a0Var.P;
        return a2.a(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.f.d(jI0) - ((int) (j >> 32))) / 2.0f, Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.f.b(jI0) - ((int) (j & 4294967295L))) / 2.0f);
    }

    public final e2 g() {
        a0 a0Var = this.f28360e;
        a0Var.getClass();
        return s1.f.A(a0Var).P;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return ag.i.f965a;
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f28357b.getFontScale();
    }

    @Override // m2.b
    public final long i0(long j) {
        return this.f28357b.i0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r7v4, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kg.e] */
    public final Object k(long j, kg.e eVar, cg.a aVar) {
        y yVar;
        ug.m mVar;
        if (aVar instanceof y) {
            yVar = (y) aVar;
            int i4 = yVar.f28355d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                yVar.f28355d = i4 - Integer.MIN_VALUE;
            } else {
                yVar = new y(this, aVar);
            }
        } else {
            yVar = new y(this, aVar);
        }
        Object objInvoke = yVar.f28353b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = yVar.f28355d;
        try {
            if (i10 == 0) {
                n5.y(objInvoke);
                if (j <= 0 && (mVar = this.f28358c) != null) {
                    mVar.resumeWith(n5.i(new j(j)));
                }
                b2 b2VarD = e0.D(this.f28360e.o0(), null, null, new r0(j, this, null), 3);
                yVar.f28352a = b2VarD;
                yVar.f28355d = 1;
                objInvoke = eVar.invoke(this, yVar);
                j = b2VarD;
                if (objInvoke == aVar2) {
                    return aVar2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b2 b2Var = yVar.f28352a;
                n5.y(objInvoke);
                j = b2Var;
            }
            j.cancel(b.f28285a);
            return objInvoke;
        } catch (Throwable th2) {
            j.cancel(b.f28285a);
            throw th2;
        }
    }

    @Override // m2.b
    public final float k0(long j) {
        return this.f28357b.k0(j);
    }

    @Override // m2.b
    public final long n(float f10) {
        return this.f28357b.n(f10);
    }

    @Override // m2.b
    public final long o(long j) {
        return this.f28357b.o(j);
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        a0 a0Var = this.f28360e;
        synchronized (a0Var.M) {
            a0Var.M.l(this);
        }
        this.f28356a.resumeWith(obj);
    }

    @Override // m2.b
    public final float w(long j) {
        return this.f28357b.w(j);
    }
}
