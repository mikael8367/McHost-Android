package q;

import androidx.datastore.preferences.protobuf.c1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends u implements Map {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c1 f30065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f30066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f30067f;

    public e() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        c1 c1Var = this.f30065d;
        if (c1Var != null) {
            return c1Var;
        }
        c1 c1Var2 = new c1(this, 7);
        this.f30065d = c1Var2;
        return c1Var2;
    }

    public final boolean k(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b bVar = this.f30066e;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.f30066e = bVar2;
        return bVar2;
    }

    public final boolean l(Collection collection) {
        int i4 = this.f30119c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i4 != this.f30119c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        c(map.size() + this.f30119c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.f30067f;
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d(this);
        this.f30067f = dVar2;
        return dVar2;
    }
}
