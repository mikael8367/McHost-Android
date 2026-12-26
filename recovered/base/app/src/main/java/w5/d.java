package w5;

import a6.r;
import android.net.ConnectivityManager;
import kotlin.jvm.internal.m;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements x5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f34721a;

    public d(ConnectivityManager connectivityManager) {
        this.f34721a = connectivityManager;
    }

    @Override // x5.d
    public final boolean a(r rVar) {
        if (c(rVar)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // x5.d
    public final xg.c b(r5.e constraints) {
        m.f(constraints, "constraints");
        return k.h(new v.c(constraints, this, (ag.c) null, 11));
    }

    @Override // x5.d
    public final boolean c(r workSpec) {
        m.f(workSpec, "workSpec");
        return workSpec.j.a() != null;
    }
}
