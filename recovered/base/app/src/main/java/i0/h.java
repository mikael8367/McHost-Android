package i0;

import cf.n5;
import ug.c0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f23556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f23557c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(i iVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f23555a = i4;
        this.f23557c = iVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f23555a) {
            case 0:
                h hVar = new h(this.f23557c, cVar, 0);
                hVar.f23556b = obj;
                return hVar;
            default:
                h hVar2 = new h(this.f23557c, cVar, 1);
                hVar2.f23556b = obj;
                return hVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f23555a) {
            case 0:
                break;
        }
        return ((h) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f23555a;
        i iVar = this.f23557c;
        ag.c cVar = null;
        int i10 = 3;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                c0 c0Var = (c0) this.f23556b;
                e0.D(c0Var, null, null, new g(iVar, cVar, 0), 3);
                e0.D(c0Var, null, null, new g(iVar, cVar, 1), 3);
                return e0.D(c0Var, null, null, new g(iVar, cVar, 2), 3);
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                return e0.D((c0) this.f23556b, null, null, new g(iVar, cVar, i10), 3);
        }
    }
}
