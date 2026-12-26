package kj;

import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends IdentityHashMap {
    @Override // java.util.IdentityHashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        hj.d dVar = (hj.d) obj2;
        return (hj.d) super.put(obj, new hj.a(dVar.f23477a, dVar.f23478b, dVar.f23479c));
    }
}
