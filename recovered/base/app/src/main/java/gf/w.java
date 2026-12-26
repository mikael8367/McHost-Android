package gf;

import cf.df;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f22821b;

    public /* synthetic */ w(z zVar, int i4) {
        this.f22820a = i4;
        this.f22821b = zVar;
    }

    @Override // kg.a
    public final Object invoke() {
        Object objI;
        switch (this.f22820a) {
            case 0:
                try {
                    objI = df.f3539a.b(this.f22821b.f22874k);
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return new vf.i(objI);
            case 1:
                this.f22821b.p();
                break;
            case 2:
                ug.b2 b2Var = this.f22821b.f22889z;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                return vf.r.f34459a;
            case 3:
                this.f22821b.k();
                break;
            default:
                this.f22821b.k();
                break;
        }
        return vf.r.f34459a;
    }
}
