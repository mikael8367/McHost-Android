package b5;

import cf.j5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5.b f2104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.internal.k f2106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f2107d = j5.z(new af.y(this, 5));

    /* JADX WARN: Multi-variable type inference failed */
    public t(g5.b bVar, String str, kg.e eVar) {
        this.f2104a = bVar;
        this.f2105b = str;
        this.f2106c = (kotlin.jvm.internal.k) eVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kg.e, kotlin.jvm.internal.k] */
    @Override // b5.b
    public final Object F(boolean z2, kg.e eVar, ag.c cVar) {
        s sVar = (s) cVar.getContext().get(s.f2102b);
        ag.c cVar2 = null;
        r rVar = sVar != null ? sVar.f2103a : null;
        if (rVar != null) {
            return eVar.invoke(rVar, cVar);
        }
        r rVar2 = new r(this.f2106c, (g5.a) this.f2107d.getValue());
        return ug.e0.P(new s(rVar2), new a0.k(eVar, rVar2, cVar2, 10), cVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        vf.k kVar = this.f2107d;
        if (kVar.a()) {
            ((g5.a) kVar.getValue()).close();
        }
    }
}
