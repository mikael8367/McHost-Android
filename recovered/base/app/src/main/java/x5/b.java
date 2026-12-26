package x5;

import a6.r;
import kotlin.jvm.internal.m;
import qf.q0;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.e f35335a;

    public b(y5.e tracker) {
        m.f(tracker, "tracker");
        this.f35335a = tracker;
    }

    @Override // x5.d
    public final boolean a(r rVar) {
        return c(rVar) && e(this.f35335a.a());
    }

    @Override // x5.d
    public final xg.c b(r5.e constraints) {
        m.f(constraints, "constraints");
        return k.h(new q0(this, (ag.c) null, 21));
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
