package q2;

import java.util.List;
import q1.h0;
import q1.i0;
import q1.j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f30279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2.l f30280b;

    public i(u uVar, m2.l lVar) {
        this.f30279a = uVar;
        this.f30280b = lVar;
    }

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        this.f30279a.setParentLayoutDirection(this.f30280b);
        return j0Var.E(0, 0, wf.u.f35061a, c.f30261d);
    }
}
