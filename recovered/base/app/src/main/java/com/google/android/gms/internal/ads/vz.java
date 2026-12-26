package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14009a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14013e;

    public /* synthetic */ vz(o10 o10Var, View view, bx bxVar, int i4) {
        this.f14011c = o10Var;
        this.f14012d = view;
        this.f14013e = bxVar;
        this.f14010b = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14009a) {
            case 0:
                HashMap map = new HashMap();
                map.put("event", "precacheComplete");
                map.put("src", (String) this.f14011c);
                map.put("cachedSrc", (String) this.f14012d);
                map.put("totalBytes", Integer.toString(this.f14010b));
                ((yz) this.f14013e).r(map);
                return;
            case 1:
                ((o10) this.f14011c).k((View) this.f14012d, (bx) this.f14013e, this.f14010b - 1);
                return;
            default:
                m41 m41Var = (m41) this.f14011c;
                j41 j41Var = (j41) this.f14012d;
                int i4 = this.f14010b;
                n6.d dVar = (n6.d) this.f14013e;
                String str = m41Var.f10467b;
                try {
                    uj0 uj0Var = m41Var.f10466a;
                    if (uj0Var == null) {
                        throw null;
                    }
                    e41 e41Var = (e41) uj0Var.F;
                    if (e41Var == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("callerPackage", str);
                    bundle.putInt("displayMode", i4);
                    String str2 = j41Var.f9274a;
                    if (!m41.b(str2)) {
                        str2.getClass();
                        bundle.putString("sessionToken", str2.trim());
                    }
                    String str3 = j41Var.f9275b;
                    if (!m41.b(str3)) {
                        str3.getClass();
                        bundle.putString("appId", str3.trim());
                    }
                    l41 l41Var = new l41(m41Var, dVar);
                    c41 c41Var = (c41) e41Var;
                    Parcel parcelG1 = c41Var.g1();
                    vh.c(parcelG1, bundle);
                    vh.e(parcelG1, l41Var);
                    c41Var.M1(parcelG1, 3);
                    return;
                } catch (RemoteException e10) {
                    m41.f10464c.d(e10, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i4), str);
                    return;
                }
        }
    }

    public /* synthetic */ vz(m41 m41Var, j41 j41Var, int i4, n6.d dVar) {
        this.f14011c = m41Var;
        this.f14012d = j41Var;
        this.f14010b = i4;
        this.f14013e = dVar;
    }

    public vz(yz yzVar, String str, String str2, int i4) {
        this.f14011c = str;
        this.f14012d = str2;
        this.f14010b = i4;
        this.f14013e = yzVar;
    }
}
