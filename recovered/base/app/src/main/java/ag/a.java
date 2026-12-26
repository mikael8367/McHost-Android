package ag;

import cf.sj;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements f {
    private final g key;

    public a(g key) {
        m.f(key, "key");
        this.key = key;
    }

    @Override // ag.h
    public /* bridge */ <R> R fold(R r7, kg.e eVar) {
        return (R) sj.g(this, r7, eVar);
    }

    @Override // ag.h
    public /* bridge */ <E extends f> E get(g gVar) {
        return (E) sj.h(this, gVar);
    }

    @Override // ag.f
    public g getKey() {
        return this.key;
    }

    @Override // ag.h
    public /* bridge */ h minusKey(g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public /* bridge */ h plus(h hVar) {
        return sj.q(this, hVar);
    }
}
