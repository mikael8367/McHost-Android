package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dt extends uh implements us {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.ads.mediation.a f7372a;

    public dt(com.google.ads.mediation.a aVar) {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        this.f7372a = aVar;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void E(e9.a aVar) {
        this.f7372a.getClass();
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float H() {
        this.f7372a.getClass();
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void L2() {
        this.f7372a.getClass();
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void U1(e9.a aVar) {
        this.f7372a.getClass();
    }

    @Override // com.google.android.gms.internal.ads.us
    public final boolean Z0() {
        return this.f7372a.f5843n;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a a() {
        this.f7372a.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void b0() {
        this.f7372a.getClass();
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float d() {
        this.f7372a.getClass();
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void d1(e9.a aVar, e9.a aVar2, e9.a aVar3) {
        View view = (View) e9.b.G1(aVar);
        this.f7372a.getClass();
        if (s7.f.f32074a.get(view) != null) {
            throw new ClassCastException();
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 2:
                String str = this.f7372a.f5831a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 3:
                List listZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeList(listZzf);
                return true;
            case 4:
                String str2 = this.f7372a.f5833c;
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 5:
                go goVarZzh = zzh();
                parcel2.writeNoException();
                vh.e(parcel2, goVarZzh);
                return true;
            case 6:
                String str3 = this.f7372a.f5835e;
                parcel2.writeNoException();
                parcel2.writeString(str3);
                return true;
            case 7:
                String str4 = this.f7372a.f5836f;
                parcel2.writeNoException();
                parcel2.writeString(str4);
                return true;
            case 8:
                double dZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeDouble(dZzk);
                return true;
            case 9:
                String str5 = this.f7372a.f5838h;
                parcel2.writeNoException();
                parcel2.writeString(str5);
                return true;
            case 10:
                String str6 = this.f7372a.f5839i;
                parcel2.writeNoException();
                parcel2.writeString(str6);
                return true;
            case 11:
                v7.a2 a2VarZzn = zzn();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarZzn);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 13:
                zzp();
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 14:
                a();
                parcel2.writeNoException();
                ClassLoader classLoader3 = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 15:
                e9.a aVarZzr = zzr();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZzr);
                return true;
            case 16:
                Bundle bundleX3 = x3();
                parcel2.writeNoException();
                vh.d(parcel2, bundleX3);
                return true;
            case 17:
                boolean z2 = this.f7372a.f5842m;
                parcel2.writeNoException();
                ClassLoader classLoader4 = vh.f13893a;
                parcel2.writeInt(z2 ? 1 : 0);
                return true;
            case 18:
                boolean z8 = this.f7372a.f5843n;
                parcel2.writeNoException();
                ClassLoader classLoader5 = vh.f13893a;
                parcel2.writeInt(z8 ? 1 : 0);
                return true;
            case 19:
                b0();
                parcel2.writeNoException();
                return true;
            case 20:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                E(aVarZ1);
                parcel2.writeNoException();
                return true;
            case 21:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                d1(aVarZ2, aVarZ3, aVarZ4);
                parcel2.writeNoException();
                return true;
            case 22:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                U1(aVarZ5);
                parcel2.writeNoException();
                return true;
            case 23:
                d();
                parcel2.writeNoException();
                parcel2.writeFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return true;
            case 24:
                s();
                parcel2.writeNoException();
                parcel2.writeFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return true;
            case 25:
                H();
                parcel2.writeNoException();
                parcel2.writeFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return true;
            case 26:
                L2();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.us
    public final boolean i() {
        return this.f7372a.f5842m;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float s() {
        this.f7372a.getClass();
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final Bundle x3() {
        return this.f7372a.f5841l;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zze() {
        return this.f7372a.f5831a;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final List zzf() {
        List<ho> list = this.f7372a.f5832b;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ho hoVar : list) {
                arrayList.add(new vn(hoVar.f8709b, hoVar.f8710c, hoVar.f8711d, hoVar.f8712e, hoVar.f8713f, null));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzg() {
        return this.f7372a.f5833c;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final go zzh() {
        ho hoVar = this.f7372a.f5834d;
        if (hoVar != null) {
            return new vn(hoVar.f8709b, hoVar.f8710c, hoVar.f8711d, hoVar.f8712e, hoVar.f8713f, null);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzi() {
        return this.f7372a.f5835e;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzj() {
        return this.f7372a.f5836f;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final double zzk() {
        Double d10 = this.f7372a.f5837g;
        if (d10 != null) {
            return d10.doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzl() {
        return this.f7372a.f5838h;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzm() {
        return this.f7372a.f5839i;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final v7.a2 zzn() {
        v7.a2 a2Var;
        p7.s sVar = this.f7372a.j;
        if (sVar == null) {
            return null;
        }
        synchronized (sVar.f29764a) {
            a2Var = sVar.f29765b;
        }
        return a2Var;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final ao zzo() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a zzp() {
        this.f7372a.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a zzr() {
        Object obj = this.f7372a.f5840k;
        if (obj == null) {
            return null;
        }
        return new e9.b(obj);
    }
}
