package df;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f20179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20180d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(v vVar, m mVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20177a = i4;
        this.f20179c = vVar;
        this.f20180d = mVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20177a) {
            case 0:
                t tVar = new t(this.f20179c, this.f20180d, cVar, 0);
                tVar.f20178b = obj;
                return tVar;
            default:
                t tVar2 = new t(this.f20179c, this.f20180d, cVar, 1);
                tVar2.f20178b = obj;
                return tVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20177a) {
            case 0:
                break;
        }
        return ((t) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Object objI2;
        int i4 = this.f20177a;
        m mVar = this.f20180d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                v vVar = this.f20179c;
                try {
                    String str = mVar.f20031d;
                    String str2 = mVar.f20032e;
                    int i10 = mVar.f20029b;
                    String str3 = mVar.f20033f;
                    f fVar = v.f20223d;
                    vVar.d(str, str2, i10, str3);
                    objI = vf.r.f34459a;
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return new vf.i(objI);
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                v vVar2 = this.f20179c;
                try {
                    String str4 = mVar.f20031d;
                    String str5 = mVar.f20032e;
                    int i11 = mVar.f20029b;
                    int i12 = mVar.f20030c;
                    String str6 = mVar.f20033f;
                    String str7 = mVar.f20034g;
                    int i13 = mVar.f20035h;
                    f fVar2 = v.f20223d;
                    objI2 = Boolean.valueOf(vVar2.b(str4, str5, i11, i12, str6, str7, i13).f19798a);
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                return objI2 instanceof vf.h ? Boolean.FALSE : objI2;
        }
    }
}
