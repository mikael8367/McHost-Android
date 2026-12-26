package j0;

import com.google.android.gms.internal.ads.b70;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f24763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24764c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y3(float f10, Object obj, int i4) {
        super(1);
        this.f24762a = i4;
        this.f24763b = f10;
        this.f24764c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c2 A[PHI: r1
      0x00c2: PHI (r1v8 j0.g5) = (r1v6 j0.g5), (r1v7 j0.g5) binds: [B:26:0x00c0, B:29:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f24762a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f24764c;
        float f10 = this.f24763b;
        switch (i4) {
            case 0:
                f5 f5Var = (f5) obj2;
                x3 x3Var = new x3(f10, ((m2.k) obj).f28117a, f5Var);
                x1 x1Var = new x1();
                x3Var.invoke(x1Var);
                LinkedHashMap linkedHashMap = x1Var.f24707a;
                y2 y2Var = new y2(linkedHashMap);
                int iOrdinal = ((g5) ((l0.a0) f5Var.f24123b.f6493g).getValue()).ordinal();
                g5 g5Var = g5.f24159a;
                if (iOrdinal != 0) {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    g5 g5Var2 = g5.f24161c;
                    if (linkedHashMap.containsKey(g5Var2)) {
                        g5Var = g5Var2;
                    } else {
                        g5Var2 = g5.f24160b;
                        if (linkedHashMap.containsKey(g5Var2)) {
                            g5Var = g5Var2;
                        }
                    }
                }
                b70 b70Var = f5Var.f24123b;
                if (!kotlin.jvm.internal.m.a(b70Var.d(), y2Var)) {
                    ((l0.a1) b70Var.f6496k).setValue(y2Var);
                    q2 q2Var = (q2) b70Var.f6490d;
                    a0.g gVar = new a0.g(10, b70Var, g5Var);
                    dh.b bVar = q2Var.f24481b;
                    boolean zTryLock = bVar.tryLock();
                    if (zTryLock) {
                        try {
                            gVar.invoke();
                            bVar.Q(null);
                        } catch (Throwable th2) {
                            bVar.Q(null);
                            throw th2;
                        }
                    }
                    if (!zTryLock) {
                        b70Var.h(g5Var);
                    }
                }
                return rVar;
            case 1:
                long j = ((c1.f) obj).f2957a;
                float fD = c1.f.d(j) * f10;
                float fB = c1.f.b(j) * f10;
                l0.t0 t0Var = (l0.t0) obj2;
                if (c1.f.d(((c1.f) t0Var.getValue()).f2957a) != fD || c1.f.b(((c1.f) t0Var.getValue()).f2957a) != fB) {
                    t0Var.setValue(new c1.f(kb.a2.a(fD, fB)));
                }
                return rVar;
            case 2:
                long jLongValue = ((Number) obj).longValue();
                t.y0 y0Var = (t.y0) obj2;
                if (!y0Var.d()) {
                    y0Var.e(f10, jLongValue);
                }
                return rVar;
            default:
                pg.d dVar = (pg.d) obj2;
                y1.f fVar = new y1.f(((Number) cf.l3.q(Float.valueOf(f10), dVar)).floatValue(), dVar);
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36442c;
                qg.p pVar = y1.s.f36466a[1];
                tVar.a((y1.j) obj, fVar);
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y3(Object obj, float f10, int i4) {
        super(1);
        this.f24762a = i4;
        this.f24764c = obj;
        this.f24763b = f10;
    }
}
