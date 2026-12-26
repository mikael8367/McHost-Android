package qf;

import cf.sj;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ve.d0 f31148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ve.f f31149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zg.d f31150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f31151d;

    public y4(ve.d0 timeManager, ve.f accountManager) {
        kotlin.jvm.internal.m.f(timeManager, "timeManager");
        kotlin.jvm.internal.m.f(accountManager, "accountManager");
        this.f31148a = timeManager;
        this.f31149b = accountManager;
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        this.f31150c = ug.e0.b(sj.q(c2VarE, zg.n.f37547a.f34468e));
        this.f31151d = new LinkedHashSet();
    }

    public final void a(String id2, kg.c cVar, kg.a aVar) {
        kotlin.jvm.internal.m.f(id2, "id");
        if (this.f31151d.add(id2)) {
            ug.e0.D(this.f31150c, null, null, new x4(cVar, this, id2, aVar, null), 3);
        }
    }
}
