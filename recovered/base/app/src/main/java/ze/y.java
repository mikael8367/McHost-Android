package ze;

import j0.a7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37508b;

    public /* synthetic */ y(l lVar, int i4) {
        this.f37507a = i4;
        this.f37508b = lVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f37507a;
        vf.r rVar = vf.r.f34459a;
        l lVar = this.f37508b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    m mVar = m.f37368a;
                    a7.b(m.l(lVar.f37352f), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    m mVar2 = m.f37368a;
                    a7.b(m.l(lVar.f37352f), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
        }
        return rVar;
    }
}
