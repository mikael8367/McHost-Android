package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ys implements c8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ps f15372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ at f15373c;

    public /* synthetic */ ys(at atVar, ps psVar, int i4) {
        this.f15371a = i4;
        this.f15372b = psVar;
        this.f15373c = atVar;
    }

    @Override // c8.e
    public final void h(u8.m mVar) {
        switch (this.f15371a) {
            case 0:
                int i4 = mVar.f33374b;
                try {
                    String canonicalName = this.f15373c.f6318a.getClass().getCanonicalName();
                    String str = (String) mVar.f33375c;
                    String str2 = (String) mVar.f33376d;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 43 + String.valueOf(i4).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
                    sb2.append(canonicalName);
                    sb2.append("failed to loaded mediation ad: ErrorCode = ");
                    sb2.append(i4);
                    sb2.append(". ErrorMessage = ");
                    sb2.append(str);
                    sb2.append(". ErrorDomain = ");
                    sb2.append(str2);
                    a8.m.a(sb2.toString());
                    ps psVar = this.f15372b;
                    psVar.r2(mVar.p());
                    psVar.c4(i4, str);
                    psVar.zzg(i4);
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                    return;
                }
                break;
            case 1:
                int i10 = mVar.f33374b;
                try {
                    String canonicalName2 = this.f15373c.f6318a.getClass().getCanonicalName();
                    String str3 = (String) mVar.f33375c;
                    String str4 = (String) mVar.f33376d;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(canonicalName2).length() + 41 + String.valueOf(i10).length() + 17 + String.valueOf(str3).length() + 16 + String.valueOf(str4).length());
                    sb3.append(canonicalName2);
                    sb3.append("failed to load mediation ad: ErrorCode = ");
                    sb3.append(i10);
                    sb3.append(". ErrorMessage = ");
                    sb3.append(str3);
                    sb3.append(". ErrorDomain = ");
                    sb3.append(str4);
                    a8.m.a(sb3.toString());
                    ps psVar2 = this.f15372b;
                    psVar2.r2(mVar.p());
                    psVar2.c4(i10, str3);
                    psVar2.zzg(i10);
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                    return;
                }
                break;
            default:
                int i11 = mVar.f33374b;
                try {
                    String canonicalName3 = this.f15373c.f6318a.getClass().getCanonicalName();
                    String str5 = (String) mVar.f33375c;
                    String str6 = (String) mVar.f33376d;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(canonicalName3).length() + 41 + String.valueOf(i11).length() + 17 + String.valueOf(str5).length() + 16 + String.valueOf(str6).length());
                    sb4.append(canonicalName3);
                    sb4.append("failed to load mediation ad: ErrorCode = ");
                    sb4.append(i11);
                    sb4.append(". ErrorMessage = ");
                    sb4.append(str5);
                    sb4.append(". ErrorDomain = ");
                    sb4.append(str6);
                    a8.m.a(sb4.toString());
                    ps psVar3 = this.f15372b;
                    psVar3.r2(mVar.p());
                    psVar3.c4(i11, str5);
                    psVar3.zzg(i11);
                } catch (RemoteException e12) {
                    a8.m.d("", e12);
                }
                break;
        }
    }

    @Override // c8.e
    public final /* synthetic */ Object onSuccess(Object obj) {
        switch (this.f15371a) {
            case 0:
                ps psVar = this.f15372b;
                c8.i iVar = (c8.i) obj;
                try {
                    this.f15373c.f6322e = iVar.getView();
                    psVar.zzj();
                    break;
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                }
                return new ws(psVar);
            case 1:
                ps psVar2 = this.f15372b;
                try {
                    this.f15373c.C = (com.google.ads.mediation.a) obj;
                    psVar2.zzj();
                    break;
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                }
                return new ws(psVar2);
            default:
                ps psVar3 = this.f15372b;
                try {
                    this.f15373c.D = (com.google.ads.mediation.unity.p) obj;
                    psVar3.zzj();
                    break;
                } catch (RemoteException e12) {
                    a8.m.d("", e12);
                }
                return new vw(psVar3);
        }
    }
}
