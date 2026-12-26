package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1517b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o.a f1518c = new o.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f1519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f1520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1524i;
    public final xg.h1 j;

    public x(v vVar) {
        o oVar = o.f1479b;
        this.f1519d = oVar;
        this.f1524i = new ArrayList();
        this.f1520e = new WeakReference(vVar);
        this.j = xg.k.c(oVar);
    }

    @Override // androidx.lifecycle.p
    public final void a(u observer) {
        t gVar;
        Object obj;
        v vVar;
        n nVar;
        kotlin.jvm.internal.m.f(observer, "observer");
        e("addObserver");
        o oVar = this.f1519d;
        o oVar2 = o.f1478a;
        if (oVar != oVar2) {
            oVar2 = o.f1479b;
        }
        w wVar = new w();
        HashMap map = z.f1531a;
        boolean z2 = observer instanceof t;
        boolean z8 = observer instanceof e;
        int i4 = 1;
        if (z2 && z8) {
            gVar = new g((e) observer, (t) observer);
        } else if (z8) {
            gVar = new g((e) observer, (t) null);
        } else if (z2) {
            gVar = (t) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (z.b(cls) == 2) {
                Object obj2 = z.f1532b.get(cls);
                kotlin.jvm.internal.m.c(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    z.a((Constructor) list.get(0), observer);
                    throw null;
                }
                int size = list.size();
                i[] iVarArr = new i[size];
                if (size > 0) {
                    z.a((Constructor) list.get(0), observer);
                    throw null;
                }
                gVar = new f5.b(iVarArr, i4);
            } else {
                gVar = new g(observer);
            }
        }
        wVar.f1511b = gVar;
        wVar.f1510a = oVar2;
        o.a aVar = this.f1518c;
        o.c cVarA = aVar.a(observer);
        if (cVarA != null) {
            obj = cVarA.f28507b;
        } else {
            HashMap map2 = aVar.f28502e;
            o.c cVar = new o.c(observer, wVar);
            aVar.f28516d++;
            o.c cVar2 = aVar.f28514b;
            if (cVar2 == null) {
                aVar.f28513a = cVar;
                aVar.f28514b = cVar;
            } else {
                cVar2.f28508c = cVar;
                cVar.f28509d = cVar2;
                aVar.f28514b = cVar;
            }
            map2.put(observer, cVar);
            obj = null;
        }
        if (((w) obj) == null && (vVar = (v) this.f1520e.get()) != null) {
            boolean z10 = this.f1521f != 0 || this.f1522g;
            o oVarD = d(observer);
            this.f1521f++;
            while (wVar.f1510a.compareTo(oVarD) < 0 && this.f1518c.f28502e.containsKey(observer)) {
                o oVar3 = wVar.f1510a;
                ArrayList arrayList = this.f1524i;
                arrayList.add(oVar3);
                l lVar = n.Companion;
                o state = wVar.f1510a;
                lVar.getClass();
                kotlin.jvm.internal.m.f(state, "state");
                int iOrdinal = state.ordinal();
                if (iOrdinal == 1) {
                    nVar = n.ON_CREATE;
                } else if (iOrdinal != 2) {
                    nVar = iOrdinal != 3 ? null : n.ON_RESUME;
                } else {
                    nVar = n.ON_START;
                }
                if (nVar == null) {
                    throw new IllegalStateException("no event up from " + wVar.f1510a);
                }
                wVar.a(vVar, nVar);
                arrayList.remove(arrayList.size() - 1);
                oVarD = d(observer);
            }
            if (!z10) {
                i();
            }
            this.f1521f--;
        }
    }

    @Override // androidx.lifecycle.p
    public final o b() {
        return this.f1519d;
    }

    @Override // androidx.lifecycle.p
    public final void c(u observer) {
        kotlin.jvm.internal.m.f(observer, "observer");
        e("removeObserver");
        this.f1518c.b(observer);
    }

    public final o d(u uVar) {
        w wVar;
        HashMap map = this.f1518c.f28502e;
        o.c cVar = map.containsKey(uVar) ? ((o.c) map.get(uVar)).f28509d : null;
        o oVar = (cVar == null || (wVar = (w) cVar.f28507b) == null) ? null : wVar.f1510a;
        ArrayList arrayList = this.f1524i;
        o oVar2 = arrayList.isEmpty() ? null : (o) l.c.d(1, arrayList);
        o state1 = this.f1519d;
        kotlin.jvm.internal.m.f(state1, "state1");
        if (oVar == null || oVar.compareTo(state1) >= 0) {
            oVar = state1;
        }
        return (oVar2 == null || oVar2.compareTo(oVar) >= 0) ? oVar : oVar2;
    }

    public final void e(String str) {
        if (this.f1517b) {
            n.a.w().f28268e.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(s.f0.o("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void f(n event) {
        kotlin.jvm.internal.m.f(event, "event");
        e("handleLifecycleEvent");
        g(event.a());
    }

    public final void g(o oVar) {
        o oVar2 = this.f1519d;
        if (oVar2 == oVar) {
            return;
        }
        o oVar3 = o.f1479b;
        o oVar4 = o.f1478a;
        if (oVar2 == oVar3 && oVar == oVar4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + oVar + ", but was " + this.f1519d + " in component " + this.f1520e.get()).toString());
        }
        this.f1519d = oVar;
        if (this.f1522g || this.f1521f != 0) {
            this.f1523h = true;
            return;
        }
        this.f1522g = true;
        i();
        this.f1522g = false;
        if (this.f1519d == oVar4) {
            this.f1518c = new o.a();
        }
    }

    public final void h(o state) {
        kotlin.jvm.internal.m.f(state, "state");
        e("setCurrentState");
        g(state);
    }

    public final void i() {
        n nVar;
        v vVar = (v) this.f1520e.get();
        if (vVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            o.a aVar = this.f1518c;
            if (aVar.f28516d != 0) {
                o.c cVar = aVar.f28513a;
                kotlin.jvm.internal.m.c(cVar);
                o oVar = ((w) cVar.f28507b).f1510a;
                o.c cVar2 = this.f1518c.f28514b;
                kotlin.jvm.internal.m.c(cVar2);
                o oVar2 = ((w) cVar2.f28507b).f1510a;
                if (oVar == oVar2 && this.f1519d == oVar2) {
                    break;
                }
                this.f1523h = false;
                o oVar3 = this.f1519d;
                o.c cVar3 = this.f1518c.f28513a;
                kotlin.jvm.internal.m.c(cVar3);
                int iCompareTo = oVar3.compareTo(((w) cVar3.f28507b).f1510a);
                ArrayList arrayList = this.f1524i;
                if (iCompareTo < 0) {
                    o.a aVar2 = this.f1518c;
                    o.b bVar = new o.b(aVar2.f28514b, aVar2.f28513a, 1);
                    aVar2.f28515c.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f1523h) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        kotlin.jvm.internal.m.e(entry, "next()");
                        u uVar = (u) entry.getKey();
                        w wVar = (w) entry.getValue();
                        while (wVar.f1510a.compareTo(this.f1519d) > 0 && !this.f1523h && this.f1518c.f28502e.containsKey(uVar)) {
                            l lVar = n.Companion;
                            o oVar4 = wVar.f1510a;
                            lVar.getClass();
                            n nVarA = l.a(oVar4);
                            if (nVarA == null) {
                                throw new IllegalStateException("no event down from " + wVar.f1510a);
                            }
                            arrayList.add(nVarA.a());
                            wVar.a(vVar, nVarA);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                o.c cVar4 = this.f1518c.f28514b;
                if (!this.f1523h && cVar4 != null && this.f1519d.compareTo(((w) cVar4.f28507b).f1510a) > 0) {
                    o.a aVar3 = this.f1518c;
                    aVar3.getClass();
                    o.d dVar = new o.d(aVar3);
                    aVar3.f28515c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f1523h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        u uVar2 = (u) entry2.getKey();
                        w wVar2 = (w) entry2.getValue();
                        while (wVar2.f1510a.compareTo(this.f1519d) < 0 && !this.f1523h && this.f1518c.f28502e.containsKey(uVar2)) {
                            arrayList.add(wVar2.f1510a);
                            l lVar2 = n.Companion;
                            o state = wVar2.f1510a;
                            lVar2.getClass();
                            kotlin.jvm.internal.m.f(state, "state");
                            int iOrdinal = state.ordinal();
                            if (iOrdinal == 1) {
                                nVar = n.ON_CREATE;
                            } else if (iOrdinal != 2) {
                                nVar = iOrdinal != 3 ? null : n.ON_RESUME;
                            } else {
                                nVar = n.ON_START;
                            }
                            if (nVar == null) {
                                throw new IllegalStateException("no event up from " + wVar2.f1510a);
                            }
                            wVar2.a(vVar, nVar);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f1523h = false;
        this.j.j(this.f1519d);
    }
}
