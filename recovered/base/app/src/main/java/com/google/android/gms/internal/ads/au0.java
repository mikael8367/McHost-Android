package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class au0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.b0 f6326a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture f6328c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f6331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final fl0 f6332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b9.a f6333h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f6327b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f6329d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f6330e = new AtomicBoolean(false);

    public au0(z7.b0 b0Var, ScheduledExecutorService scheduledExecutorService, fl0 fl0Var, b9.a aVar) {
        this.f6326a = b0Var;
        this.f6331f = scheduledExecutorService;
        this.f6332g = fl0Var;
        this.f6333h = aVar;
    }

    public static String h(String str, p7.a aVar) {
        return str + ":" + aVar;
    }

    public final void a(du0 du0Var) {
        int i4 = 1;
        if (du0Var.t() <= 0 && !du0Var.f7392m.get()) {
            i4 = 0;
        }
        d(du0Var, i4);
    }

    public final void b(du0 du0Var) {
        if (j(du0Var)) {
            return;
        }
        ul ulVar = yl.Y;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            i(du0Var);
            return;
        }
        long jI = du0Var.i();
        if (jI < 0) {
            jI = ((Long) rVar.f34169c.a(yl.U)).longValue();
        }
        if (jI <= 0) {
            a(du0Var);
            return;
        }
        i(du0Var);
        synchronized (this) {
            this.f6328c = this.f6331f.schedule(new zt0(this, 4), jI, TimeUnit.MILLISECONDS);
        }
    }

    public final void c(du0 du0Var, boolean z2) {
        this.f6333h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p7.a aVarQ = du0Var.q();
        String str = du0Var.f7391l;
        String strR = du0Var.r();
        bc0 bc0VarA = ((se0) this.f6332g.f8039b).a();
        bc0VarA.v("poaca_ts", Long.toString(jCurrentTimeMillis));
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, true != z2 ? "poac" : "poact");
        bc0VarA.v("ad_unit_id", strR);
        bc0VarA.v("pid", str);
        if (aVarQ != null) {
            bc0VarA.v("ad_format", aVarQ.name().toLowerCase(Locale.ENGLISH));
        }
        bc0VarA.w();
        this.f6327b.set(false);
        m();
    }

    public final void d(du0 du0Var, int i4) {
        if (j(du0Var)) {
            return;
        }
        if (i4 > 0) {
            this.f6331f.execute(new yt0(this, du0Var, i4));
        }
        if (this.f6327b.get() || du0Var.t() != 0 || !du0Var.u()) {
            l(0L);
            return;
        }
        du0Var.k();
        l(((Long) v7.r.f34166e.f34169c.a(yl.f14961e0)).longValue());
    }

    public final void e(du0 du0Var) {
        p7.a aVarQ = du0Var.q();
        if (aVarQ == null) {
            return;
        }
        String strH = h(du0Var.f7391l, aVarQ);
        LinkedHashMap linkedHashMap = this.f6329d;
        synchronized (linkedHashMap) {
            if (linkedHashMap.containsKey(strH)) {
                linkedHashMap.remove(strH);
                int iT = du0Var.t();
                int i4 = iT - 1;
                if (!du0Var.f7392m.get()) {
                    iT = i4;
                }
                this.f6331f.execute(new yt0(this, Math.max(iT, 0), du0Var));
            }
        }
    }

    public final int f() {
        v61 v61VarN;
        LinkedHashMap linkedHashMap = this.f6329d;
        synchronized (linkedHashMap) {
            v61VarN = v61.n(linkedHashMap.values());
        }
        int size = v61VarN.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            du0 du0Var = (du0) v61VarN.get(i4);
            int iT = du0Var.t();
            int i10 = iT - 1;
            if (!du0Var.f7392m.get()) {
                iT = i10;
            }
            iMax += Math.max(iT, 0);
        }
        return iMax;
    }

    public final int g() {
        int i4;
        z7.b0 b0Var = this.f6326a;
        b0Var.i();
        synchronized (b0Var.f36945a) {
            i4 = b0Var.F;
        }
        ul ulVar = yl.S;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && i4 > 0) {
            return i4;
        }
        return ((Integer) rVar.f34169c.a(yl.f14943d0)).intValue();
    }

    public final void i(du0 du0Var) {
        if (du0Var.t() > 0 || du0Var.f7392m.get()) {
            this.f6331f.execute(new xt0(this, du0Var, 0));
        }
        this.f6327b.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.f6328c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f6328c = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f6330e.set(true);
    }

    public final boolean j(du0 du0Var) {
        boolean z2;
        p7.a aVarQ = du0Var.q();
        if (aVarQ == null) {
            return true;
        }
        LinkedHashMap linkedHashMap = this.f6329d;
        synchronized (linkedHashMap) {
            z2 = !linkedHashMap.containsKey(h(du0Var.f7391l, aVarQ));
        }
        return z2;
    }

    public final boolean k() {
        v61 v61VarN;
        LinkedHashMap linkedHashMap = this.f6329d;
        synchronized (linkedHashMap) {
            v61VarN = v61.n(linkedHashMap.values());
        }
        int size = v61VarN.size();
        for (int i4 = 0; i4 < size; i4++) {
            du0 du0Var = (du0) v61VarN.get(i4);
            if (du0Var.t() == 0 && du0Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final void l(long j) {
        if (this.f6330e.compareAndSet(false, true)) {
            synchronized (this) {
                try {
                    if (j > 0) {
                        this.f6328c = this.f6331f.schedule(new zt0(this, 1), j, TimeUnit.MILLISECONDS);
                    } else {
                        this.f6331f.execute(new zt0(this, 0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void m() {
        du0 du0Var;
        v61 v61VarN;
        if (this.f6327b.get()) {
            return;
        }
        synchronized (this) {
            du0Var = null;
            this.f6328c = null;
        }
        int iG = g();
        if (f() < iG || k()) {
            LinkedHashMap linkedHashMap = this.f6329d;
            synchronized (linkedHashMap) {
                v61VarN = v61.n(linkedHashMap.values());
            }
            int size = v61VarN.size();
            double d10 = Double.MAX_VALUE;
            for (int i4 = 0; i4 < size; i4++) {
                du0 du0Var2 = (du0) v61VarN.get(i4);
                if (du0Var2.u()) {
                    double dT = ((double) du0Var2.t()) / ((double) du0Var2.s());
                    if (dT < d10) {
                        d10 = dT;
                    }
                    if (dT < d10) {
                        du0Var = du0Var2;
                    }
                }
            }
            if (du0Var != null) {
                du0Var.k();
                if (du0Var.t() > 0) {
                    fl0 fl0Var = this.f6332g;
                    this.f6333h.getClass();
                    fl0Var.u("acmpa", System.currentTimeMillis(), du0Var.f7391l, du0Var.r(), du0Var.q(), du0Var.s(), du0Var.t(), 0, f(), iG);
                }
            }
            if (f() >= iG) {
                n();
            }
            if (f() < iG || k()) {
                if (k()) {
                    this.f6331f.execute(new zt0(this, 2));
                    return;
                }
                synchronized (this) {
                    this.f6328c = this.f6331f.schedule(new zt0(this, 3), ((Long) v7.r.f34166e.f34169c.a(yl.f14979f0)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            n();
        }
        this.f6330e.set(false);
    }

    public final void n() {
        int size;
        LinkedHashMap linkedHashMap = this.f6329d;
        synchronized (linkedHashMap) {
            size = linkedHashMap.size();
        }
        fl0 fl0Var = this.f6332g;
        this.f6333h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iG = g();
        bc0 bc0VarA = ((se0) fl0Var.f8039b).a();
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "acmlr");
        bc0VarA.v("pat", Long.toString(jCurrentTimeMillis));
        bc0VarA.v("mpl", Integer.toString(iG));
        bc0VarA.v("pas", Integer.toString(size));
        bc0VarA.w();
    }

    public final void o(du0 du0Var, int i4) {
        this.f6333h.getClass();
        this.f6332g.u("acmpr", System.currentTimeMillis(), du0Var.f7391l, du0Var.r(), du0Var.q(), du0Var.s(), du0Var.t(), i4, f(), g());
    }
}
