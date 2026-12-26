package ij;

import cj.g;
import cj.h;
import nj.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f23891c;

    public /* synthetic */ d(e eVar, boolean z2, int i4) {
        this.f23889a = i4;
        this.f23891c = eVar;
        this.f23890b = z2;
    }

    @Override // ij.f
    public final cj.e a() {
        switch (this.f23889a) {
            case 0:
                e eVar = this.f23891c;
                oj.a aVar = eVar.f23896d;
                oj.a aVar2 = eVar.f23895c;
                mj.b bVar = eVar.f23893a;
                boolean zC = bVar.c(22);
                boolean z2 = this.f23890b;
                if (zC) {
                    eVar.f23897e = new d(eVar, z2, 0);
                    return e.b(eVar, (nj.e) bVar.k());
                }
                if (!bVar.c(11)) {
                    if (!z2) {
                        if (!bVar.c(10)) {
                            k kVarM = bVar.m();
                            throw new aj.d("while parsing a flow mapping", (bj.a) aVar.h(), "expected ',' or '}', but got ".concat(l.c.z(kVarM.a())), kVarM.f28500a, null);
                        }
                        bVar.k();
                        if (bVar.c(22)) {
                            eVar.f23897e = new d(eVar, true, 0);
                            return e.b(eVar, (nj.e) bVar.k());
                        }
                    }
                    if (bVar.c(15)) {
                        k kVarK = bVar.k();
                        if (bVar.d(20, 10, 11)) {
                            eVar.f23897e = new a(eVar, 12);
                            return e.a(eVar, kVarK.f28501b);
                        }
                        aVar2.i(new a(eVar, 12));
                        return eVar.e(false, false);
                    }
                    if (!bVar.c(11)) {
                        aVar2.i(new a(eVar, 10));
                        return eVar.e(false, false);
                    }
                }
                k kVarK2 = bVar.k();
                g gVar = new g(kVarK2.f28500a, kVarK2.f28501b, 0);
                aVar.h();
                if (bVar.c(22)) {
                    eVar.f23897e = new a(eVar, 9);
                } else {
                    eVar.f23897e = (f) aVar2.h();
                }
                return gVar;
            default:
                e eVar2 = this.f23891c;
                oj.a aVar3 = eVar2.f23895c;
                oj.a aVar4 = eVar2.f23896d;
                mj.b bVar2 = eVar2.f23893a;
                boolean zC2 = bVar2.c(22);
                boolean z8 = this.f23890b;
                if (zC2) {
                    eVar2.f23897e = new d(eVar2, z8, 1);
                    return e.b(eVar2, (nj.e) bVar2.k());
                }
                if (!bVar2.c(13)) {
                    if (!z8) {
                        if (!bVar2.c(10)) {
                            k kVarM2 = bVar2.m();
                            throw new aj.d("while parsing a flow sequence", (bj.a) aVar4.h(), "expected ',' or ']', but got ".concat(l.c.z(kVarM2.a())), kVarM2.f28500a, null);
                        }
                        bVar2.k();
                        if (bVar2.c(22)) {
                            eVar2.f23897e = new d(eVar2, true, 1);
                            return e.b(eVar2, (nj.e) bVar2.k());
                        }
                    }
                    if (bVar2.c(15)) {
                        k kVarM3 = bVar2.m();
                        h hVar = new h(null, null, true, kVarM3.f28500a, kVarM3.f28501b, xi.a.FLOW);
                        eVar2.f23897e = new a(eVar2, 14);
                        return hVar;
                    }
                    if (!bVar2.c(13)) {
                        aVar3.i(new d(eVar2, false, 1));
                        return eVar2.e(false, false);
                    }
                }
                k kVarK3 = bVar2.k();
                g gVar2 = new g(kVarK3.f28500a, kVarK3.f28501b, 1);
                if (bVar2.c(22)) {
                    eVar2.f23897e = new a(eVar2, 9);
                } else {
                    eVar2.f23897e = (f) aVar3.h();
                }
                aVar4.h();
                return gVar2;
        }
    }
}
