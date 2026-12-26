package gf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f22688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f22689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(u uVar, m mVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22686a = i4;
        this.f22688c = uVar;
        this.f22689d = mVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22686a) {
            case 0:
                return new p(this.f22688c, this.f22689d, cVar, 0);
            case 1:
                return new p(this.f22688c, this.f22689d, cVar, 1);
            case 2:
                return new p(this.f22688c, this.f22689d, cVar, 2);
            default:
                return new p(this.f22688c, this.f22689d, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22686a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((p) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22686a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22687b;
                if (i4 == 0) {
                    n5.y(obj);
                    m mVar = this.f22689d;
                    String str = mVar.f22630a;
                    String str2 = mVar.f22631b;
                    this.f22687b = 1;
                    if (u.a(this.f22688c, str, str2, 0, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22687b;
                if (i10 == 0) {
                    n5.y(obj);
                    m mVar2 = this.f22689d;
                    String str3 = mVar2.f22630a;
                    String str4 = mVar2.f22631b;
                    this.f22687b = 1;
                    if (u.a(this.f22688c, str3, str4, 0, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f22687b;
                if (i11 == 0) {
                    n5.y(obj);
                    m mVar3 = this.f22689d;
                    String str5 = mVar3.f22630a;
                    String str6 = mVar3.f22631b;
                    int i12 = mVar3.f22635f;
                    this.f22687b = 1;
                    if (u.a(this.f22688c, str5, str6, i12, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i13 = this.f22687b;
                if (i13 == 0) {
                    n5.y(obj);
                    m mVar4 = this.f22689d;
                    String str7 = mVar4.f22630a;
                    String str8 = mVar4.f22631b;
                    this.f22687b = 1;
                    if (u.a(this.f22688c, str7, str8, 0, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
