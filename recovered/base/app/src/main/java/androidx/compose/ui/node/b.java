package androidx.compose.ui.node;

import s1.t0;
import x0.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f1220a;

    static {
        t0 t0Var = new t0();
        t0Var.f35304d = -1;
        f1220a = t0Var;
    }

    public static final int a(m mVar, m mVar2) {
        if (kotlin.jvm.internal.m.a(mVar, mVar2)) {
            return 2;
        }
        if (x0.a.a(mVar, mVar2)) {
            return 1;
        }
        return ((mVar instanceof ForceUpdateElement) && x0.a.a(((ForceUpdateElement) mVar).f1207a, mVar2)) ? 1 : 0;
    }
}
