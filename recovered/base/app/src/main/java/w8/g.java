package w8;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends x8.a {
    public static final Parcelable.Creator<g> CREATOR = new q8.d(24);
    public static final Scope[] K = new Scope[0];
    public static final v8.d[] L = new v8.d[0];
    public Bundle C;
    public Account D;
    public v8.d[] E;
    public v8.d[] F;
    public final boolean G;
    public final int H;
    public boolean I;
    public final String J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f34780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f34781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f34782f;

    public g(int i4, int i10, int i11, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, v8.d[] dVarArr, v8.d[] dVarArr2, boolean z2, int i12, boolean z8, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? K : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        v8.d[] dVarArr3 = L;
        v8.d[] dVarArr4 = dVarArr == null ? dVarArr3 : dVarArr;
        dVarArr3 = dVarArr2 != null ? dVarArr2 : dVarArr3;
        this.f34777a = i4;
        this.f34778b = i10;
        this.f34779c = i11;
        if ("com.google.android.gms".equals(str)) {
            this.f34780d = "com.google.android.gms";
        } else {
            this.f34780d = str;
        }
        if (i4 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i13 = a.f34737b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface m0Var = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new m0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 6);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        m0 m0Var2 = (m0) m0Var;
                        Parcel parcelI0 = m0Var2.i0(m0Var2.u0(), 2);
                        Account account3 = (Account) p9.g.a(parcelI0, Account.CREATOR);
                        parcelI0.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th2) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th2;
                }
            }
            this.D = account2;
        } else {
            this.f34781e = iBinder;
            this.D = account;
        }
        this.f34782f = scopeArr2;
        this.C = bundle2;
        this.E = dVarArr4;
        this.F = dVarArr3;
        this.G = z2;
        this.H = i12;
        this.I = z8;
        this.J = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        q8.d.a(this, parcel, i4);
    }
}
