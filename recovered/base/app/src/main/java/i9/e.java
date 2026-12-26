package i9;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.internal.m;
import w8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 17895000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        m.f(iBinder, "iBinder");
        int i4 = c.f23689b;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        return iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new b(iBinder);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return r9.b.f31516c;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.identitycredentials.internal.IIdentityCredentialService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.identitycredentials.service.START";
    }

    @Override // w8.e
    public final boolean p() {
        return true;
    }

    @Override // w8.e
    public final boolean s() {
        return true;
    }
}
