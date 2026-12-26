package aa;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import v7.n;
import w8.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements com.google.android.gms.common.api.c {
    public final boolean A;
    public final n B;
    public final Bundle C;
    public final Integer D;

    public a(Context context, Looper looper, n nVar, Bundle bundle, j jVar, k kVar) {
        super(context, looper, 44, nVar, jVar, kVar, 0);
        this.A = true;
        this.B = nVar;
        this.C = bundle;
        this.D = (Integer) nVar.f34148f;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 12451000;
    }

    @Override // w8.e, com.google.android.gms.common.api.c
    public final boolean b() {
        return this.A;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new d(iBinder, "com.google.android.gms.signin.internal.ISignInService", 5);
    }

    @Override // w8.e
    public final Bundle j() {
        n nVar = this.B;
        boolean zEquals = this.f34746c.getPackageName().equals((String) nVar.f34145c);
        Bundle bundle = this.C;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) nVar.f34145c);
        }
        return bundle;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.signin.service.START";
    }
}
