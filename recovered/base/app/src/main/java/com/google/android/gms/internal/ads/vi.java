package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vi extends uh implements bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13898c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi() {
        this((byte) 0);
        this.f13896a = 1;
    }

    @Override // com.google.android.gms.internal.ads.bj
    public final void L0(zi ziVar) {
        switch (this.f13896a) {
            case 0:
                jg0 jg0Var = (jg0) this.f13898c;
                if (jg0Var != null) {
                    jg0Var.b(new wi(ziVar, this.f13897b));
                }
                break;
            default:
                bc0 bc0Var = (bc0) this.f13898c;
                if (bc0Var != null) {
                    ((za1) bc0Var.f6535b).d(ziVar);
                    this.f13898c = null;
                    this.f13897b = null;
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.bj
    public final void f(int i4) {
        switch (this.f13896a) {
            case 0:
                break;
            default:
                this.f13898c = null;
                this.f13897b = null;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        zi yiVar;
        if (i4 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                yiVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                yiVar = iInterfaceQueryLocalInterface instanceof zi ? (zi) iInterfaceQueryLocalInterface : new yi(strongBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd", 0);
            }
            vh.f(parcel);
            L0(yiVar);
        } else if (i4 == 2) {
            int i10 = parcel.readInt();
            vh.f(parcel);
            f(i10);
        } else {
            if (i4 != 3) {
                return false;
            }
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            j(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.bj
    public final void j(v7.z1 z1Var) {
        switch (this.f13896a) {
            case 0:
                jg0 jg0Var = (jg0) this.f13898c;
                if (jg0Var != null) {
                    jg0Var.a(z1Var.f());
                }
                break;
            default:
                bc0 bc0Var = (bc0) this.f13898c;
                if (bc0Var != null) {
                    String string = z1Var.f().toString();
                    String str = this.f13897b;
                    StringBuilder sb2 = new StringBuilder(string.length() + 60 + String.valueOf(str).length());
                    sb2.append("Failed to load app open ad with error parcel: ");
                    sb2.append(string);
                    sb2.append(" for ad unit: ");
                    sb2.append(str);
                    a8.m.f(sb2.toString());
                    ((du0) bc0Var.f6536c).c(z1Var);
                    this.f13898c = null;
                    this.f13897b = null;
                    break;
                }
                break;
        }
    }

    public vi(byte b10) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vi(jg0 jg0Var, String str) {
        this((byte) 0);
        this.f13896a = 0;
        this.f13898c = jg0Var;
        this.f13897b = str;
    }

    private final void i4(int i4) {
    }
}
