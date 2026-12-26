package cf;

import com.mcdroid.data.db.AppDatabase_Impl;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(Object obj, Object obj2, int i4, ag.c cVar, int i10) {
        super(2, cVar);
        this.f4107a = i10;
        this.f4110d = obj;
        this.f4111e = obj2;
        this.f4109c = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4107a) {
            case 0:
                return new k1((w1) this.f4110d, (Request) this.f4111e, this.f4109c, cVar, 0);
            case 1:
                return new k1((gf.u) this.f4110d, (gf.m) this.f4111e, this.f4109c, cVar, 1);
            default:
                return new k1((gf.z) this.f4110d, (String) this.f4111e, this.f4109c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4107a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((k1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f4107a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f4108b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                bf.a2 a2Var = new bf.a2(this.f4109c, null, ((w1) this.f4110d).f5139a.b((Request) this.f4111e));
                this.f4108b = 1;
                Object objM = ug.e0.m(a2Var, this);
                return objM == aVar ? aVar : objM;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f4108b;
                if (i10 == 0) {
                    n5.y(obj);
                    gf.u uVar = (gf.u) this.f4110d;
                    gf.m mVar = (gf.m) this.f4111e;
                    String str = mVar.f22630a;
                    String str2 = mVar.f22631b;
                    int i11 = this.f4109c * 20;
                    this.f4108b = 1;
                    if (gf.u.a(uVar, str, str2, i11, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i12 = this.f4108b;
                vf.r rVar = vf.r.f34459a;
                if (i12 == 0) {
                    n5.y(obj);
                    kj kjVar = ((gf.z) this.f4110d).f22865a;
                    String str3 = (String) this.f4111e;
                    this.f4108b = 1;
                    we.m mVar2 = kjVar.f4173a;
                    Object objI = th.I((AppDatabase_Impl) mVar2.f35031a, new ue.y(mVar2, str3, this.f4109c, 2), this);
                    if (objI != aVar3) {
                        objI = rVar;
                    }
                    if (objI == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return rVar;
        }
    }
}
