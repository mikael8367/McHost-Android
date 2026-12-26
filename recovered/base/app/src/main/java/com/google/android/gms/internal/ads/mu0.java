package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mu0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ du0 f10691b;

    public /* synthetic */ mu0(du0 du0Var, int i4) {
        this.f10690a = i4;
        this.f10691b = du0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f10690a;
        du0 du0Var = this.f10691b;
        switch (i4) {
            case 0:
                du0Var.v();
                break;
            case 1:
                v7.p0 p0Var = du0Var.f7388h;
                if (p0Var != null) {
                    try {
                        p0Var.h1((v7.v2) du0Var.f7385e.get());
                    } catch (RemoteException unused) {
                        int i10 = z7.z.f37050b;
                        a8.m.f("Failed to call onAdsExhausted");
                    }
                }
                v7.q0 q0Var = du0Var.f7389i;
                if (q0Var != null) {
                    try {
                        String str = du0Var.f7391l;
                        Parcel parcelG1 = q0Var.g1();
                        parcelG1.writeString(str);
                        q0Var.G1(parcelG1, 2);
                    } catch (RemoteException unused2) {
                        int i11 = z7.z.f37050b;
                        a8.m.f("Failed to call onAdsExhausted");
                        return;
                    }
                }
                break;
            case 2:
                if (du0Var.f7396q != null) {
                    du0Var.f7397r.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iS = du0Var.s();
                    String strG = du0Var.g();
                    du0Var.f7396q.t("pae", "paeo_ts", jCurrentTimeMillis, iS, 0, null, du0Var.f7398s, strG);
                }
                break;
            case 3:
                du0Var.e();
                break;
            case 4:
                du0Var.e();
                break;
            default:
                du0Var.w();
                break;
        }
    }

    public mu0(du0 du0Var) {
        this.f10690a = 0;
        Objects.requireNonNull(du0Var);
        this.f10691b = du0Var;
    }
}
