package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ax0 extends u7.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f6366z;

    public ax0(Context context, Looper looper, w8.b bVar, w8.c cVar, int i4) {
        super(context, looper, 116, bVar, cVar);
        this.f6366z = i4;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return this.f6366z;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof dx0 ? (dx0) iInterfaceQueryLocalInterface : new dx0(iBinder, "com.google.android.gms.gass.internal.IGassService", 0);
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.gass.START";
    }
}
