package b4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.lifecycle.h0;
import cf.t5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b3.d f1992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zb.d f1993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1994d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f1996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t5 f1998h;

    public u(Context context, b3.d dVar) {
        s5.r.e(context, "Context cannot be null");
        this.f1991a = context.getApplicationContext();
        this.f1992b = dVar;
        this.f1993c = v.f1999d;
    }

    @Override // b4.i
    public final void a(t5 t5Var) {
        synchronized (this.f1994d) {
            this.f1998h = t5Var;
        }
        synchronized (this.f1994d) {
            try {
                if (this.f1998h == null) {
                    return;
                }
                if (this.f1996f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1997g = threadPoolExecutor;
                    this.f1996f = threadPoolExecutor;
                }
                this.f1996f.execute(new h0(this, 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this.f1994d) {
            try {
                this.f1998h = null;
                Handler handler = this.f1995e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1995e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1997g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1996f = null;
                this.f1997g = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final b3.i c() {
        try {
            zb.d dVar = this.f1993c;
            Context context = this.f1991a;
            b3.d dVar2 = this.f1992b;
            dVar.getClass();
            Object[] objArr = {dVar2};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            a8.g gVarA = b3.c.a(context, Collections.unmodifiableList(arrayList));
            int i4 = gVarA.f295b;
            if (i4 != 0) {
                throw new RuntimeException(f0.n("fetchFonts failed (", i4, ")"));
            }
            b3.i[] iVarArr = (b3.i[]) ((List) gVarA.f296c).get(0);
            if (iVarArr == null || iVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return iVarArr[0];
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("provider not found", e10);
        }
    }
}
