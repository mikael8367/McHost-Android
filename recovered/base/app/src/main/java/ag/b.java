package ag;

import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f963b;

    public b(f element, h left) {
        m.f(left, "left");
        m.f(element, "element");
        this.f962a = left;
        this.f963b = element;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            int i4 = 2;
            b bVar2 = bVar;
            int i10 = 2;
            while (true) {
                h hVar = bVar2.f962a;
                bVar2 = hVar instanceof b ? (b) hVar : null;
                if (bVar2 == null) {
                    break;
                }
                i10++;
            }
            b bVar3 = this;
            while (true) {
                h hVar2 = bVar3.f962a;
                bVar3 = hVar2 instanceof b ? (b) hVar2 : null;
                if (bVar3 == null) {
                    break;
                }
                i4++;
            }
            if (i10 == i4) {
                b bVar4 = this;
                while (true) {
                    f fVar = bVar4.f963b;
                    if (!m.a(bVar.get(fVar.getKey()), fVar)) {
                        zA = false;
                        break;
                    }
                    h hVar3 = bVar4.f962a;
                    if (!(hVar3 instanceof b)) {
                        m.d(hVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        f fVar2 = (f) hVar3;
                        zA = m.a(bVar.get(fVar2.getKey()), fVar2);
                        break;
                    }
                    bVar4 = (b) hVar3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ag.h
    public final Object fold(Object obj, kg.e eVar) {
        return eVar.invoke(this.f962a.fold(obj, eVar), this.f963b);
    }

    @Override // ag.h
    public final f get(g key) {
        m.f(key, "key");
        b bVar = this;
        while (true) {
            f fVar = bVar.f963b.get(key);
            if (fVar != null) {
                return fVar;
            }
            h hVar = bVar.f962a;
            if (!(hVar instanceof b)) {
                return hVar.get(key);
            }
            bVar = (b) hVar;
        }
    }

    public final int hashCode() {
        return this.f963b.hashCode() + this.f962a.hashCode();
    }

    @Override // ag.h
    public final h minusKey(g key) {
        m.f(key, "key");
        f fVar = this.f963b;
        f fVar2 = fVar.get(key);
        h hVar = this.f962a;
        if (fVar2 != null) {
            return hVar;
        }
        h hVarMinusKey = hVar.minusKey(key);
        if (hVarMinusKey == hVar) {
            return this;
        }
        return hVarMinusKey == i.f965a ? fVar : new b(fVar, hVarMinusKey);
    }

    @Override // ag.h
    public final h plus(h context) {
        m.f(context, "context");
        return context == i.f965a ? this : (h) context.fold(this, new af.a(21));
    }

    public final String toString() {
        return l.c.m(new StringBuilder("["), (String) fold("", new af.a(20)), ']');
    }
}
