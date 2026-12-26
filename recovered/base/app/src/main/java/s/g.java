package s;

import cf.e1;
import q1.p0;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31712a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i4, int i10, q.o oVar, com.google.android.gms.common.api.internal.j0 j0Var) {
        super(1);
        this.f31713b = i4;
        this.f31714c = i10;
        this.f31715d = oVar;
        this.f31716e = j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        Object dVar;
        int i4 = this.f31712a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f31716e;
        Object obj3 = this.f31715d;
        int i10 = this.f31714c;
        int i11 = this.f31713b;
        switch (i4) {
            case 0:
                p0 p0Var = (p0) obj;
                h hVar = (h) obj2;
                for (q0 q0Var : (q0[]) obj3) {
                    if (q0Var != null) {
                        long jA = hVar.f31720a.f31730b.a(e1.a(q0Var.f30208a, q0Var.f30209b), e1.a(i11, i10), m2.l.f28118a);
                        int i12 = m2.i.f28111c;
                        p0.d(p0Var, q0Var, (int) (jA >> 32), (int) (jA & 4294967295L));
                    }
                }
                break;
            default:
                z.f fVar = (z.f) obj;
                kg.c cVar = (kg.c) fVar.f36820c.f25506b;
                int i13 = fVar.f36818a;
                int iMax = Math.max(i11, i13);
                int iMin = Math.min(i10, (fVar.f36819b + i13) - 1);
                if (iMax <= iMin) {
                    while (true) {
                        if (cVar == null) {
                            dVar = new z.d(iMax);
                        } else {
                            dVar = cVar.invoke(Integer.valueOf(iMax - i13));
                            if (dVar == null) {
                                dVar = new z.d(iMax);
                            }
                        }
                        q.o oVar = (q.o) obj3;
                        int iB = oVar.b(dVar);
                        if (iB < 0) {
                            iB = ~iB;
                        }
                        oVar.f30098b[iB] = dVar;
                        oVar.f30099c[iB] = iMax;
                        com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) obj2;
                        ((Object[]) j0Var.f6015d)[iMax - j0Var.f6013b] = dVar;
                        if (iMax != iMin) {
                            iMax++;
                        }
                    }
                }
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q0[] q0VarArr, h hVar, int i4, int i10) {
        super(1);
        this.f31715d = q0VarArr;
        this.f31716e = hVar;
        this.f31713b = i4;
        this.f31714c = i10;
    }
}
