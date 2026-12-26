package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jj extends x8.a {
    public static final Parcelable.Creator<jj> CREATOR = new hj(1);
    public final boolean C;
    public long D;
    public String E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f9408f;

    public jj(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean z2, long j10, String str5, int i4) {
        this.f9403a = str;
        this.f9404b = j;
        this.f9405c = str2 == null ? "" : str2;
        this.f9406d = str3 == null ? "" : str3;
        this.f9407e = str4 == null ? "" : str4;
        this.f9408f = bundle == null ? new Bundle() : bundle;
        this.C = z2;
        this.D = j10;
        this.E = str5;
        this.F = i4;
    }

    public static jj e(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 51);
                sb2.append("Expected 2 path parts for namespace and id, found :");
                sb2.append(size);
                String string = sb2.toString();
                int i4 = z7.z.f37050b;
                a8.m.f(string);
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean zEquals = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long j = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new jj(queryParameter, j, host, str, str2, bundle, zEquals, 0L, "", 0);
        } catch (NullPointerException e10) {
            e = e10;
            int i10 = z7.z.f37050b;
            a8.m.g("Unable to parse Uri into cache offering.", e);
            return null;
        } catch (NumberFormatException e11) {
            e = e11;
            int i11 = z7.z.f37050b;
            a8.m.g("Unable to parse Uri into cache offering.", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f9403a);
        cf.g1.J(parcel, 3, 8);
        parcel.writeLong(this.f9404b);
        cf.g1.D(parcel, 4, this.f9405c);
        cf.g1.D(parcel, 5, this.f9406d);
        cf.g1.D(parcel, 6, this.f9407e);
        cf.g1.v(parcel, 7, this.f9408f);
        cf.g1.J(parcel, 8, 4);
        parcel.writeInt(this.C ? 1 : 0);
        long j = this.D;
        cf.g1.J(parcel, 9, 8);
        parcel.writeLong(j);
        cf.g1.D(parcel, 10, this.E);
        int i10 = this.F;
        cf.g1.J(parcel, 11, 4);
        parcel.writeInt(i10);
        cf.g1.L(parcel, iK);
    }
}
