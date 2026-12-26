package yg;

import cf.pj;
import java.util.ArrayList;
import qf.q0;
import ug.c0;
import ug.d0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f36622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wg.a f36624c;

    public e(ag.h hVar, int i4, wg.a aVar) {
        this.f36622a = hVar;
        this.f36623b = i4;
        this.f36624c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // yg.p
    public final xg.g a(ag.h hVar, int i4, wg.a aVar) {
        ag.h hVar2 = this.f36622a;
        ag.h hVarPlus = hVar.plus(hVar2);
        wg.a aVar2 = wg.a.f35065a;
        wg.a aVar3 = this.f36624c;
        int i10 = this.f36623b;
        if (aVar == aVar2) {
            if (i10 != -3) {
                if (i4 == -3) {
                    i4 = i10;
                } else if (i10 != -2) {
                    if (i4 == -2) {
                        i4 = i10;
                    } else {
                        i4 += i10;
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (kotlin.jvm.internal.m.a(hVarPlus, hVar2) && i4 == i10 && aVar == aVar3) ? this : d(hVarPlus, i4, aVar);
    }

    public abstract Object c(wg.u uVar, ag.c cVar);

    @Override // xg.g
    public Object collect(xg.h hVar, ag.c cVar) {
        Object objM = e0.m(new v.c(hVar, this, (ag.c) null, 15), cVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }

    public abstract e d(ag.h hVar, int i4, wg.a aVar);

    public xg.g f() {
        return null;
    }

    public wg.t g(c0 c0Var) {
        int i4 = this.f36623b;
        if (i4 == -3) {
            i4 = -2;
        }
        d0 d0Var = d0.f33524c;
        kg.e q0Var = new q0(this, (ag.c) null, 23);
        wg.t tVar = new wg.t(e0.E(c0Var, this.f36622a), pj.c(i4, 4, this.f36624c));
        tVar.W(d0Var, tVar, q0Var);
        return tVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        ag.i iVar = ag.i.f965a;
        ag.h hVar = this.f36622a;
        if (hVar != iVar) {
            arrayList.add("context=" + hVar);
        }
        int i4 = this.f36623b;
        if (i4 != -3) {
            arrayList.add("capacity=" + i4);
        }
        wg.a aVar = wg.a.f35065a;
        wg.a aVar2 = this.f36624c;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return l.c.m(sb2, wf.m.s0(arrayList, ", ", null, null, null, 62), ']');
    }
}
