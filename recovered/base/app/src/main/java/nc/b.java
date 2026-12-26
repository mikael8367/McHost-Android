package nc;

import af.y2;
import cc.d;
import cf.j3;
import ra.e;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y2 f28452b;

    public /* synthetic */ b(y2 y2Var, int i4) {
        this.f28451a = i4;
        this.f28452b = y2Var;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f28451a) {
            case 0:
                e eVar = (e) this.f28452b.f943a;
                j3.e(eVar);
                return eVar;
            case 1:
                d dVar = (d) this.f28452b.f944b;
                j3.e(dVar);
                return dVar;
            case 2:
                bc.b bVar = (bc.b) this.f28452b.f945c;
                j3.e(bVar);
                return bVar;
            default:
                bc.b bVar2 = (bc.b) this.f28452b.f946d;
                j3.e(bVar2);
                return bVar2;
        }
    }
}
