package dd;

import android.util.Log;
import cf.n5;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f19556c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(f1 f1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19554a = i4;
        this.f19556c = f1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19554a) {
            case 0:
                d1 d1Var = new d1(this.f19556c, cVar, 0);
                d1Var.f19555b = obj;
                return d1Var;
            default:
                d1 d1Var2 = new d1(this.f19556c, cVar, 1);
                d1Var2.f19555b = obj;
                return d1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19554a) {
            case 0:
                break;
        }
        return ((d1) create(i0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        boolean z2;
        int i4 = this.f19554a;
        f1 f1Var = this.f19556c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                return i0.a((i0) this.f19555b, null, f1Var.f19584d.a(), null, 5);
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                i0 i0Var = (i0) this.f19555b;
                e0 e0Var = f1Var.f19586f;
                boolean zE = f1Var.e(i0Var);
                Map mapB = i0Var.f19630c;
                if (mapB != null) {
                    e0Var.getClass();
                    if (e0Var.f19566f) {
                        z2 = false;
                    } else {
                        ArrayList arrayListA = t.a(e0Var.f19561a);
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListA.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayListA.get(i10);
                            i10++;
                            f0 f0Var = (f0) obj2;
                            c0 c0Var = (c0) mapB.get(f0Var.f19577a);
                            vf.g gVar = c0Var != null ? new vf.g(f0Var, c0Var) : null;
                            if (gVar != null) {
                                arrayList.add(gVar);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 < size2) {
                                    Object obj3 = arrayList.get(i11);
                                    i11++;
                                    vf.g gVar2 = (vf.g) obj3;
                                    f0 f0Var2 = (f0) gVar2.f34445a;
                                    c0 c0Var2 = (c0) gVar2.f34446b;
                                    String strA = e0Var.a();
                                    String str = f0Var2.f19577a;
                                    int i12 = f0Var2.f19578b;
                                    if (kotlin.jvm.internal.m.a(strA, str)) {
                                        if (i12 == c0Var2.f19540a && kotlin.jvm.internal.m.a((String) e0Var.f19564d.getValue(), c0Var2.f19541b)) {
                                            z2 = false;
                                        }
                                    } else if (i12 == c0Var2.f19540a) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                    if (z2) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z2 = true;
                }
                boolean zD = f1Var.d(i0Var);
                if (z2) {
                    mapB = e0Var.b(wf.u.f35061a);
                } else if (zD) {
                    mapB = e0Var.b(mapB);
                }
                n0 n0Var = z2 ? null : i0Var.f19628a;
                if (!zE && !z2) {
                    return zD ? i0.a(i0Var, null, null, e0Var.b(mapB), 3) : i0Var;
                }
                n0 n0VarA = f1Var.f19582b.a(n0Var);
                t0 t0Var = (t0) f1Var.f19583c;
                ug.e0.D(ug.e0.b(t0Var.f19688e), null, null, new r0(t0Var, n0VarA, null), 3);
                e0Var.f19566f = true;
                return new i0(n0VarA, null, mapB);
        }
    }
}
