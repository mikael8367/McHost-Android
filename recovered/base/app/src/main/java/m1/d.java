package m1;

import cf.n5;
import kotlin.jvm.internal.n;
import m2.p;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f28076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f28077b = new a2.a(this, 23);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f28078c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j10, cg.c cVar) {
        b bVar;
        long j11;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f28072c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f28072c = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        b bVar2 = bVar;
        Object objQ = bVar2.f28070a;
        bg.a aVar = bg.a.f2840a;
        int i10 = bVar2.f28072c;
        if (i10 == 0) {
            n5.y(objQ);
            g gVarD = d();
            if (gVarD != null) {
                bVar2.f28072c = 1;
                objQ = gVarD.Q(j, j10, bVar2);
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                j11 = p.f28126b;
            }
            return new p(j11);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(objQ);
        j11 = ((p) objQ).f28128a;
        return new p(j11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, cg.c cVar) {
        c cVar2;
        long j10;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i4 = cVar2.f28075c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cVar2.f28075c = i4 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objR = cVar2.f28073a;
        bg.a aVar = bg.a.f2840a;
        int i10 = cVar2.f28075c;
        if (i10 == 0) {
            n5.y(objR);
            g gVarD = d();
            if (gVarD != null) {
                cVar2.f28075c = 1;
                objR = gVarD.r(j, cVar2);
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                j10 = p.f28126b;
            }
            return new p(j10);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(objR);
        j10 = ((p) objR).f28128a;
        return new p(j10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.a, kotlin.jvm.internal.n] */
    public final c0 c() {
        c0 c0Var = (c0) this.f28077b.invoke();
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final g d() {
        g gVar = this.f28076a;
        if (gVar != null) {
            return (g) gVar.d(i.f28091a);
        }
        return null;
    }
}
