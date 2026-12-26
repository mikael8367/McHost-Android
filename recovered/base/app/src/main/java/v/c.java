package v;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.view.InputEvent;
import cf.fd;
import cf.jd;
import cf.n5;
import com.google.android.gms.internal.ads.uf;
import com.google.android.gms.internal.ads.vy1;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33683e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33679a = i4;
        this.f33683e = obj;
    }

    /* JADX WARN: Type inference failed for: r10v7, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r1v14, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v20, types: [cg.i, kg.f] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33679a) {
            case 0:
                c cVar2 = new c((n1.a0) this.f33682d, (k0) this.f33683e, cVar, 0);
                cVar2.f33681c = obj;
                return cVar2;
            case 1:
                c cVar3 = new c((l) this.f33682d, (ug.i1) this.f33683e, cVar, 1);
                cVar3.f33681c = obj;
                return cVar3;
            case 2:
                c cVar4 = new c((p) this.f33682d, (kg.e) this.f33683e, cVar, 2);
                cVar4.f33681c = obj;
                return cVar4;
            case 3:
                return new c((p) this.f33681c, (u.x0) this.f33682d, (kg.e) this.f33683e, cVar, 3);
            case 4:
                c cVar5 = new c((k0) this.f33683e, (g) this.f33682d, cVar);
                cVar5.f33681c = obj;
                return cVar5;
            case 5:
                c cVar6 = new c((v0) this.f33682d, (c) this.f33683e, cVar, 5);
                cVar6.f33681c = obj;
                return cVar6;
            case 6:
                return new c((kg.f) this.f33681c, (u0) this.f33682d, (n1.q) this.f33683e, cVar);
            case 7:
                return new c((v4.a) this.f33681c, (Uri) this.f33682d, (InputEvent) this.f33683e, cVar, 7);
            case 8:
                c cVar7 = new c((w3.x) this.f33683e, cVar, 8);
                cVar7.f33681c = obj;
                return cVar7;
            case 9:
                c cVar8 = new c((w3.x) this.f33682d, (kg.e) this.f33683e, cVar);
                cVar8.f33681c = obj;
                return cVar8;
            case 10:
                c cVar9 = new c((File) this.f33683e, cVar, 10);
                cVar9.f33681c = obj;
                return cVar9;
            case 11:
                c cVar10 = new c((r5.e) this.f33682d, (w5.d) this.f33683e, cVar, 11);
                cVar10.f33681c = obj;
                return cVar10;
            case 12:
                return new c((h1.g) this.f33681c, (a6.r) this.f33682d, (w5.f) this.f33683e, cVar, 12);
            case 13:
                c cVar11 = new c((wg.x) this.f33682d, this.f33683e, cVar, 13);
                cVar11.f33681c = obj;
                return cVar11;
            case 14:
                c cVar12 = new c((xg.g) this.f33682d, (kg.f) this.f33683e, cVar);
                cVar12.f33681c = obj;
                return cVar12;
            case 15:
                c cVar13 = new c((xg.h) this.f33682d, (yg.e) this.f33683e, cVar, 15);
                cVar13.f33681c = obj;
                return cVar13;
            default:
                return new c((ze.u) this.f33681c, (ze.l) this.f33682d, (l0.t0) this.f33683e, cVar, 16);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f33679a) {
            case 0:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((c) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((c) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((c) create((b0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((c) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((c) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((c) create((wg.u) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((c) create((wg.u) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((c) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((c) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:209:0x0445  */
    /* JADX WARN: Code duplicated, block: B:212:0x044c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0451  */
    /* JADX WARN: Code duplicated, block: B:355:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ug.c0] */
    /* JADX WARN: Type inference failed for: r2v36, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r4v46, types: [cg.i, kg.f] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        xg.h hVar;
        Object objP;
        w3.y0 y0Var;
        xg.h hVar2;
        w3.y0 y0Var2;
        xg.n nVar;
        Object objCollect;
        wg.u uVar;
        vg.c cVar;
        a0.m mVar;
        NetworkCapabilities networkCapabilities;
        Object objI;
        xg.c0 c0Var;
        int i4 = 18;
        int i10 = 4;
        int i11 = 0;
        int i12 = 5;
        int i13 = 2;
        int i14 = 3;
        ag.c cVar2 = null;
        int i15 = 1;
        switch (this.f33679a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                ?? r7 = this.f33680b;
                try {
                    if (r7 == 0) {
                        n5.y(obj);
                        ug.c0 c0Var2 = (ug.c0) this.f33681c;
                        n1.a0 a0Var = (n1.a0) this.f33682d;
                        b bVar = new b(c0Var2, (k0) this.f33683e, null);
                        this.f33681c = c0Var2;
                        this.f33680b = 1;
                        Object objZ0 = a0Var.z0(bVar, this);
                        r7 = objZ0;
                        if (objZ0 == aVar) {
                            return aVar;
                        }
                    } else {
                        if (r7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ug.c0 c0Var3 = (ug.c0) this.f33681c;
                        n5.y(obj);
                        r7 = c0Var3;
                    }
                    break;
                } catch (CancellationException e10) {
                    if (!ug.e0.z(r7)) {
                        throw e10;
                    }
                }
                return vf.r.f34459a;
            case 1:
                l lVar = (l) this.f33682d;
                b2 b2Var = lVar.U;
                bg.a aVar2 = bg.a.f2840a;
                int i16 = this.f33680b;
                if (i16 == 0) {
                    n5.y(obj);
                    y0 y0Var3 = (y0) this.f33681c;
                    b2Var.f33678e = l.z0(lVar);
                    b1.e eVar = new b1.e(14, lVar, y0Var3, (ug.i1) this.f33683e);
                    s1.f0 f0Var = new s1.f0(lVar, 13);
                    this.f33680b = 1;
                    if (b2Var.a(eVar, f0Var, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                l0.a1 a1Var = ((p) this.f33682d).f33796d;
                bg.a aVar3 = bg.a.f2840a;
                int i17 = this.f33680b;
                try {
                    if (i17 == 0) {
                        n5.y(obj);
                        y0 y0Var4 = (y0) this.f33681c;
                        a1Var.setValue(Boolean.TRUE);
                        kg.e eVar2 = (kg.e) this.f33683e;
                        this.f33680b = 1;
                        if (eVar2.invoke(y0Var4, this) == aVar3) {
                            return aVar3;
                        }
                    } else {
                        if (i17 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    a1Var.setValue(Boolean.FALSE);
                    return vf.r.f34459a;
                } catch (Throwable th2) {
                    a1Var.setValue(Boolean.FALSE);
                    throw th2;
                }
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i18 = this.f33680b;
                if (i18 == 0) {
                    n5.y(obj);
                    p pVar = (p) this.f33681c;
                    u.z0 z0Var = pVar.f33795c;
                    o oVar = pVar.f33794b;
                    u.x0 x0Var = (u.x0) this.f33682d;
                    c cVar3 = new c(pVar, (kg.e) this.f33683e, cVar2, i13);
                    this.f33680b = 1;
                    z0Var.getClass();
                    if (ug.e0.m(new fd(x0Var, z0Var, cVar3, oVar, null), this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i19 = this.f33680b;
                if (i19 == 0) {
                    n5.y(obj);
                    b0 b0Var = (b0) this.f33681c;
                    k0 k0Var = (k0) this.f33683e;
                    k0Var.f33751b0 = b0Var;
                    g gVar = (g) this.f33682d;
                    j0 j0Var = k0Var.f33752c0;
                    this.f33680b = 1;
                    if (gVar.invoke(j0Var, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                int i20 = this.f33680b;
                if (i20 == 0) {
                    n5.y(obj);
                    y0 y0Var5 = (y0) this.f33681c;
                    v0 v0Var = (v0) this.f33682d;
                    v0Var.f33846b = y0Var5;
                    c cVar4 = (c) this.f33683e;
                    this.f33680b = 1;
                    if (cVar4.invoke(v0Var, this) == aVar6) {
                        return aVar6;
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i21 = this.f33680b;
                if (i21 == 0) {
                    n5.y(obj);
                    ?? r10 = (cg.i) this.f33681c;
                    u0 u0Var = (u0) this.f33682d;
                    c1.c cVar5 = new c1.c(((n1.q) this.f33683e).f28319c);
                    this.f33680b = 1;
                    if (r10.invoke(u0Var, cVar5, this) == aVar7) {
                        return aVar7;
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 7:
                bg.a aVar8 = bg.a.f2840a;
                int i22 = this.f33680b;
                if (i22 == 0) {
                    n5.y(obj);
                    x4.c cVar6 = ((v4.a) this.f33681c).f34003a;
                    Uri uri = (Uri) this.f33682d;
                    InputEvent inputEvent = (InputEvent) this.f33683e;
                    this.f33680b = 1;
                    if (cVar6.e(uri, inputEvent, this) == aVar8) {
                        return aVar8;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 8:
                vf.r rVar = vf.r.f34459a;
                w3.x xVar = (w3.x) this.f33683e;
                bg.a aVar9 = bg.a.f2840a;
                int i23 = this.f33680b;
                if (i23 == 0) {
                    n5.y(obj);
                    hVar = (xg.h) this.f33681c;
                    this.f33681c = hVar;
                    this.f33680b = 1;
                    objP = ug.e0.P(xVar.f34696c.getCoroutineContext(), new w3.n(xVar, cVar2, i13), this);
                    if (objP != aVar9) {
                    }
                    return aVar9;
                }
                if (i23 == 1) {
                    hVar = (xg.h) this.f33681c;
                    n5.y(obj);
                    objP = obj;
                } else {
                    if (i23 != 2) {
                        if (i23 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        return rVar;
                    }
                    y0Var2 = (w3.d) this.f33682d;
                    hVar2 = (xg.h) this.f33681c;
                    n5.y(obj);
                }
                xg.h hVar3 = hVar2;
                y0Var = y0Var2;
                hVar = hVar3;
                nVar = new xg.n(new d6.f(new xg.p(new androidx.room.m(i12, new xg.p(new w3.n(xVar, cVar2, i11), xVar.f34701h.f1751a), new jd(i13, cVar2, i10)), new af.w(y0Var, cVar2, 24)), i15), new w3.o(xVar, (ag.c) null));
                this.f33681c = null;
                this.f33682d = null;
                this.f33680b = 3;
                if (hVar instanceof xg.n1) {
                    throw ((xg.n1) hVar).f36151a;
                }
                objCollect = nVar.collect(hVar, this);
                if (objCollect != aVar9) {
                    objCollect = rVar;
                }
                if (objCollect != aVar9) {
                    return rVar;
                }
                return aVar9;
                y0Var = (w3.y0) objP;
                if (y0Var instanceof w3.d) {
                    w3.d dVar = (w3.d) y0Var;
                    Object obj2 = dVar.f34547b;
                    this.f33681c = hVar;
                    this.f33682d = dVar;
                    this.f33680b = 2;
                    if (hVar.emit(obj2, this) != aVar9) {
                        hVar2 = hVar;
                        y0Var2 = y0Var;
                        xg.h hVar4 = hVar2;
                        y0Var = y0Var2;
                        hVar = hVar4;
                        nVar = new xg.n(new d6.f(new xg.p(new androidx.room.m(i12, new xg.p(new w3.n(xVar, cVar2, i11), xVar.f34701h.f1751a), new jd(i13, cVar2, i10)), new af.w(y0Var, cVar2, 24)), i15), new w3.o(xVar, (ag.c) null));
                        this.f33681c = null;
                        this.f33682d = null;
                        this.f33680b = 3;
                        if (hVar instanceof xg.n1) {
                            throw ((xg.n1) hVar).f36151a;
                        }
                        objCollect = nVar.collect(hVar, this);
                        if (objCollect != aVar9) {
                            objCollect = rVar;
                        }
                        if (objCollect != aVar9) {
                            return rVar;
                        }
                    }
                } else {
                    if (y0Var instanceof w3.z0) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                    if (y0Var instanceof w3.r0) {
                        throw ((w3.r0) y0Var).f34650b;
                    }
                    if (y0Var instanceof w3.h0) {
                        return rVar;
                    }
                    nVar = new xg.n(new d6.f(new xg.p(new androidx.room.m(i12, new xg.p(new w3.n(xVar, cVar2, i11), xVar.f34701h.f1751a), new jd(i13, cVar2, i10)), new af.w(y0Var, cVar2, 24)), i15), new w3.o(xVar, (ag.c) null));
                    this.f33681c = null;
                    this.f33682d = null;
                    this.f33680b = 3;
                    if (hVar instanceof xg.n1) {
                        throw ((xg.n1) hVar).f36151a;
                    }
                    objCollect = nVar.collect(hVar, this);
                    if (objCollect != aVar9) {
                        objCollect = rVar;
                    }
                    if (objCollect != aVar9) {
                        return rVar;
                    }
                }
                return aVar9;
            case 9:
                w3.x xVar2 = (w3.x) this.f33682d;
                bg.a aVar10 = bg.a.f2840a;
                int i24 = this.f33680b;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ug.c0 c0Var4 = (ug.c0) this.f33681c;
                ug.t tVarA = ug.e0.a();
                w3.j0 j0Var2 = new w3.j0((cg.i) this.f33683e, tVarA, xVar2.f34701h.b(), c0Var4.getCoroutineContext());
                we.m mVar2 = xVar2.f34704l;
                Object objF = ((wg.h) mVar2.f35033c).f(j0Var2);
                if (objF instanceof wg.m) {
                    Throwable th3 = ((wg.m) objF).f35107a;
                    if (th3 == null) {
                        throw new vy1("Channel was closed normally");
                    }
                    throw th3;
                }
                if (objF instanceof wg.n) {
                    throw new IllegalStateException("Check failed.");
                }
                if (((AtomicInteger) ((n6.d) mVar2.f35034d).f28400a).getAndIncrement() == 0) {
                    ug.e0.D((ug.c0) mVar2.f35031a, null, null, new qf.q0(mVar2, cVar2, i4), 3);
                }
                this.f33680b = 1;
                Object objM = tVarA.m(this);
                return objM == aVar10 ? aVar10 : objM;
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                int i25 = this.f33680b;
                if (i25 != 0) {
                    if (i25 == 1) {
                        cVar = (vg.c) this.f33682d;
                        uVar = (wg.u) this.f33681c;
                        n5.y(obj);
                    } else {
                        if (i25 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                uVar = (wg.u) this.f33681c;
                File file = (File) this.f33683e;
                a2 a2Var = new a2(i15, file, uVar);
                Object obj3 = w3.q0.f34641b;
                File parentFile = file.getParentFile();
                kotlin.jvm.internal.m.c(parentFile);
                String key = parentFile.getCanonicalFile().getPath();
                synchronized (w3.q0.f34641b) {
                    try {
                        LinkedHashMap linkedHashMap = w3.q0.f34642c;
                        kotlin.jvm.internal.m.e(key, "key");
                        Object q0Var = linkedHashMap.get(key);
                        if (q0Var == null) {
                            q0Var = new w3.q0(key);
                            linkedHashMap.put(key, q0Var);
                        }
                        w3.q0 q0Var2 = (w3.q0) q0Var;
                        q0Var2.f34643a.add(a2Var);
                        if (q0Var2.f34643a.size() == 1) {
                            q0Var2.startWatching();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                vg.c cVar7 = new vg.c(i15, key, a2Var);
                vf.r rVar2 = vf.r.f34459a;
                this.f33681c = uVar;
                this.f33682d = cVar7;
                this.f33680b = 1;
                if (((wg.t) uVar).f35115d.g(this, rVar2) == aVar11) {
                    return aVar11;
                }
                cVar = cVar7;
                s1.f0 f0Var2 = new s1.f0(cVar, i4);
                this.f33681c = null;
                this.f33682d = null;
                this.f33680b = 2;
                if (d9.a.d(uVar, f0Var2, this) == aVar11) {
                    return aVar11;
                }
                return vf.r.f34459a;
            case 11:
                bg.a aVar12 = bg.a.f2840a;
                int i26 = this.f33680b;
                if (i26 == 0) {
                    n5.y(obj);
                    wg.u uVar2 = (wg.u) this.f33681c;
                    NetworkRequest networkRequestA = ((r5.e) this.f33682d).a();
                    if (networkRequestA == null) {
                        wg.t tVar = (wg.t) uVar2;
                        tVar.getClass();
                        tVar.Y(null);
                        return vf.r.f34459a;
                    }
                    a2 a2Var2 = new a2(i14, ug.e0.D(uVar2, null, null, new qf.q0((w5.d) this.f33683e, uVar2, cVar2, 20), 3), uVar2);
                    if (Build.VERSION.SDK_INT >= 30) {
                        w5.g gVar2 = w5.g.f34726a;
                        ConnectivityManager connectivityManager = ((w5.d) this.f33683e).f34721a;
                        gVar2.getClass();
                        synchronized (w5.g.f34727b) {
                            try {
                                LinkedHashMap linkedHashMap2 = w5.g.f34728c;
                                boolean zIsEmpty = linkedHashMap2.isEmpty();
                                linkedHashMap2.put(a2Var2, networkRequestA);
                                if (zIsEmpty) {
                                    r5.v.e().a(w5.i.f34732a, "NetworkRequestConstraintController register shared callback");
                                    connectivityManager.registerDefaultNetworkCallback(gVar2);
                                }
                                r5.v.e().a(w5.i.f34732a, "NetworkRequestConstraintController send initial capabilities");
                                if (w5.g.f34730e) {
                                    networkCapabilities = w5.g.f34729d;
                                } else {
                                    networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                                    w5.g.f34729d = networkCapabilities;
                                    w5.g.f34730e = true;
                                }
                                a2Var2.invoke(networkRequestA.canBeSatisfiedBy(networkCapabilities) ? w5.a.f34719a : new w5.b(7));
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        mVar = new a0.m(i12, a2Var2, connectivityManager, gVar2);
                    } else {
                        int i27 = uf.f13577c;
                        ConnectivityManager connectivityManager2 = ((w5.d) this.f33683e).f34721a;
                        uf ufVar = new uf(a2Var2);
                        kotlin.jvm.internal.x xVar3 = new kotlin.jvm.internal.x();
                        try {
                            r5.v.e().a(w5.i.f34732a, "NetworkRequestConstraintController register callback");
                            connectivityManager2.registerNetworkCallback(networkRequestA, ufVar);
                            xVar3.f26132a = true;
                        } catch (RuntimeException e11) {
                            if (!sg.r.P(e11.getClass().getName(), "TooManyRequestsException", false)) {
                                throw e11;
                            }
                            r5.v.e().b(w5.i.f34732a, "NetworkRequestConstraintController couldn't register callback", e11);
                            a2Var2.invoke(new w5.b(7));
                        }
                        mVar = new a0.m(i10, xVar3, connectivityManager2, ufVar);
                    }
                    s1.f0 f0Var3 = new s1.f0(mVar);
                    this.f33680b = 1;
                    if (d9.a.d(uVar2, f0Var3, this) == aVar12) {
                        return aVar12;
                    }
                    break;
                } else {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 12:
                a6.r rVar3 = (a6.r) this.f33682d;
                bg.a aVar13 = bg.a.f2840a;
                int i28 = this.f33680b;
                if (i28 == 0) {
                    n5.y(obj);
                    xg.g gVarM = ((h1.g) this.f33681c).m(rVar3);
                    androidx.room.l lVar2 = new androidx.room.l(11, (w5.f) this.f33683e, rVar3);
                    this.f33680b = 1;
                    if (gVarM.collect(lVar2, this) == aVar13) {
                        return aVar13;
                    }
                } else {
                    if (i28 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 13:
                Object mVar3 = vf.r.f34459a;
                bg.a aVar14 = bg.a.f2840a;
                int i29 = this.f33680b;
                try {
                    if (i29 == 0) {
                        n5.y(obj);
                        wg.x xVar4 = (wg.x) this.f33682d;
                        Object obj4 = this.f33683e;
                        this.f33680b = 1;
                        if (xVar4.g(this, obj4) == aVar14) {
                            return aVar14;
                        }
                    } else {
                        if (i29 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    objI = mVar3;
                    break;
                } catch (Throwable th6) {
                    objI = n5.i(th6);
                }
                if (objI instanceof vf.h) {
                    mVar3 = new wg.m(vf.i.b(objI));
                }
                return new wg.o(mVar3);
            case 14:
                bg.a aVar15 = bg.a.f2840a;
                int i30 = this.f33680b;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0Var = (xg.c0) this.f33681c;
                    try {
                        n5.y(obj);
                    } catch (yg.a e12) {
                        e = e12;
                        if (e.f36614a == c0Var) {
                            throw e;
                        }
                        ug.e0.o(getContext());
                    }
                    break;
                } else {
                    n5.y(obj);
                    xg.h hVar5 = (xg.h) this.f33681c;
                    xg.g gVar3 = (xg.g) this.f33682d;
                    xg.c0 c0Var5 = new xg.c0((cg.i) this.f33683e, hVar5);
                    try {
                        this.f33681c = c0Var5;
                        this.f33680b = 1;
                        if (gVar3.collect(c0Var5, this) == aVar15) {
                            return aVar15;
                        }
                    } catch (yg.a e13) {
                        e = e13;
                        c0Var = c0Var5;
                        if (e.f36614a == c0Var) {
                            throw e;
                        }
                        ug.e0.o(getContext());
                    }
                }
                return vf.r.f34459a;
            case 15:
                vf.r rVar4 = vf.r.f34459a;
                bg.a aVar16 = bg.a.f2840a;
                int i31 = this.f33680b;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar4;
                }
                n5.y(obj);
                ug.c0 c0Var6 = (ug.c0) this.f33681c;
                xg.h hVar6 = (xg.h) this.f33682d;
                wg.t tVarG = ((yg.e) this.f33683e).g(c0Var6);
                this.f33680b = 1;
                Object objN = xg.k.n(hVar6, tVarG, true, this);
                if (objN != aVar16) {
                    objN = rVar4;
                }
                return objN == aVar16 ? aVar16 : rVar4;
            default:
                bg.a aVar17 = bg.a.f2840a;
                int i32 = this.f33680b;
                if (i32 == 0) {
                    n5.y(obj);
                    ze.u uVar3 = (ze.u) this.f33681c;
                    String str = ((ze.l) this.f33682d).f37347a;
                    boolean zBooleanValue = ((Boolean) ((l0.t0) this.f33683e).getValue()).booleanValue();
                    this.f33680b = 1;
                    if (uVar3.n(str, zBooleanValue, this) == aVar17) {
                        return aVar17;
                    }
                } else {
                    if (i32 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33679a = i4;
        this.f33682d = obj;
        this.f33683e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33679a = i4;
        this.f33681c = obj;
        this.f33682d = obj2;
        this.f33683e = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(kg.f fVar, u0 u0Var, n1.q qVar, ag.c cVar) {
        super(2, cVar);
        this.f33679a = 6;
        this.f33681c = (cg.i) fVar;
        this.f33682d = u0Var;
        this.f33683e = qVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k0 k0Var, g gVar, ag.c cVar) {
        super(2, cVar);
        this.f33679a = 4;
        this.f33683e = k0Var;
        this.f33682d = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(w3.x xVar, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f33679a = 9;
        this.f33682d = xVar;
        this.f33683e = (cg.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(xg.g gVar, kg.f fVar, ag.c cVar) {
        super(2, cVar);
        this.f33679a = 14;
        this.f33682d = gVar;
        this.f33683e = (cg.i) fVar;
    }
}
