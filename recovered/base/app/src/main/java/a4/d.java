package a4;

import cf.n5;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cg.i f174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(kg.e eVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f171a = i4;
        switch (i4) {
            case 1:
                this.f174d = (cg.i) eVar;
                super(2, cVar);
                break;
            default:
                this.f174d = (cg.i) eVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f171a) {
            case 0:
                d dVar = new d(this.f174d, cVar, 0);
                dVar.f173c = obj;
                return dVar;
            default:
                d dVar2 = new d(this.f174d, cVar, 1);
                dVar2.f173c = obj;
                return dVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c cVar = (c) obj;
        ag.c cVar2 = (ag.c) obj2;
        switch (this.f171a) {
            case 0:
                break;
        }
        return ((d) create(cVar, cVar2)).invokeSuspend(r.f34459a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r5v14, types: [cg.i, kg.e] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f171a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f172b;
                if (i4 == 0) {
                    n5.y(obj);
                    c cVar = (c) this.f173c;
                    this.f172b = 1;
                    obj = this.f174d.invoke(cVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                c cVar2 = (c) obj;
                m.d(cVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
                ((AtomicBoolean) cVar2.f170b.f35910b).set(true);
                return cVar2;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f172b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c cVar3 = (c) this.f173c;
                    n5.y(obj);
                    return cVar3;
                }
                n5.y(obj);
                c cVar4 = new c(z.z0(((c) this.f173c).a()), false);
                this.f173c = cVar4;
                this.f172b = 1;
                return this.f174d.invoke(cVar4, this) == aVar2 ? aVar2 : cVar4;
        }
    }
}
