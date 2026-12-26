package q0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class e extends AbstractMap implements o0.c, Map, lg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f30136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s0.b f30137b = new s0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f30138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f30139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30141f;

    public e(c cVar) {
        this.f30136a = cVar;
        this.f30138c = cVar.f30131a;
        this.f30141f = cVar.f30132b;
    }

    @Override // o0.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c build() {
        m mVar = this.f30138c;
        c cVar = this.f30136a;
        if (mVar != cVar.f30131a) {
            this.f30137b = new s0.b();
            cVar = new c(this.f30138c, this.f30141f);
        }
        this.f30136a = cVar;
        return cVar;
    }

    public final void c(int i4) {
        this.f30141f = i4;
        this.f30140e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f30138c = m.f30152e;
        c(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f30138c.d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new g(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f30138c.g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f30139d = null;
        this.f30138c = this.f30138c.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f30139d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        c cVarBuild = null;
        c cVar = map instanceof c ? (c) map : null;
        if (cVar == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                cVarBuild = eVar.build();
            }
        } else {
            cVarBuild = cVar;
        }
        if (cVarBuild == null) {
            super.putAll(map);
            return;
        }
        s0.a aVar = new s0.a();
        aVar.f31789a = 0;
        int i4 = this.f30141f;
        m mVar = this.f30138c;
        m mVar2 = cVarBuild.f30131a;
        kotlin.jvm.internal.m.d(mVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f30138c = mVar.m(mVar2, 0, aVar, this);
        int i10 = (cVarBuild.f30132b + i4) - aVar.f31789a;
        if (i4 != i10) {
            c(i10);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i4 = this.f30141f;
        m mVarO = this.f30138c.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (mVarO == null) {
            mVarO = m.f30152e;
        }
        this.f30138c = mVarO;
        return i4 != this.f30141f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f30141f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new i(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f30139d = null;
        m mVarN = this.f30138c.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (mVarN == null) {
            mVarN = m.f30152e;
        }
        this.f30138c = mVarN;
        return this.f30139d;
    }
}
