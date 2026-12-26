package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ge0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zq0 f8261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fe0 f8262b;

    public ge0(zq0 zq0Var, fe0 fe0Var) {
        this.f8261a = zq0Var;
        this.f8262b = fe0Var;
    }

    public final ar0 a(String str, JSONObject jSONObject) {
        ms msVarZza;
        fe0 fe0Var = this.f8262b;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                msVarZza = new at(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                msVarZza = new at(new zzbyy());
            } else {
                ks ksVar = (ks) ((AtomicReference) this.f8261a.f15754d).get();
                if (ksVar == null) {
                    int i4 = z7.z.f37050b;
                    a8.m.f("Unexpected call to adapter creator.");
                    throw new RemoteException();
                }
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (ksVar.zzb(string)) {
                            msVarZza = ksVar.zza("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                        } else {
                            msVarZza = ksVar.e0(string) ? ksVar.zza(string) : ksVar.zza("com.google.ads.mediation.customevent.CustomEventAdapter");
                        }
                    } catch (JSONException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.d("Invalid custom event.", e10);
                        msVarZza = ksVar.zza(str);
                    }
                } else {
                    msVarZza = ksVar.zza(str);
                }
            }
            ar0 ar0Var = new ar0(msVarZza);
            fe0Var.a(str, ar0Var);
            return ar0Var;
        } catch (Throwable th2) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Za)).booleanValue()) {
                fe0Var.a(str, null);
            }
            throw new uq0(th2);
        }
    }

    public final qt b(String str) {
        ks ksVar = (ks) ((AtomicReference) this.f8261a.f15754d).get();
        if (ksVar == null) {
            int i4 = z7.z.f37050b;
            a8.m.f("Unexpected call to adapter creator.");
            throw new RemoteException();
        }
        qt qtVarZzd = ksVar.zzd(str);
        fe0 fe0Var = this.f8262b;
        synchronized (fe0Var) {
            if (fe0Var.f7995a.containsKey(str)) {
                return qtVarZzd;
            }
            try {
                fe0Var.f7995a.put(str, new ee0(str, qtVarZzd.zzf(), qtVarZzd.zzg(), true));
                return qtVarZzd;
            } catch (Throwable unused) {
                return qtVarZzd;
            }
        }
    }
}
