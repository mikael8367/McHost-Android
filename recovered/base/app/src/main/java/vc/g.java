package vc;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oc.a f34280a = oc.a.d();

    public static void a(Trace trace, pc.e eVar) {
        int i4 = eVar.f29919a;
        int i10 = eVar.f29921c;
        int i11 = eVar.f29920b;
        if (i4 > 0) {
            trace.putMetric("_fr_tot", i4);
        }
        if (i11 > 0) {
            trace.putMetric("_fr_slo", i11);
        }
        if (i10 > 0) {
            trace.putMetric("_fr_fzn", i10);
        }
        f34280a.a("Screen trace: " + trace.f18379d + " _fr_tot:" + eVar.f29919a + " _fr_slo:" + i11 + " _fr_fzn:" + i10);
    }
}
