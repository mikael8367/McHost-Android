package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sk0 implements xi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ge0 f12861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12862c;

    public sk0(hl0 hl0Var, ge0 ge0Var) {
        this.f12860a = 1;
        this.f12862c = hl0Var;
        this.f12861b = ge0Var;
    }

    @Override // com.google.android.gms.internal.ads.xi0
    public final yi0 a(String str, JSONObject jSONObject) {
        yi0 yi0Var;
        qt qtVarB;
        switch (this.f12860a) {
            case 0:
                synchronized (this) {
                    try {
                        HashMap map = (HashMap) this.f12862c;
                        yi0Var = (yi0) map.get(str);
                        if (yi0Var == null) {
                            yi0Var = new yi0(this.f12861b.a(str, jSONObject), new tj0(), str);
                            map.put(str, yi0Var);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return yi0Var;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15277x2)).booleanValue()) {
                    try {
                        qtVarB = this.f12861b.b(str);
                    } catch (RemoteException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.d("Coundn't create RTB adapter: ", e10);
                    }
                    break;
                } else {
                    ConcurrentHashMap concurrentHashMap = ((hl0) this.f12862c).f8677a;
                    qtVarB = concurrentHashMap.containsKey(str) ? (qt) concurrentHashMap.get(str) : null;
                }
                if (qtVarB == null) {
                    return null;
                }
                return new yi0(qtVarB, new sj0(), str);
        }
    }

    public sk0(ge0 ge0Var) {
        this.f12860a = 0;
        this.f12862c = new HashMap();
        this.f12861b = ge0Var;
    }
}
