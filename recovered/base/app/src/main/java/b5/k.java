package b5;

import android.content.Context;
import androidx.room.m0;
import cf.n5;
import cf.th;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import gf.m1;
import j0.h2;
import java.util.ArrayList;
import l0.f1;
import l0.t0;
import lf.e4;
import qf.n1;
import qf.n3;
import qf.o1;
import qf.q0;
import qf.r5;
import t.y0;
import ug.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2073d;

    public /* synthetic */ k(int i4, Object obj, Object obj2, Object obj3) {
        this.f2070a = i4;
        this.f2071b = obj;
        this.f2072c = obj2;
        this.f2073d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0276  */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:155:0x0322  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Type inference failed for: r2v35, types: [cg.i, kg.e] */
    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) throws Throwable {
        j jVar;
        xg.h hVar;
        j0.m mVar;
        k kVar;
        xg.e eVar;
        xg.v vVar;
        k kVar2;
        xg.y yVar;
        Object obj2 = obj;
        ag.c cVar2 = null;
        switch (this.f2070a) {
            case 0:
                if (cVar instanceof j) {
                    jVar = (j) cVar;
                    int i4 = jVar.f2067b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        jVar.f2067b = i4 - Integer.MIN_VALUE;
                    } else {
                        jVar = new j(this, cVar);
                    }
                } else {
                    jVar = new j(this, cVar);
                }
                Object obj3 = jVar.f2066a;
                bg.a aVar = bg.a.f2840a;
                int i10 = jVar.f2067b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        hVar = jVar.f2068c;
                        n5.y(obj3);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj3);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj3);
                xg.h hVar2 = (xg.h) this.f2071b;
                m0 m0Var = (m0) this.f2072c;
                kg.c cVar3 = (kg.c) this.f2073d;
                jVar.f2068c = hVar2;
                jVar.f2067b = 1;
                Object objJ = th.J(jVar, m0Var, cVar3, true, false);
                if (objJ == aVar) {
                    return aVar;
                }
                obj3 = objJ;
                hVar = hVar2;
                jVar.f2068c = null;
                jVar.f2067b = 2;
                if (hVar.emit(obj3, jVar) == aVar) {
                    return aVar;
                }
                return vf.r.f34459a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                vf.r rVar = vf.r.f34459a;
                if (zBooleanValue != ((ServerService) this.f2071b).R) {
                    ((ServerService) this.f2071b).R = zBooleanValue;
                    if (((ServerProcess) this.f2072c).W.f36175a.getValue() == xe.i.f35982c) {
                        ServerService.i((ServerService) this.f2071b, "RUNNING", ((xe.g) this.f2073d).f35955b);
                    }
                }
                return rVar;
            case 2:
                if (cVar instanceof j0.m) {
                    mVar = (j0.m) cVar;
                    int i11 = mVar.f24344e;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        mVar.f24344e = i11 - Integer.MIN_VALUE;
                    } else {
                        mVar = new j0.m(this, cVar);
                    }
                } else {
                    mVar = new j0.m(this, cVar);
                }
                Object obj4 = mVar.f24342c;
                bg.a aVar2 = bg.a.f2840a;
                int i12 = mVar.f24344e;
                if (i12 == 0) {
                    n5.y(obj4);
                    i1 i1Var = (i1) ((kotlin.jvm.internal.c0) this.f2071b).f26126a;
                    if (i1Var != null) {
                        i1Var.cancel(new j0.i());
                        mVar.f24340a = this;
                        mVar.f24341b = obj2;
                        mVar.f24344e = 1;
                        if (i1Var.join(mVar) == aVar2) {
                            return aVar2;
                        }
                    }
                    kVar = this;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = mVar.f24341b;
                    kVar = mVar.f24340a;
                    n5.y(obj4);
                }
                Object obj5 = obj2;
                kotlin.jvm.internal.c0 c0Var = (kotlin.jvm.internal.c0) kVar.f2071b;
                ug.c0 c0Var2 = (ug.c0) kVar.f2072c;
                c0Var.f26126a = ug.e0.D(c0Var2, null, ug.d0.f33525d, new m1((kg.e) kVar.f2073d, obj5, c0Var2, null, 9), 1);
                return vf.r.f34459a;
            case 3:
                w.j jVar2 = (w.j) obj2;
                ArrayList arrayList = (ArrayList) this.f2071b;
                if (jVar2 instanceof w.h) {
                    arrayList.add(jVar2);
                } else if (jVar2 instanceof w.i) {
                    arrayList.remove(((w.i) jVar2).f34481a);
                } else if (jVar2 instanceof w.d) {
                    arrayList.add(jVar2);
                } else if (jVar2 instanceof w.e) {
                    arrayList.remove(((w.e) jVar2).f34473a);
                } else if (jVar2 instanceof w.m) {
                    arrayList.add(jVar2);
                } else if (jVar2 instanceof w.n) {
                    arrayList.remove(((w.n) jVar2).f34485a);
                } else if (jVar2 instanceof w.l) {
                    arrayList.remove(((w.l) jVar2).f34483a);
                }
                ug.e0.D((ug.c0) this.f2072c, null, null, new e5.a((h2) this.f2073d, (w.j) wf.m.u0(arrayList), cVar2, 18), 3);
                return vf.r.f34459a;
            case 4:
                xe.b bVar = (xe.b) obj2;
                vf.r rVar2 = vf.r.f34459a;
                r5 r5Var = (r5) this.f2073d;
                String str = (String) this.f2072c;
                Context context = (Context) this.f2071b;
                sg.i iVar = o1.f30861a;
                String raw = bVar.f35937a;
                kotlin.jvm.internal.m.f(raw, "raw");
                if (sg.k.e0(raw, "Stopping", false) && o1.f30866f.a(o1.f30861a.f(raw, ""))) {
                    n3.b(context, str, r5Var, new e4(24));
                } else {
                    qf.t tVarA = o1.a(bVar.f35937a);
                    if (tVarA instanceof qf.m1) {
                        n3.b(context, str, r5Var, new kf.y((qf.m1) tVarA, 11));
                    } else if (tVarA instanceof n1) {
                        n3.b(context, str, r5Var, new kf.y((n1) tVarA, 12));
                    } else if (tVarA != null) {
                        throw new bb.m(false);
                    }
                }
                return rVar2;
            case 5:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                y0 y0Var = (y0) this.f2072c;
                ((f1) this.f2071b).setValue(Boolean.valueOf(zBooleanValue2 ? ((Boolean) ((kg.e) ((t0) this.f2073d).getValue()).invoke(y0Var.b(), y0Var.f32481c.getValue())).booleanValue() : false));
                return vf.r.f34459a;
            case 6:
                vf.r rVar3 = vf.r.f34459a;
                kotlin.jvm.internal.c0 c0Var3 = (kotlin.jvm.internal.c0) this.f2073d;
                xg.f fVar = (xg.f) this.f2072c;
                if (cVar instanceof xg.e) {
                    eVar = (xg.e) cVar;
                    int i13 = eVar.f36070c;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        eVar.f36070c = i13 - Integer.MIN_VALUE;
                    } else {
                        eVar = new xg.e(this, cVar);
                    }
                } else {
                    eVar = new xg.e(this, cVar);
                }
                Object obj6 = eVar.f36068a;
                bg.a aVar3 = bg.a.f2840a;
                int i14 = eVar.f36070c;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj6);
                    return rVar3;
                }
                n5.y(obj6);
                Object objInvoke = fVar.f36075b.invoke(obj2);
                Object obj7 = c0Var3.f26126a;
                if (obj7 != yg.c.f36620b && kotlin.jvm.internal.m.a(obj7, objInvoke)) {
                    return rVar3;
                }
                c0Var3.f26126a = objInvoke;
                xg.h hVar3 = (xg.h) this.f2071b;
                eVar.f36070c = 1;
                return hVar3.emit(obj2, eVar) == aVar3 ? aVar3 : rVar3;
            case 7:
                vf.r rVar4 = vf.r.f34459a;
                if (cVar instanceof xg.v) {
                    vVar = (xg.v) cVar;
                    int i15 = vVar.f36193e;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        vVar.f36193e = i15 - Integer.MIN_VALUE;
                    } else {
                        vVar = new xg.v(this, cVar);
                    }
                } else {
                    vVar = new xg.v(this, cVar);
                }
                Object objInvoke2 = vVar.f36191c;
                bg.a aVar4 = bg.a.f2840a;
                int i16 = vVar.f36193e;
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 == 2) {
                            obj2 = vVar.f36190b;
                            kVar2 = vVar.f36189a;
                            n5.y(objInvoke2);
                        } else if (i16 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    n5.y(objInvoke2);
                    return rVar4;
                }
                n5.y(objInvoke2);
                if (((kotlin.jvm.internal.x) this.f2072c).f26132a) {
                    xg.h hVar4 = (xg.h) this.f2071b;
                    vVar.f36193e = 1;
                    if (hVar4.emit(obj2, vVar) != aVar4) {
                        return rVar4;
                    }
                } else {
                    ?? r7 = (cg.i) this.f2073d;
                    vVar.f36189a = this;
                    vVar.f36190b = obj2;
                    vVar.f36193e = 2;
                    objInvoke2 = r7.invoke(obj2, vVar);
                    if (objInvoke2 != aVar4) {
                        kVar2 = this;
                    }
                }
                return aVar4;
                if (((Boolean) objInvoke2).booleanValue()) {
                    return rVar4;
                }
                ((kotlin.jvm.internal.x) kVar2.f2072c).f26132a = true;
                xg.h hVar5 = (xg.h) kVar2.f2071b;
                vVar.f36189a = null;
                vVar.f36190b = null;
                vVar.f36193e = 3;
                if (hVar5.emit(obj2, vVar) != aVar4) {
                    return rVar4;
                }
                return aVar4;
            case 8:
                xg.h hVar6 = (xg.h) this.f2071b;
                vf.r rVar5 = vf.r.f34459a;
                if (cVar instanceof xg.y) {
                    yVar = (xg.y) cVar;
                    int i17 = yVar.f36213c;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        yVar.f36213c = i17 - Integer.MIN_VALUE;
                    } else {
                        yVar = new xg.y(this, cVar);
                    }
                } else {
                    yVar = new xg.y(this, cVar);
                }
                Object obj8 = yVar.f36211a;
                bg.a aVar5 = bg.a.f2840a;
                int i18 = yVar.f36213c;
                if (i18 != 0) {
                    if (i18 != 1 && i18 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj8);
                    return rVar5;
                }
                n5.y(obj8);
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.f2072c;
                int i19 = a0Var.f26120a + 1;
                a0Var.f26120a = i19;
                if (i19 < 1) {
                    yVar.f36213c = 1;
                    if (hVar6.emit(obj2, yVar) != aVar5) {
                        return rVar5;
                    }
                } else {
                    Object obj9 = this.f2073d;
                    yVar.f36213c = 2;
                    xg.k.d(hVar6, obj2, obj9, yVar);
                }
                return aVar5;
            default:
                Object objC = yg.c.c((ag.h) this.f2071b, obj2, this.f2072c, (q0) this.f2073d, cVar);
                return objC == bg.a.f2840a ? objC : vf.r.f34459a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(kotlin.jvm.internal.x xVar, xg.h hVar, kg.e eVar) {
        this.f2070a = 7;
        this.f2072c = xVar;
        this.f2071b = hVar;
        this.f2073d = (cg.i) eVar;
    }

    public k(kotlin.jvm.internal.a0 a0Var, xg.h hVar, Object obj) {
        this.f2070a = 8;
        this.f2072c = a0Var;
        this.f2071b = hVar;
        this.f2073d = obj;
    }

    public k(xg.f fVar, kotlin.jvm.internal.c0 c0Var, xg.h hVar) {
        this.f2070a = 6;
        this.f2072c = fVar;
        this.f2073d = c0Var;
        this.f2071b = hVar;
    }

    public k(xg.h hVar, ag.h hVar2) {
        this.f2070a = 9;
        this.f2071b = hVar2;
        this.f2072c = zg.b.m(hVar2);
        this.f2073d = new q0(hVar, (ag.c) null, 26);
    }
}
