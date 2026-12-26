package y1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f36422a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36424c;

    public final Object a(t tVar) {
        Object obj = this.f36422a.get(tVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + tVar + " - consider getOrElse or getOrNull");
    }

    public final void d(t tVar, Object obj) {
        boolean z2 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f36422a;
        if (!z2 || !linkedHashMap.containsKey(tVar)) {
            linkedHashMap.put(tVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(tVar);
        kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f36387a;
        if (str == null) {
            str = aVar.f36387a;
        }
        vf.a aVar3 = aVar2.f36388b;
        if (aVar3 == null) {
            aVar3 = aVar.f36388b;
        }
        linkedHashMap.put(tVar, new a(str, aVar3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f36422a, jVar.f36422a) && this.f36423b == jVar.f36423b && this.f36424c == jVar.f36424c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f36424c) + f0.f(this.f36422a.hashCode() * 31, 31, this.f36423b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f36422a.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f36423b) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f36424c) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f36422a.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            sb2.append(str);
            sb2.append(tVar.f36467a);
            sb2.append(" : ");
            sb2.append(value);
            str = ", ";
        }
        return t1.f0.z(this) + "{ " + ((Object) sb2) + " }";
    }
}
