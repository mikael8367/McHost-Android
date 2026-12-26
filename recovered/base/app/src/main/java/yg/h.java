package yg;

import androidx.room.f1;
import cf.n5;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36626a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f36629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xg.h f36630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, xg.h hVar, ag.c cVar) {
        super(2, cVar);
        this.f36629d = jVar;
        this.f36630e = hVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f36626a) {
            case 0:
                return new h(this.f36629d, this.f36630e, this.f36628c, cVar);
            default:
                h hVar = new h(this.f36629d, this.f36630e, cVar);
                hVar.f36628c = obj;
                return hVar;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f36626a) {
            case 0:
                break;
        }
        return ((h) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [cg.i, kg.f] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f36626a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f36627b;
                if (i4 == 0) {
                    n5.y(obj);
                    kg.f r10 = (kg.f) this.f36629d.f36636e;
                    Object obj2 = this.f36628c;
                    this.f36627b = 1;
                    if (r10.invoke(this.f36630e, obj2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f36627b;
                if (i10 == 0) {
                    n5.y(obj);
                    c0 c0Var = (c0) this.f36628c;
                    kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
                    j jVar = this.f36629d;
                    xg.g gVar = jVar.f36625d;
                    f1 f1Var = new f1(c0Var2, c0Var, jVar, this.f36630e);
                    this.f36627b = 1;
                    if (gVar.collect(f1Var, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, xg.h hVar, Object obj, ag.c cVar) {
        super(2, cVar);
        this.f36629d = jVar;
        this.f36630e = hVar;
        this.f36628c = obj;
    }
}
