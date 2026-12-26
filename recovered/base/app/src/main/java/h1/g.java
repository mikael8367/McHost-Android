package h1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements t.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22978a;

    public g(int i4) {
        switch (i4) {
            case 1:
                this.f22978a = new ArrayList();
                break;
            default:
                this.f22978a = new ArrayList(32);
                break;
        }
    }

    public void a(float f10, float f11, float f12, float f13, boolean z2) {
        this.f22978a.add(new s(f10, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, z2, f12, f13));
    }

    public boolean b(a6.r rVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f22978a;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((x5.d) obj).a(rVar)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            r5.v.e().a(w5.i.f34732a, "Work " + rVar.f222a + " constrained by " + wf.m.s0(arrayList, null, null, null, w5.h.f34731a, 31));
        }
        return arrayList.isEmpty();
    }

    public void c() {
        this.f22978a.add(k.f23016c);
    }

    public void d(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f22978a.add(new l(f10, f11, f12, f13, f14, f15));
    }

    public void e(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f22978a.add(new t(f10, f11, f12, f13, f14, f15));
    }

    public void f(float f10) {
        this.f22978a.add(new m(f10));
    }

    public void g(float f10) {
        this.f22978a.add(new u(f10));
    }

    @Override // t.o
    public t.x get(int i4) {
        return (t.y) this.f22978a.get(i4);
    }

    public void h(float f10, float f11) {
        this.f22978a.add(new n(f10, f11));
    }

    public void i(float f10, float f11) {
        this.f22978a.add(new v(f10, f11));
    }

    public void j(float f10, float f11) {
        this.f22978a.add(new o(f10, f11));
    }

    public void k(float f10, float f11, float f12, float f13) {
        this.f22978a.add(new q(f10, f11, f12, f13));
    }

    public void l(float f10, float f11, float f12, float f13) {
        this.f22978a.add(new y(f10, f11, f12, f13));
    }

    public xg.g m(a6.r spec) {
        kotlin.jvm.internal.m.f(spec, "spec");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f22978a;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((x5.d) obj).c(spec)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(wf.n.T(arrayList, 10));
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList3.add(((x5.d) obj2).b(spec.j));
        }
        return xg.k.m(new d6.f((xg.g[]) wf.m.N0(arrayList3).toArray(new xg.g[0]), 2));
    }

    public void n(float f10) {
        this.f22978a.add(new b0(f10));
    }

    public void o(float f10) {
        this.f22978a.add(new a0(f10));
    }

    public g(y5.j trackers) {
        w5.d dVar;
        kotlin.jvm.internal.m.f(trackers, "trackers");
        x5.c cVar = new x5.c(trackers.f36514b, 0);
        x5.c cVar2 = new x5.c(trackers.f36515c);
        x5.c cVar3 = new x5.c(trackers.f36517e, 4);
        y5.e eVar = trackers.f36516d;
        x5.c cVar4 = new x5.c(eVar, 2);
        x5.c cVar5 = new x5.c(eVar, 3);
        x5.f fVar = new x5.f(eVar);
        x5.e eVar2 = new x5.e(eVar);
        if (Build.VERSION.SDK_INT >= 28) {
            Context context = trackers.f36513a;
            String str = w5.i.f34732a;
            kotlin.jvm.internal.m.f(context, "context");
            Object systemService = context.getSystemService("connectivity");
            kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            dVar = new w5.d((ConnectivityManager) systemService);
        } else {
            dVar = null;
        }
        this.f22978a = wf.l.H(new x5.d[]{cVar, cVar2, cVar3, cVar4, cVar5, fVar, eVar2, dVar});
    }

    public g(float f10, float f11, t.n nVar) {
        pg.g gVarL = l3.L(0, nVar.b());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(new t.y(f10, f11, nVar.a(it.nextInt())));
        }
        this.f22978a = arrayList;
    }
}
