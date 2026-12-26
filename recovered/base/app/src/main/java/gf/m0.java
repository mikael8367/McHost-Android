package gf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f22656b;

    public /* synthetic */ m0(z zVar, int i4) {
        this.f22655a = i4;
        this.f22656b = zVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f22655a) {
            case 0:
                ug.e0.I(ag.i.f965a, new k0(this.f22656b, (String) obj, (File) obj2, null, 1));
                break;
            default:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(5004770);
                    z zVar = this.f22656b;
                    boolean zI = oVar.i(zVar);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new w(zVar, 4);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, lf.q.A1, oVar, 805306368, 510);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
