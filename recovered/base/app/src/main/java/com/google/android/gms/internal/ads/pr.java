package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pr extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11734f;

    public pr() {
        super(1);
        this.f11732d = new Object();
        this.f11733e = false;
        this.f11734f = 0;
    }

    public final or s() {
        or orVar = new or(this);
        z7.z.k("createNewReference: Trying to acquire lock");
        synchronized (this.f11732d) {
            z7.z.k("createNewReference: Lock acquired");
            p(new wy0(this, orVar), new vf(this, orVar));
            w8.z.k(this.f11734f >= 0);
            this.f11734f++;
        }
        z7.z.k("createNewReference: Lock released");
        return orVar;
    }

    public final void t() {
        z7.z.k("releaseOneReference: Trying to acquire lock");
        synchronized (this.f11732d) {
            z7.z.k("releaseOneReference: Lock acquired");
            w8.z.k(this.f11734f > 0);
            z7.z.k("Releasing 1 reference for JS Engine");
            this.f11734f--;
            v();
        }
        z7.z.k("releaseOneReference: Lock released");
    }

    public final void u() {
        z7.z.k("markAsDestroyable: Trying to acquire lock");
        synchronized (this.f11732d) {
            z7.z.k("markAsDestroyable: Lock acquired");
            w8.z.k(this.f11734f >= 0);
            z7.z.k("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f11733e = true;
            v();
        }
        z7.z.k("markAsDestroyable: Lock released");
    }

    public final void v() {
        z7.z.k("maybeDestroy: Trying to acquire lock");
        synchronized (this.f11732d) {
            try {
                z7.z.k("maybeDestroy: Lock acquired");
                w8.z.k(this.f11734f >= 0);
                if (this.f11733e && this.f11734f == 0) {
                    z7.z.k("No reference is left (including root). Cleaning up engine.");
                    p(new mr(2), new mr(16));
                } else {
                    z7.z.k("There are still references to the engine. Not destroying.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z7.z.k("maybeDestroy: Lock released");
    }
}
