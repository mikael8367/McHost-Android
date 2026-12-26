package r5;

import cf.th;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public final void a(y request) {
        kotlin.jvm.internal.m.f(request, "request");
        List listE = th.E(request);
        s5.p pVar = (s5.p) this;
        if (listE.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new s5.k(pVar, null, 2, listE, 0).r();
    }

    public final void b(String uniqueWorkName, int i4, y request) {
        kotlin.jvm.internal.m.f(uniqueWorkName, "uniqueWorkName");
        com.google.android.recaptcha.internal.a.r(i4, "existingWorkPolicy");
        kotlin.jvm.internal.m.f(request, "request");
        new s5.k((s5.p) this, uniqueWorkName, i4, th.E(request), 0).r();
    }
}
