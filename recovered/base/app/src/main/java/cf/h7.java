package cf;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kj f3858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zg.d f3859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f3860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f3861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.s0 f3862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3863g;

    public h7(Context context, kj servers, p4 files) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(files, "files");
        this.f3857a = context;
        this.f3858b = servers;
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        this.f3859c = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
        this.f3860d = new ConcurrentHashMap();
        xg.h1 h1VarC = xg.k.c(wf.u.f35061a);
        this.f3861e = h1VarC;
        this.f3862f = new xg.s0(h1VarC);
        this.f3863g = new Object();
    }

    public static final /* synthetic */ Context a(h7 h7Var) {
        return h7Var.f3857a;
    }

    public static final Object b(h7 h7Var, xe.g gVar, n6 n6Var, g7 g7Var, g7 g7Var2, boolean z2, androidx.room.k0 k0Var) throws Throwable {
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new e7(n6Var, gVar, h7Var, g7Var2, g7Var, z2, null), k0Var);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }

    public final boolean c(xe.g config, v8 source, boolean z2) throws Throwable {
        kotlin.jvm.internal.m.f(config, "config");
        kotlin.jvm.internal.m.f(source, "source");
        synchronized (this.f3863g) {
            try {
                if (this.f3860d.containsKey(config.f35954a)) {
                    return false;
                }
                try {
                    ug.b2 b2VarD = ug.e0.D(this.f3859c, null, ug.d0.f33523b, new androidx.room.k0(this, config, source, z2, (ag.c) null), 1);
                    this.f3860d.put(config.f35954a, b2VarD);
                    b2VarD.start();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }
}
