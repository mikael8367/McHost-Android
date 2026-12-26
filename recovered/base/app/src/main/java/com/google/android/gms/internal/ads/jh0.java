package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jh0 extends hh0 {
    public String C;
    public int D;

    @Override // com.google.android.gms.internal.ads.hh0, w8.c
    public final void M(v8.b bVar) {
        int i4 = z7.z.f37050b;
        a8.m.a("Cannot connect to remote service, fallback to local instance.");
        this.f8656a.c(new oh0(1));
    }

    @Override // w8.b
    public final void onConnected() {
        synchronized (this.f8657b) {
            try {
                if (!this.f8659d) {
                    this.f8659d = true;
                    try {
                        try {
                            int i4 = this.D;
                            if (i4 == 2) {
                                ((kv) this.f8661f.m()).D3(this.f8660e, ((Boolean) v7.r.f34166e.f34169c.a(yl.Ye)).booleanValue() ? new gh0(this.f8656a, this.f8660e) : new fh0(this));
                            } else if (i4 == 3) {
                                ((kv) this.f8661f.m()).K3(this.C, ((Boolean) v7.r.f34166e.f34169c.a(yl.Ye)).booleanValue() ? new gh0(this.f8656a, this.f8660e) : new fh0(this));
                            } else {
                                this.f8656a.c(new oh0(1));
                            }
                        } catch (Throwable th2) {
                            u7.k.C.f33314h.d("RemoteUrlAndCacheKeyClientTask.onConnected", th2);
                            this.f8656a.c(new oh0(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f8656a.c(new oh0(1));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
