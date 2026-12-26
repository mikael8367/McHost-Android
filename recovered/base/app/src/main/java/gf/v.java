package gf;

import af.t3;
import android.content.Context;
import cf.kj;
import cf.p4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kj f22797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4 f22798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f22801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.s0 f22802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f22803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.h1 f22804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f22805i;

    public v(androidx.lifecycle.q0 savedStateHandle, kj serverRepository, p4 fileRepository, Context context) {
        kotlin.jvm.internal.m.f(savedStateHandle, "savedStateHandle");
        kotlin.jvm.internal.m.f(serverRepository, "serverRepository");
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(context, "context");
        this.f22797a = serverRepository;
        this.f22798b = fileRepository;
        this.f22799c = context;
        Object objB = savedStateHandle.b("serverId");
        if (objB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f22800d = (String) objB;
        xg.h1 h1VarC = xg.k.c(null);
        this.f22801e = h1VarC;
        this.f22802f = new xg.s0(h1VarC);
        this.f22803g = xg.k.c(Boolean.TRUE);
        xg.k.c(Boolean.FALSE);
        xg.k.c(null);
        xg.k.c(0L);
        xg.k.c(null);
        this.f22804h = xg.k.c(null);
        this.f22805i = xg.k.c(wf.t.f35060a);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new t3(this, (ag.c) null, 12), 3);
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        bh.e eVar = ug.p0.f33590a;
        ug.e0.D(aVarJ, bh.d.f2868b, null, new d6.h(this, null, 5), 2);
    }
}
