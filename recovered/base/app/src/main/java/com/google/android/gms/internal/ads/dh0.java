package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dh0 extends hh0 {
    public final /* synthetic */ int C;
    public final Context D;
    public final Executor E;

    public dh0(Context context, jy jyVar, int i4) {
        this.C = i4;
        switch (i4) {
            case 1:
                this.D = context;
                this.E = jyVar;
                this.f8661f = new ij(context, u7.k.C.f33325t.n(), this, this, 2);
                break;
            default:
                this.D = context;
                this.E = jyVar;
                this.f8661f = new ij(context, u7.k.C.f33325t.n(), this, this, 2);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.hh0, w8.c
    public void M(v8.b bVar) {
        switch (this.C) {
            case 0:
                int i4 = z7.z.f37050b;
                a8.m.a("Cannot connect to remote service, fallback to local instance.");
                this.f8656a.c(new oh0(1));
                break;
            default:
                super.M(bVar);
                break;
        }
    }

    public ListenableFuture c(qv qvVar) {
        synchronized (this.f8657b) {
            try {
                if (this.f8658c) {
                    return this.f8656a;
                }
                this.f8658c = true;
                this.f8660e = qvVar;
                this.f8661f.c();
                my myVar = this.f8656a;
                myVar.f10714a.a(new g40(this, 15), ky.f9970h);
                hh0.b(this.D, myVar, this.E);
                return myVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w8.b
    public final void onConnected() {
        switch (this.C) {
            case 0:
                synchronized (this.f8657b) {
                    try {
                        if (!this.f8659d) {
                            this.f8659d = true;
                            try {
                                try {
                                    ((kv) this.f8661f.m()).v2(this.f8660e, ((Boolean) v7.r.f34166e.f34169c.a(yl.Ye)).booleanValue() ? new gh0(this.f8656a, this.f8660e) : new fh0(this));
                                } catch (RemoteException | IllegalArgumentException unused) {
                                    this.f8656a.c(new oh0(1));
                                }
                            } catch (Throwable th2) {
                                u7.k.C.f33314h.d("RemoteAdRequestClientTask.onConnected", th2);
                                this.f8656a.c(new oh0(1));
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f8657b) {
                    try {
                        if (!this.f8659d) {
                            this.f8659d = true;
                            try {
                                ((kv) this.f8661f.m()).Y3(this.f8660e, ((Boolean) v7.r.f34166e.f34169c.a(yl.Ye)).booleanValue() ? new gh0(this.f8656a, this.f8660e) : new fh0(this));
                            } catch (RemoteException | IllegalArgumentException unused2) {
                                this.f8656a.c(new oh0(1));
                            } catch (Throwable th4) {
                                u7.k.C.f33314h.d("RemoteSignalsClientTask.onConnected", th4);
                                this.f8656a.c(new oh0(1));
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    break;
                }
                return;
        }
    }
}
