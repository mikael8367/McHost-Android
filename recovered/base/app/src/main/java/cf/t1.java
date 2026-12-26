package cf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f4879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(Object obj, String str, long j, ag.c cVar, int i4) {
        super(1, cVar);
        this.f4876a = i4;
        this.f4880e = obj;
        this.f4878c = str;
        this.f4879d = j;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f4876a) {
            case 0:
                return new t1((w1) this.f4880e, this.f4878c, this.f4879d, cVar, 0);
            default:
                return new t1((g3) this.f4880e, this.f4878c, this.f4879d, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f4876a) {
            case 0:
                break;
        }
        return ((t1) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i4 = this.f4876a;
        Object obj2 = this.f4880e;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f4877b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f4877b = 1;
                Serializable serializableC = w1.c((w1) obj2, this.f4878c, this.f4879d, "manifest.json", 2097152, this);
                return serializableC == aVar ? aVar : serializableC;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f4877b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                bh.e eVar = ug.p0.f33590a;
                bh.d dVar = bh.d.f2868b;
                e3 e3Var = new e3((g3) obj2, this.f4878c, this.f4879d, (ag.c) null);
                this.f4877b = 1;
                Object objP = ug.e0.P(dVar, e3Var, this);
                return objP == aVar2 ? aVar2 : objP;
        }
    }
}
