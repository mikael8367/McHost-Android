package q9;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f30421d;

    public m(n nVar) {
        this.f30421d = nVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f30421d.get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // q9.e
    public final z e() {
        return g().listIterator(0);
    }

    @Override // q9.k
    public final i h() {
        return new l(this);
    }

    @Override // q9.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return a.b(this.f30421d.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f30421d.f30425d.size();
    }
}
