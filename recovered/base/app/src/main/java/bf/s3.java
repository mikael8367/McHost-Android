package bf;

import android.content.Context;
import cf.kj;
import cf.p4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q3 f2723f = new q3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ve.f f2725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ve.d0 f2726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p4 f2727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kj f2728e;

    public s3(Context context, ve.f accounts, ve.d0 time, p4 files, kj servers) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(accounts, "accounts");
        kotlin.jvm.internal.m.f(time, "time");
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(servers, "servers");
        this.f2724a = context;
        this.f2725b = accounts;
        this.f2726c = time;
        this.f2727d = files;
        this.f2728e = servers;
    }

    public static Object a(s3 s3Var, xe.g gVar, boolean z2, m1 m1Var) throws Throwable {
        s3Var.getClass();
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new r3(s3Var, z2, gVar, false, null), m1Var);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }
}
