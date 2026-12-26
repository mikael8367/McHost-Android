package bf;

import cf.n5;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p3 f2524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f2525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p3 f2529f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ArrayList arrayList, p3 p3Var, ag.c cVar) {
        super(1, cVar);
        this.f2528e = arrayList;
        this.f2529f = p3Var;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new k3(this.f2528e, this.f2529f, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((k3) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4;
        p3 p3Var;
        Iterator it;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.f2527d;
        if (i10 == 0) {
            n5.y(obj);
            Iterator it2 = this.f2528e.iterator();
            i4 = 0;
            p3Var = this.f2529f;
            it = it2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.f2526c;
            it = this.f2525b;
            p3Var = this.f2524a;
            n5.y(obj);
        }
        while (it.hasNext()) {
            xe.g gVar = (xe.g) it.next();
            c2 c2Var = p3Var.f2648a;
            this.f2524a = p3Var;
            this.f2525b = it;
            this.f2526c = i4;
            this.f2527d = 1;
            if (c2Var.j(gVar, true, this) == aVar) {
                return aVar;
            }
        }
        return vf.r.f34459a;
    }
}
