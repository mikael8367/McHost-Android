package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class or extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pr f11386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11387f;

    public or(pr prVar) {
        super(1);
        this.f11385d = new Object();
        this.f11386e = prVar;
    }

    public final void s() {
        z7.z.k("release: Trying to acquire lock");
        synchronized (this.f11385d) {
            try {
                z7.z.k("release: Lock acquired");
                if (this.f11387f) {
                    z7.z.k("release: Lock already released");
                    return;
                }
                this.f11387f = true;
                p(new mr(1), new mr(16));
                p(new dl0(this), new ry0(this));
                z7.z.k("release: Lock released");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
