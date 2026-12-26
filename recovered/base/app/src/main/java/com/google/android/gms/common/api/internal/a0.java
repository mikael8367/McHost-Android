package com.google.android.gms.common.api.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import cf.g1;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.measurement.sa;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends aa.c implements com.google.android.gms.common.api.j, com.google.android.gms.common.api.k {
    public static final sa E = z9.b.f37052a;
    public aa.a C;
    public r D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sa f5975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f5976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v7.n f5977f;

    public a0(Context context, tx0 tx0Var, v7.n nVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 4);
        this.f5973b = context;
        this.f5974c = tx0Var;
        this.f5977f = nVar;
        this.f5976e = (Set) nVar.f34143a;
        this.f5975d = E;
    }

    @Override // com.google.android.gms.common.api.k
    public final void M(v8.b bVar) {
        this.D.b(bVar);
    }

    @Override // com.google.android.gms.common.api.j
    public final void m(int i4) {
        r rVar = this.D;
        p pVar = (p) ((e) rVar.f6037f).F.get((a) rVar.f6034c);
        if (pVar != null) {
            if (pVar.E) {
                pVar.k(new v8.b(17, null, null));
            } else {
                pVar.m(i4);
            }
        }
    }

    @Override // com.google.android.gms.common.api.j
    public final void onConnected() {
        aa.a aVar = this.C;
        aVar.getClass();
        int i4 = 4;
        boolean z2 = false;
        try {
            aVar.B.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? r8.b.a(aVar.f34746c).b() : null;
            Integer num = aVar.D;
            w8.z.h(num);
            w8.s sVar = new w8.s(2, account, num.intValue(), googleSignInAccountB);
            aa.d dVar = (aa.d) aVar.m();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(dVar.f13256c);
            int i10 = n9.a.f28418a;
            parcelObtain.writeInt(1);
            int iK = g1.K(parcelObtain, 20293);
            g1.J(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            g1.C(parcelObtain, 2, sVar, 0);
            g1.L(parcelObtain, iK);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                dVar.f13255b.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f5974c.post(new pa.k0(i4, this, new aa.f(1, new v8.b(8, null, null), null), z2));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }
}
