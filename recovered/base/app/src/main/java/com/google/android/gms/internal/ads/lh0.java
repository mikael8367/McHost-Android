package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lh0 implements nh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f10226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q80 f10227c;

    public lh0(Map map, ra1 ra1Var, q80 q80Var) {
        this.f10225a = map;
        this.f10226b = ra1Var;
        this.f10227c = q80Var;
    }

    @Override // com.google.android.gms.internal.ads.nh0
    public final ListenableFuture b(qv qvVar) {
        this.f10227c.g(qvVar);
        g91 g91VarZ = r41.z(new ug0(3));
        for (String str : ((String) v7.r.f34166e.f34169c.a(yl.K9)).split(",")) {
            rt1 rt1Var = (rt1) this.f10225a.get(str.trim());
            if (rt1Var != null) {
                g91VarZ = r41.Q(g91VarZ, ug0.class, new bs(7, rt1Var, qvVar), this.f10226b);
            }
        }
        g91VarZ.a(new ka1(0, g91VarZ, new wy0(this, 26)), ky.f9970h);
        return g91VarZ;
    }
}
