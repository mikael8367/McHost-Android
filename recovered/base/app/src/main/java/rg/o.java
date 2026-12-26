package rg;

import cf.n5;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends cg.h implements kg.e {
    public final /* synthetic */ b C;
    public final /* synthetic */ bf.b D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f31622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f31624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf.g f31625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(vf.g gVar, b bVar, bf.b bVar2, ag.c cVar) {
        super(2, cVar);
        this.f31625f = gVar;
        this.C = bVar;
        this.D = bVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        o oVar = new o(this.f31625f, this.C, this.D, cVar);
        oVar.f31624e = obj;
        return oVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((k) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        k kVar = (k) this.f31624e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f31623d;
        Object obj2 = this.f31625f;
        if (i4 == 0) {
            n5.y(obj);
            this.f31624e = kVar;
            this.f31623d = 1;
            kVar.e(obj2, this);
            return aVar;
        }
        if (i4 == 1) {
            n5.y(obj);
            it = this.C.iterator();
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f31622c;
            obj2 = this.f31621b;
            n5.y(obj);
        }
        if (!it.hasNext()) {
            return vf.r.f34459a;
        }
        Object objInvoke = this.D.invoke(obj2, it.next());
        this.f31624e = kVar;
        this.f31621b = objInvoke;
        this.f31622c = it;
        this.f31623d = 2;
        kVar.e(objInvoke, this);
        return aVar;
    }
}
