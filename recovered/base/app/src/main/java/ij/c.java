package ij;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nj.d f23887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f23888c;

    public /* synthetic */ c(e eVar, nj.d dVar, int i4) {
        this.f23886a = i4;
        this.f23888c = eVar;
        this.f23887b = dVar;
    }

    @Override // ij.f
    public final cj.e a() {
        int i4 = this.f23886a;
        e eVar = this.f23888c;
        nj.d dVar = this.f23887b;
        int i10 = 0;
        int i11 = 1;
        int i12 = 4;
        switch (i4) {
            case 0:
                mj.b bVar = eVar.f23893a;
                mj.b bVar2 = eVar.f23893a;
                if (bVar.c(22)) {
                    eVar.f23897e = new c(eVar, dVar, i10);
                    return e.b(eVar, (nj.e) bVar2.k());
                }
                if (bVar2.d(4, 3)) {
                    eVar.f23897e = new a(eVar, i12);
                    return e.a(eVar, dVar.f28501b);
                }
                eVar.f23895c.i(new a(eVar, i12));
                HashMap map = e.f23892g;
                return eVar.e(true, false);
            default:
                mj.b bVar3 = eVar.f23893a;
                mj.b bVar4 = eVar.f23893a;
                if (bVar3.c(22)) {
                    eVar.f23897e = new c(eVar, dVar, i11);
                    return e.b(eVar, (nj.e) bVar4.k());
                }
                int i13 = 18;
                if (bVar4.d(4, 15, 20, 3)) {
                    eVar.f23897e = new a(eVar, i13);
                    return e.a(eVar, dVar.f28501b);
                }
                eVar.f23895c.i(new a(eVar, i13));
                HashMap map2 = e.f23892g;
                return eVar.e(true, false);
        }
    }
}
