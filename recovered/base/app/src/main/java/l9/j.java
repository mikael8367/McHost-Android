package l9;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.p;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends w8.h {
    public final Bundle A;

    public j(Context context, Looper looper, p8.j jVar, n nVar, p pVar, p pVar2) {
        super(context, looper, 219, nVar, pVar, pVar2, 0);
        jVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("session_id", jVar.f29808a);
        this.A = bundle;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 17895000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
        return iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new k(iBinder, "com.google.android.gms.auth.api.identity.internal.IAuthorizationService", 4);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return e.f26550c;
    }

    @Override // w8.e
    public final Bundle j() {
        return this.A;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.auth.api.identity.internal.IAuthorizationService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.auth.api.identity.service.authorization.START";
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
