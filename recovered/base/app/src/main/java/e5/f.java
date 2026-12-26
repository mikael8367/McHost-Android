package e5;

import b5.m;
import cf.n5;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20687a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f20689c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ag.c cVar, kg.c cVar2) {
        super(2, cVar);
        this.f20689c = cVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20687a) {
            case 0:
                f fVar = new f(cVar, this.f20689c);
                fVar.f20688b = obj;
                return fVar;
            default:
                f fVar2 = new f(this.f20689c, cVar);
                fVar2.f20688b = obj;
                return fVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20687a) {
            case 0:
                return ((f) create((m) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            default:
                f fVar = (f) create((a4.c) obj, (ag.c) obj2);
                r rVar = r.f34459a;
                fVar.invokeSuspend(rVar);
                return rVar;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f20687a;
        kg.c cVar = this.f20689c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                m mVar = (m) this.f20688b;
                kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return cVar.invoke(mVar.b());
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                cVar.invoke((a4.c) this.f20688b);
                return r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f20689c = cVar;
    }
}
