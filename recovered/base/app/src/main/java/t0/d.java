package t0;

import l0.e1;
import l0.g1;
import l0.h2;
import q0.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends q0.c implements e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f32500d = new d(m.f30152e, 0);

    @Override // q0.c
    /* JADX INFO: renamed from: a */
    public final q0.e builder() {
        c cVar = new c(this);
        cVar.C = this;
        return cVar;
    }

    @Override // q0.c, o0.d
    public final o0.c builder() {
        c cVar = new c(this);
        cVar.C = this;
        return cVar;
    }

    @Override // q0.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof g1) {
            return super.containsKey((g1) obj);
        }
        return false;
    }

    @Override // wf.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof h2) {
            return super.containsValue((h2) obj);
        }
        return false;
    }

    @Override // q0.c, java.util.Map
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
}
