package z;

import cf.hj;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements x0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ag.j f36806b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(cg.c cVar) {
        a aVar;
        ag.j jVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i4 = aVar.f36798d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.f36798d = i4 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object obj = aVar.f36796b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = aVar.f36798d;
        vf.r rVar = vf.r.f34459a;
        if (i10 == 0) {
            n5.y(obj);
            if (!this.f36805a) {
                ag.j jVar2 = this.f36806b;
                aVar.f36795a = jVar2;
                aVar.f36798d = 1;
                ag.j jVar3 = new ag.j(hj.l(aVar));
                this.f36806b = jVar3;
                if (jVar3.a() == aVar2) {
                    return aVar2;
                }
                jVar = jVar2;
            }
            return rVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jVar = aVar.f36795a;
        n5.y(obj);
        if (jVar != null) {
            jVar.resumeWith(rVar);
        }
        return rVar;
    }
}
