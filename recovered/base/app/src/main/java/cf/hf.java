package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z6 f3907a;

    public hf(z6 http) {
        kotlin.jvm.internal.m.f(http, "http");
        this.f3907a = http;
    }

    public final Object a(File file, String str, String str2, kg.f fVar, cg.c cVar) throws Throwable {
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new gf(str, str2, this, file, fVar, null), cVar);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }
}
