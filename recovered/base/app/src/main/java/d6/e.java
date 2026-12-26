package d6;

import af.x2;
import bb.m;
import cf.n5;
import cf.t5;
import df.a3;
import f6.k;
import f6.p;
import f6.x;
import gf.c2;
import vf.r;
import w3.h0;
import w3.r0;
import w3.y0;
import w3.z0;
import xg.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xg.h f19417b;

    public /* synthetic */ e(xg.h hVar, int i4) {
        this.f19416a = i4;
        this.f19417b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0170  */
    /* JADX WARN: Code duplicated, block: B:140:0x020e  */
    /* JADX WARN: Code duplicated, block: B:156:0x024d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) throws Throwable {
        d dVar;
        a3 a3Var;
        k kVar;
        p pVar;
        c2 c2Var;
        w3.p pVar2;
        l0 l0Var;
        int i4 = this.f19416a;
        q6.g gVar = null;
        t5 aVar = q6.b.f30353h;
        r rVar = r.f34459a;
        xg.h hVar = this.f19417b;
        switch (i4) {
            case 0:
                if (cVar instanceof d) {
                    dVar = (d) cVar;
                    int i10 = dVar.f19414b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        dVar.f19414b = i10 - Integer.MIN_VALUE;
                    } else {
                        dVar = new d(this, cVar);
                    }
                } else {
                    dVar = new d(this, cVar);
                }
                Object obj2 = dVar.f19413a;
                bg.a aVar2 = bg.a.f2840a;
                int i11 = dVar.f19414b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj2);
                    return rVar;
                }
                n5.y(obj2);
                if (!(obj instanceof w5.b)) {
                    return rVar;
                }
                dVar.f19414b = 1;
                return hVar.emit(obj, dVar) == aVar2 ? aVar2 : rVar;
            case 1:
                if (cVar instanceof a3) {
                    a3Var = (a3) cVar;
                    int i12 = a3Var.f19747b;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        a3Var.f19747b = i12 - Integer.MIN_VALUE;
                    } else {
                        a3Var = new a3(this, cVar);
                    }
                } else {
                    a3Var = new a3(this, cVar);
                }
                Object obj3 = a3Var.f19746a;
                bg.a aVar3 = bg.a.f2840a;
                int i13 = a3Var.f19747b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj3);
                    return rVar;
                }
                n5.y(obj3);
                Boolean boolValueOf = Boolean.valueOf(((xe.j) obj).j);
                a3Var.f19747b = 1;
                return hVar.emit(boolValueOf, a3Var) == aVar3 ? aVar3 : rVar;
            case 2:
                if (cVar instanceof k) {
                    kVar = (k) cVar;
                    int i14 = kVar.f21633b;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        kVar.f21633b = i14 - Integer.MIN_VALUE;
                    } else {
                        kVar = new k(this, cVar);
                    }
                } else {
                    kVar = new k(this, cVar);
                }
                Object obj4 = kVar.f21632a;
                bg.a aVar4 = bg.a.f2840a;
                int i15 = kVar.f21633b;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj4);
                    return rVar;
                }
                n5.y(obj4);
                long j = ((c1.f) obj).f2957a;
                if (j == c1.f.f2955c) {
                    gVar = q6.g.f30362c;
                } else {
                    q6.e eVar = x.f21651b;
                    if (c1.f.d(j) >= 0.5d && c1.f.b(j) >= 0.5d) {
                        float fD = c1.f.d(j);
                        t5 aVar5 = (Float.isInfinite(fD) || Float.isNaN(fD)) ? aVar : new q6.a(x2.q(c1.f.d(j)));
                        float fB = c1.f.b(j);
                        if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                            aVar = new q6.a(x2.q(c1.f.b(j)));
                        }
                        gVar = new q6.g(aVar5, aVar);
                    }
                }
                if (gVar == null) {
                    return rVar;
                }
                kVar.f21633b = 1;
                return hVar.emit(gVar, kVar) == aVar4 ? aVar4 : rVar;
            case 3:
                if (cVar instanceof p) {
                    pVar = (p) cVar;
                    int i16 = pVar.f21642b;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        pVar.f21642b = i16 - Integer.MIN_VALUE;
                    } else {
                        pVar = new p(this, cVar);
                    }
                } else {
                    pVar = new p(this, cVar);
                }
                Object obj5 = pVar.f21641a;
                bg.a aVar6 = bg.a.f2840a;
                int i17 = pVar.f21642b;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj5);
                    return rVar;
                }
                n5.y(obj5);
                long j10 = ((m2.a) obj).f28095a;
                q6.e eVar2 = x.f21651b;
                if (m2.a.h(j10) != 0 && m2.a.g(j10) != 0) {
                    t5 aVar7 = m2.a.d(j10) ? new q6.a(m2.a.h(j10)) : aVar;
                    if (m2.a.c(j10)) {
                        aVar = new q6.a(m2.a.g(j10));
                    }
                    gVar = new q6.g(aVar7, aVar);
                }
                if (gVar == null) {
                    return rVar;
                }
                pVar.f21642b = 1;
                return hVar.emit(gVar, pVar) == aVar6 ? aVar6 : rVar;
            case 4:
                if (cVar instanceof c2) {
                    c2Var = (c2) cVar;
                    int i18 = c2Var.f22340b;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        c2Var.f22340b = i18 - Integer.MIN_VALUE;
                    } else {
                        c2Var = new c2(this, cVar);
                    }
                } else {
                    c2Var = new c2(this, cVar);
                }
                Object obj6 = c2Var.f22339a;
                bg.a aVar8 = bg.a.f2840a;
                int i19 = c2Var.f22340b;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj6);
                    return rVar;
                }
                n5.y(obj6);
                Boolean boolValueOf2 = Boolean.valueOf(!((Boolean) obj).booleanValue());
                c2Var.f22340b = 1;
                return hVar.emit(boolValueOf2, c2Var) == aVar8 ? aVar8 : rVar;
            case 5:
                if (cVar instanceof w3.p) {
                    pVar2 = (w3.p) cVar;
                    int i20 = pVar2.f34625b;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        pVar2.f34625b = i20 - Integer.MIN_VALUE;
                    } else {
                        pVar2 = new w3.p(this, cVar);
                    }
                } else {
                    pVar2 = new w3.p(this, cVar);
                }
                Object obj7 = pVar2.f34624a;
                bg.a aVar9 = bg.a.f2840a;
                int i21 = pVar2.f34625b;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj7);
                    return rVar;
                }
                n5.y(obj7);
                y0 y0Var = (y0) obj;
                if (y0Var instanceof r0) {
                    throw ((r0) y0Var).f34650b;
                }
                if (y0Var instanceof w3.d) {
                    Object obj8 = ((w3.d) y0Var).f34547b;
                    pVar2.f34625b = 1;
                    return hVar.emit(obj8, pVar2) == aVar9 ? aVar9 : rVar;
                }
                if (y0Var instanceof h0 ? true : y0Var instanceof z0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                throw new m(false);
            default:
                if (cVar instanceof l0) {
                    l0Var = (l0) cVar;
                    int i22 = l0Var.f36127b;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        l0Var.f36127b = i22 - Integer.MIN_VALUE;
                    } else {
                        l0Var = new l0(this, cVar);
                    }
                } else {
                    l0Var = new l0(this, cVar);
                }
                Object obj9 = l0Var.f36126a;
                bg.a aVar10 = bg.a.f2840a;
                int i23 = l0Var.f36127b;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj9);
                    return rVar;
                }
                n5.y(obj9);
                if (obj == null) {
                    return rVar;
                }
                l0Var.f36127b = 1;
                return hVar.emit(obj, l0Var) == aVar10 ? aVar10 : rVar;
        }
    }
}
