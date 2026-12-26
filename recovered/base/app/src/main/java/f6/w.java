package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f21649b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(String str, int i4) {
        super(1);
        this.f21648a = i4;
        this.f21649b = str;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f21648a;
        vf.r rVar = vf.r.f34459a;
        String str = this.f21649b;
        switch (i4) {
            case 0:
                y1.j jVar = (y1.j) obj;
                y1.s.d(jVar, str);
                y1.s.f(jVar, 5);
                return rVar;
            case 1:
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36443d;
                qg.p pVar = y1.s.f36466a[2];
                tVar.a((y1.j) obj, str);
                return rVar;
            case 2:
                y1.s.d((y1.j) obj, str);
                return rVar;
            case 3:
                y1.j jVar2 = (y1.j) obj;
                y1.s.d(jVar2, str);
                y1.s.f(jVar2, 5);
                return rVar;
            case 4:
                qg.p[] pVarArr2 = y1.s.f36466a;
                y1.t tVar2 = y1.q.f36443d;
                qg.p pVar2 = y1.s.f36466a[2];
                tVar2.a((y1.j) obj, str);
                return rVar;
            case 5:
                qg.p[] pVarArr3 = y1.s.f36466a;
                ((y1.j) obj).d(y1.q.D, str);
                return rVar;
            case 6:
                return Boolean.valueOf(kotlin.jvm.internal.m.a((String) obj, str));
            case 7:
                y1.s.h((y1.j) obj, str);
                return rVar;
            case 8:
                y1.j jVar3 = (y1.j) obj;
                y1.s.d(jVar3, str);
                y1.s.f(jVar3, 5);
                return rVar;
            default:
                y1.s.d((y1.j) obj, str);
                return rVar;
        }
    }
}
