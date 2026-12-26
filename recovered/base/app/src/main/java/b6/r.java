package b6;

import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f2166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6.j f2167b;

    public r(s sVar, a6.j jVar) {
        this.f2166a = sVar;
        this.f2167b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2166a.f2172d) {
            try {
                if (((r) this.f2166a.f2170b.remove(this.f2167b)) != null) {
                    q qVar = (q) this.f2166a.f2171c.remove(this.f2167b);
                    if (qVar != null) {
                        a6.j jVar = this.f2167b;
                        u5.f fVar = (u5.f) qVar;
                        v.e().a(u5.f.K, "Exceeded time limits on execution for " + jVar);
                        fVar.D.execute(new u5.e(fVar, 0));
                    }
                } else {
                    v.e().a("WrkTimerRunnable", "Timer with " + this.f2167b + " is already marked as complete.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
