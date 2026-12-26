package t8;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.internal.m;
import w8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {
    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 17895000;
    }

    @Override // w8.e
    public final IInterface d(IBinder binder) {
        m.f(binder, "binder");
        int i4 = b.f32878b;
        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new a(binder);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return m9.a.f28133b;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.auth.blockstore.restorecredential.service.START_RESTORE_CRED";
    }

    @Override // w8.e
    public final boolean p() {
        return true;
    }
}
