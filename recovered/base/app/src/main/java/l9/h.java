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
public final class h extends w8.h {
    public final o8.b A;

    public h(Context context, Looper looper, n nVar, o8.b bVar, p pVar, p pVar2) {
        super(context, looper, 68, nVar, pVar, pVar2, 0);
        bVar = bVar == null ? o8.b.f28573c : bVar;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = new com.google.android.gms.internal.p000firebaseauthapi.f(22, false);
        fVar.f16407c = Boolean.FALSE;
        o8.b bVar2 = o8.b.f28573c;
        bVar.getClass();
        fVar.f16407c = Boolean.valueOf(bVar.f28574a);
        fVar.f16406b = bVar.f28575b;
        fVar.f16406b = f.a();
        this.A = new o8.b(fVar);
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 12800000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 4);
    }

    @Override // w8.e
    public final Bundle j() {
        o8.b bVar = this.A;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", bVar.f28574a);
        bundle.putString("log_session_id", bVar.f28575b);
        return bundle;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
