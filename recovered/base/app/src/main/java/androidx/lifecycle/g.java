package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1454a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1456c;

    public g(e defaultLifecycleObserver, t tVar) {
        kotlin.jvm.internal.m.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f1455b = defaultLifecycleObserver;
        this.f1456c = tVar;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        switch (this.f1454a) {
            case 0:
                e eVar = (e) this.f1455b;
                switch (f.f1452a[nVar.ordinal()]) {
                    case 1:
                        eVar.getClass();
                        break;
                    case 2:
                        eVar.X(vVar);
                        break;
                    case 3:
                        eVar.k(vVar);
                        break;
                    case 4:
                        eVar.getClass();
                        break;
                    case 5:
                        eVar.I(vVar);
                        break;
                    case 6:
                        eVar.Q(vVar);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                t tVar = (t) this.f1456c;
                if (tVar != null) {
                    tVar.onStateChanged(vVar, nVar);
                    return;
                }
                return;
            case 1:
                if (nVar == n.ON_START) {
                    ((p) this.f1455b).c(this);
                    ((f5.f) this.f1456c).d();
                    return;
                }
                return;
            default:
                HashMap map = ((b) this.f1456c).f1425a;
                List list = (List) map.get(nVar);
                Object obj = this.f1455b;
                b.a(list, vVar, nVar, obj);
                b.a((List) map.get(n.ON_ANY), vVar, nVar, obj);
                return;
        }
    }

    public g(u uVar) {
        this.f1455b = uVar;
        d dVar = d.f1434c;
        Class<?> cls = uVar.getClass();
        b bVar = (b) dVar.f1435a.get(cls);
        this.f1456c = bVar == null ? dVar.a(cls, null) : bVar;
    }

    public g(p pVar, f5.f fVar) {
        this.f1455b = pVar;
        this.f1456c = fVar;
    }
}
