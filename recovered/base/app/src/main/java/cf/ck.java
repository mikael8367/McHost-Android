package cf;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f3450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f3451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3452d;

    public ck(List list, LinkedHashMap linkedHashMap, Map map, Set set) {
        this.f3449a = list;
        this.f3450b = linkedHashMap;
        this.f3451c = map;
        this.f3452d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck)) {
            return false;
        }
        ck ckVar = (ck) obj;
        return this.f3449a.equals(ckVar.f3449a) && this.f3450b.equals(ckVar.f3450b) && this.f3451c.equals(ckVar.f3451c) && this.f3452d.equals(ckVar.f3452d);
    }

    public final int hashCode() {
        return this.f3452d.hashCode() + l.c.c((this.f3450b.hashCode() + (this.f3449a.hashCode() * 31)) * 31, 31, this.f3451c);
    }

    public final String toString() {
        return "UnifiedCatalogPage(projects=" + this.f3449a + ", totals=" + this.f3450b + ", errors=" + this.f3451c + ", pending=" + this.f3452d + ')';
    }
}
