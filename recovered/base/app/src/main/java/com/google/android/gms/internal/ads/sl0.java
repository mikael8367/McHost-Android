package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sl0 implements k80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f12864a = new AtomicReference();

    @Override // com.google.android.gms.internal.ads.k80
    public final void b(v7.f3 f3Var) {
        Object obj = this.f12864a.get();
        if (obj == null) {
            return;
        }
        try {
            ((v7.r1) obj).X(f3Var);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }
}
