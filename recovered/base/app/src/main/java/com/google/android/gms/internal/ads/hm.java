package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hm extends p.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f8685b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public se0 f8687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p.m f8688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p.k f8689f;

    @Override // p.l
    public final void a(p.k kVar) {
        this.f8689f = kVar;
        try {
            ((b.b) kVar.f29537a).m0();
        } catch (RemoteException unused) {
        }
        this.f8688e = kVar.b(new gm(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f8689f = null;
        this.f8688e = null;
    }
}
