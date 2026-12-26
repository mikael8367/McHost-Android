package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.unity3d.ads.metadata.MediationMetaData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ll0 extends uh implements st {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10246e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final my f10247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f10248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10250d;

    public ll0(String str, qt qtVar, my myVar, long j) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        JSONObject jSONObject = new JSONObject();
        this.f10248b = jSONObject;
        this.f10250d = false;
        this.f10247a = myVar;
        this.f10249c = j;
        try {
            jSONObject.put("adapter_version", qtVar.zzf().toString());
            jSONObject.put("sdk_version", qtVar.zzg().toString());
            jSONObject.put(MediationMetaData.KEY_NAME, str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.st
    public final synchronized void b(v7.z1 z1Var) {
        i4(2, z1Var.f34186b);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            String string = parcel.readString();
            vh.f(parcel);
            n(string);
        } else if (i4 == 2) {
            String string2 = parcel.readString();
            vh.f(parcel);
            synchronized (this) {
                i4(2, string2);
            }
        } else {
            if (i4 != 3) {
                return false;
            }
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            b(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void i4(int i4, String str) {
        try {
            if (this.f10250d) {
                return;
            }
            try {
                JSONObject jSONObject = this.f10248b;
                jSONObject.put("signal_error", str);
                ul ulVar = yl.f15227u2;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    u7.k.C.f33316k.getClass();
                    jSONObject.put("latency", SystemClock.elapsedRealtime() - this.f10249c);
                }
                if (((Boolean) rVar.f34169c.a(yl.f15212t2)).booleanValue()) {
                    jSONObject.put("signal_error_code", i4);
                }
            } catch (JSONException unused) {
            }
            this.f10247a.b(this.f10248b);
            this.f10250d = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.st
    public final synchronized void n(String str) {
        if (this.f10250d) {
            return;
        }
        if (str == null) {
            synchronized (this) {
                i4(2, "Adapter returned null signals");
            }
            return;
        }
        try {
            JSONObject jSONObject = this.f10248b;
            jSONObject.put("signals", str);
            ul ulVar = yl.f15227u2;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                u7.k.C.f33316k.getClass();
                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.f10249c);
            }
            if (((Boolean) rVar.f34169c.a(yl.f15212t2)).booleanValue()) {
                jSONObject.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f10247a.b(this.f10248b);
        this.f10250d = true;
    }
}
