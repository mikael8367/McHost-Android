package k9;

import android.os.IBinder;
import android.os.IInterface;
import w8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h {
    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 212800000;
    }

    @Override // w8.e
    public final /* synthetic */ IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return n8.d.f28417b;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.appset.service.START";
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
