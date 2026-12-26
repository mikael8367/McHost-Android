package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gu extends NativeAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ep f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8384b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8385c = new ArrayList();

    public gu(ep epVar) {
        new AtomicLong();
        this.f8383a = epVar;
        try {
            List listZzf = epVar.zzf();
            if (listZzf != null) {
                for (Object obj : listZzf) {
                    go goVarI4 = obj instanceof IBinder ? vn.i4((IBinder) obj) : null;
                    if (goVarI4 != null) {
                        this.f8384b.add(new vf(goVarI4));
                    }
                }
            }
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        try {
            List listD = this.f8383a.d();
            if (listD != null) {
                for (Object obj2 : listD) {
                    v7.l1 l1VarI4 = obj2 instanceof IBinder ? v7.m2.i4((IBinder) obj2) : null;
                    if (l1VarI4 != null) {
                        this.f8385c.add(new ea.r(l1VarI4));
                    }
                }
            }
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
        try {
            go goVarZzh = this.f8383a.zzh();
            if (goVarZzh != null) {
                new vf(goVarZzh);
            }
        } catch (RemoteException e12) {
            a8.m.d("", e12);
        }
        try {
            if (this.f8383a.a() != null) {
                new wy0(this.f8383a.a());
            }
        } catch (RemoteException e13) {
            a8.m.d("", e13);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String a() {
        try {
            return this.f8383a.zzg();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final String b() {
        try {
            return this.f8383a.zze();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final p7.q c() {
        v7.w1 w1VarQ;
        try {
            w1VarQ = this.f8383a.Q();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            w1VarQ = null;
        }
        if (w1VarQ != null) {
            return new p7.q(w1VarQ);
        }
        return null;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final /* bridge */ /* synthetic */ e9.a d() {
        try {
            return this.f8383a.g();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.f8383a.y2(bundle);
        } catch (RemoteException e10) {
            a8.m.d("Failed to record native event", e10);
        }
    }
}
