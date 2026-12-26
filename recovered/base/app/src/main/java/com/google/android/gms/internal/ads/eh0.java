package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 extends hh0 {
    public final Context C;
    public final a8.a D;
    public final vf E;

    public eh0(Context context, a8.a aVar, vf vfVar) {
        this.C = context;
        this.D = aVar;
        this.E = vfVar;
    }

    @Override // com.google.android.gms.internal.ads.hh0, w8.c
    public final void M(v8.b bVar) {
        super.M(bVar);
        this.E.t(new RemoteException("Connection failed: ".concat(String.valueOf(bVar.f34197d))));
    }

    @Override // com.google.android.gms.internal.ads.hh0, w8.b
    public final void m(int i4) {
        int i10 = z7.z.f37050b;
        a8.m.a("Cannot connect to remote service, fallback to local instance.");
        this.E.t(new RemoteException(s.f0.m(i4, "Connection suspended with cause: ", new StringBuilder(String.valueOf(i4).length() + 33))));
    }

    @Override // w8.b
    public final void onConnected() {
        synchronized (this.f8657b) {
            if (!this.f8659d) {
                this.f8659d = true;
                try {
                    ((kv) this.f8661f.m()).Y(this.D.f274a);
                    this.E.zza();
                } catch (RemoteException e10) {
                    this.E.t(e10);
                }
            }
        }
    }
}
