package qf;

import android.content.Context;
import com.mcdroid.util.PurchaseConfirmWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d4 f30589a = new d4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r5.e f30590b = new r5.e(new b6.f(null), 2, false, false, false, false, -1, -1, wf.m.S0(new LinkedHashSet()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ExecutorService f30591c = Executors.newSingleThreadExecutor();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [vf.h] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static void b(Context context, long j) {
        ?? I;
        kotlin.jvm.internal.m.f(context, "context");
        s5.p pVarD = s5.p.d(context);
        try {
            Object obj = pVarD.e().f31264b.get();
            kotlin.jvm.internal.m.e(obj, "get(...)");
            Iterable iterable = (Iterable) obj;
            I = new ArrayList(wf.n.T(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                I.add(((r5.f0) it.next()).f31443b);
            }
        } catch (Throwable th2) {
            I = cf.n5.i(th2);
        }
        boolean z2 = I instanceof vf.h;
        ?? r7 = I;
        if (z2) {
            r7 = wf.t.f35060a;
        }
        List<r5.e0> list = (List) r7;
        boolean zContains = list.contains(r5.e0.f31435b);
        boolean z8 = false;
        if (!list.isEmpty()) {
            for (r5.e0 e0Var : list) {
                if (e0Var == r5.e0.f31434a || e0Var == r5.e0.f31438e) {
                    z8 = true;
                    break;
                }
            }
        }
        c(context);
        if (zContains && z8) {
            return;
        }
        r5.x xVar = (r5.x) new r5.x(PurchaseConfirmWorker.class).e(f30590b);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        pVarD.b("purchase_confirm_now", zContains ? 4 : 1, (r5.y) ((r5.x) ((r5.x) xVar.f(j, timeUnit)).d(30L, timeUnit)).a());
    }

    public static void c(Context context) {
        TimeUnit repeatIntervalTimeUnit = TimeUnit.HOURS;
        kotlin.jvm.internal.m.f(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        r5.b0 b0Var = new r5.b0(PurchaseConfirmWorker.class);
        a6.r rVar = b0Var.f31459c;
        long millis = repeatIntervalTimeUnit.toMillis(12L);
        rVar.getClass();
        String str = a6.r.f220y;
        if (millis < 900000) {
            r5.v.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j = millis < 900000 ? 900000L : millis;
        long j10 = millis < 900000 ? 900000L : millis;
        if (j < 900000) {
            r5.v.e().h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        rVar.f229h = j >= 900000 ? j : 900000L;
        if (j10 < 300000) {
            r5.v.e().h(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j10 > rVar.f229h) {
            r5.v.e().h(str, "Flex duration greater than interval duration; Changed to " + j);
        }
        rVar.f230i = cf.l3.o(j10, 300000L, rVar.f229h);
        r5.c0 c0Var = (r5.c0) ((r5.b0) b0Var.e(f30590b)).a();
        kotlin.jvm.internal.m.f(context, "context");
        new s5.k(s5.p.d(context), "purchase_confirm_periodic", 2, Collections.singletonList(c0Var), 0).r();
    }

    public static void d(Context context, String str, long j) {
        kotlin.jvm.internal.m.f(context, "context");
        long j10 = 0;
        if (j <= 0) {
            return;
        }
        try {
            long jCurrentTimeMillis = (j + 129900000) - System.currentTimeMillis();
            r5.x xVar = (r5.x) new r5.x(PurchaseConfirmWorker.class).e(f30590b);
            if (jCurrentTimeMillis >= 0) {
                j10 = jCurrentTimeMillis;
            }
            r5.y yVar = (r5.y) ((r5.x) ((r5.x) xVar.f(j10, TimeUnit.MILLISECONDS)).d(30L, TimeUnit.SECONDS)).a();
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
            s5.p.d(applicationContext).b("purchase_confirm_safety_".concat(sg.k.T0(12, q2.h(str))), 2, yVar);
        } catch (Throwable th2) {
            cf.n5.i(th2);
        }
    }

    public final void a(Context context, final long j) {
        kotlin.jvm.internal.m.f(context, "context");
        final Context applicationContext = context.getApplicationContext();
        try {
            f30591c.execute(new Runnable(this) { // from class: qf.c4
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = applicationContext;
                    long j10 = j;
                    try {
                        kotlin.jvm.internal.m.c(context2);
                        d4.b(context2, j10);
                    } catch (Throwable th2) {
                        cf.n5.i(th2);
                    }
                }
            });
        } catch (Throwable th2) {
            cf.n5.i(th2);
        }
    }
}
