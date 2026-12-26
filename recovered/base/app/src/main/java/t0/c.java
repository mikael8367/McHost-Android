package t0;

import l0.g1;
import l0.h2;
import q0.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends q0.e {
    public d C;

    @Override // q0.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof g1) {
            return super.containsKey((g1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof h2) {
            return super.containsValue((h2) obj);
        }
        return false;
    }

    @Override // q0.e, o0.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final d build() {
        m mVar = this.f30138c;
        d dVar = this.C;
        if (mVar != dVar.f30131a) {
            this.f30137b = new s0.b();
            dVar = new d(this.f30138c, this.f30141f);
        }
        this.C = dVar;
        return dVar;
    }

    @Override // q0.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof g1) {
            return (h2) super.get((g1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof g1) ? obj2 : (h2) super.getOrDefault((g1) obj, (h2) obj2);
    }

    @Override // q0.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof g1) {
            return (h2) super.remove((g1) obj);
        }
        return null;
    }
}
