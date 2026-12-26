package ze;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f37505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37506d;

    public /* synthetic */ x(l lVar, SharedPreferences sharedPreferences, l0.t0 t0Var, int i4) {
        this.f37503a = i4;
        this.f37504b = lVar;
        this.f37505c = sharedPreferences;
        this.f37506d = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f37503a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-1746271574);
                    l lVar = this.f37504b;
                    boolean zG = oVar.g(lVar);
                    SharedPreferences sharedPreferences = this.f37505c;
                    boolean zI = zG | oVar.i(sharedPreferences);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new c0(lVar, sharedPreferences, this.f37506d, 0);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, c.f37255c, oVar, 805306368, 510);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-1746271574);
                    l lVar2 = this.f37504b;
                    boolean zG2 = oVar2.g(lVar2);
                    SharedPreferences sharedPreferences2 = this.f37505c;
                    boolean zI2 = zG2 | oVar2.i(sharedPreferences2);
                    Object objM2 = oVar2.M();
                    if (zI2 || objM2 == l0.k.f26310a) {
                        objM2 = new c0(lVar2, sharedPreferences2, this.f37506d, 2);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, c.A, oVar2, 805306368, 510);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
