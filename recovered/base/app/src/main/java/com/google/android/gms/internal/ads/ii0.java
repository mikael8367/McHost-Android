package com.google.android.gms.internal.ads;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ii0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f9066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y7.d f9067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9069d;

    public ii0(Activity activity, y7.d dVar, String str, String str2) {
        this.f9066a = activity;
        this.f9067b = dVar;
        this.f9068c = str;
        this.f9069d = str2;
    }

    public final boolean equals(Object obj) {
        y7.d dVar;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ii0) {
            ii0 ii0Var = (ii0) obj;
            String str3 = ii0Var.f9069d;
            String str4 = ii0Var.f9068c;
            y7.d dVar2 = ii0Var.f9067b;
            if (this.f9066a.equals(ii0Var.f9066a) && ((dVar = this.f9067b) != null ? dVar.equals(dVar2) : dVar2 == null) && ((str = this.f9068c) != null ? str.equals(str4) : str4 == null) && ((str2 = this.f9069d) != null ? str2.equals(str3) : str3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9066a.hashCode() ^ 1000003;
        y7.d dVar = this.f9067b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        String str = this.f9068c;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f9069d;
        return iHashCode3 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f9066a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f9067b);
        int length2 = strValueOf.length();
        String str = this.f9068c;
        int length3 = String.valueOf(str).length();
        String str2 = this.f9069d;
        StringBuilder sb2 = new StringBuilder(length + 40 + length2 + 13 + length3 + 6 + String.valueOf(str2).length() + 1);
        a4.a.u(sb2, "OfflineUtilsParams{activity=", string, ", adOverlay=", strValueOf);
        a4.a.u(sb2, ", gwsQueryId=", str, ", uri=", str2);
        sb2.append("}");
        return sb2.toString();
    }
}
