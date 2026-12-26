package z;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0.c f36859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0.o f36860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f36861c = new LinkedHashMap();

    public r(u0.c cVar, d0.o oVar) {
        this.f36859a = cVar;
        this.f36860b = oVar;
    }

    public final kg.e a(int i4, Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = this.f36861c;
        q qVar = (q) linkedHashMap.get(obj);
        if (qVar != null && qVar.f36856c == i4 && kotlin.jvm.internal.m.a(qVar.f36855b, obj2)) {
            t0.a aVar = qVar.f36857d;
            if (aVar != null) {
                return aVar;
            }
            t0.a aVar2 = new t0.a(1403994769, new f0.a0(19, qVar.f36858e, qVar), true);
            qVar.f36857d = aVar2;
            return aVar2;
        }
        q qVar2 = new q(this, i4, obj, obj2);
        linkedHashMap.put(obj, qVar2);
        t0.a aVar3 = qVar2.f36857d;
        if (aVar3 != null) {
            return aVar3;
        }
        t0.a aVar4 = new t0.a(1403994769, new f0.a0(19, this, qVar2), true);
        qVar2.f36857d = aVar4;
        return aVar4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = (q) this.f36861c.get(obj);
        if (qVar != null) {
            return qVar.f36855b;
        }
        y.k kVar = (y.k) this.f36860b.invoke();
        int iA = kVar.f36294d.a(obj);
        if (iA != -1) {
            return kVar.b(iA);
        }
        return null;
    }
}
