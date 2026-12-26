package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h70 extends uh implements v7.w1 {
    public final String C;
    public final aj0 D;
    public final Bundle E;
    public final double F;
    public final int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f8585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8586f;

    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    public h70(hq0 hq0Var, String str, aj0 aj0Var, jq0 jq0Var, String str2) {
        String str3;
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
        String string = null;
        this.f8582b = hq0Var == null ? null : hq0Var.f8732b0;
        this.f8583c = str2;
        this.f8584d = jq0Var == null ? null : jq0Var.f9467b;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && hq0Var != null) {
            try {
                string = hq0Var.f8768v.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.f8581a = string != null ? string : str;
        this.f8585e = aj0Var.f6242a;
        this.D = aj0Var;
        this.F = hq0Var == null ? 0.0d : hq0Var.f8777z0;
        this.G = hq0Var == null ? 2 : hq0Var.L0;
        u7.k.C.f33316k.getClass();
        this.f8586f = System.currentTimeMillis() / 1000;
        ul ulVar = yl.f15257w;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            Bundle bundle = new Bundle();
            if (((Boolean) wlVar2.a(yl.X7)).booleanValue() && jq0Var != null) {
                bundle.putAll(jq0Var.f9475k);
            }
            if (((Boolean) wlVar2.a(yl.Y7)).booleanValue() && hq0Var != null) {
                bundle.putAll(hq0Var.H0);
            }
            this.E = bundle;
        } else {
            if (!((Boolean) wlVar2.a(yl.X7)).booleanValue() || jq0Var == null) {
                this.E = new Bundle();
            } else {
                this.E = jq0Var.f9475k;
            }
            if (((Boolean) wlVar2.a(yl.Y7)).booleanValue() && hq0Var != null) {
                Bundle bundle2 = hq0Var.H0;
                Bundle bundle3 = this.E;
                if (bundle3 != null) {
                    bundle3.putAll(bundle2);
                }
            }
        }
        if (((Boolean) wlVar2.a(yl.Ta)).booleanValue() && jq0Var != null) {
            str3 = jq0Var.f9474i;
            str3 = TextUtils.isEmpty(str3) ? "" : str3;
        }
        this.C = str3;
    }

    public static v7.w1 i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        return iInterfaceQueryLocalInterface instanceof v7.w1 ? (v7.w1) iInterfaceQueryLocalInterface : new v7.v1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 1:
                parcel2.writeNoException();
                parcel2.writeString(this.f8581a);
                return true;
            case 2:
                parcel2.writeNoException();
                parcel2.writeString(this.f8582b);
                return true;
            case 3:
                parcel2.writeNoException();
                parcel2.writeTypedList(this.f8585e);
                return true;
            case 4:
                v7.g3 g3VarZzh = zzh();
                parcel2.writeNoException();
                vh.d(parcel2, g3VarZzh);
                return true;
            case 5:
                parcel2.writeNoException();
                vh.d(parcel2, this.E);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeString(this.f8583c);
                return true;
            default:
                return false;
        }
    }

    @Override // v7.w1
    public final String zze() {
        return this.f8581a;
    }

    @Override // v7.w1
    public final String zzf() {
        return this.f8582b;
    }

    @Override // v7.w1
    public final List zzg() {
        return this.f8585e;
    }

    @Override // v7.w1
    public final v7.g3 zzh() {
        aj0 aj0Var = this.D;
        if (aj0Var != null) {
            return aj0Var.f6247f;
        }
        return null;
    }

    @Override // v7.w1
    public final Bundle zzi() {
        return this.E;
    }

    @Override // v7.w1
    public final String zzj() {
        return this.f8583c;
    }
}
