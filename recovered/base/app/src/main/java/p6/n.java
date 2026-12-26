package p6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterable, lg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f29717b = new n(u.f35061a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f29718a;

    public n(Map map) {
        this.f29718a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return kotlin.jvm.internal.m.a(this.f29718a, ((n) obj).f29718a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29718a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f29718a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            arrayList.add(new vf.g(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f29718a + ')';
    }
}
