package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f8532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8537f;

    public h41(IBinder iBinder, String str, int i4, float f10, int i10, String str2) {
        this.f8532a = iBinder;
        this.f8533b = str;
        this.f8534c = i4;
        this.f8535d = f10;
        this.f8536e = i10;
        this.f8537f = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h41) {
            h41 h41Var = (h41) obj;
            String str3 = h41Var.f8537f;
            String str4 = h41Var.f8533b;
            if (this.f8532a.equals(h41Var.f8532a) && ((str = this.f8533b) != null ? str.equals(str4) : str4 == null) && this.f8534c == h41Var.f8534c && Float.floatToIntBits(this.f8535d) == Float.floatToIntBits(h41Var.f8535d) && this.f8536e == h41Var.f8536e && ((str2 = this.f8537f) != null ? str2.equals(str3) : str3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f8532a.hashCode() ^ 1000003;
        String str = this.f8533b;
        int iHashCode2 = (((((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f8534c) * 1000003) ^ Float.floatToIntBits(this.f8535d);
        String str2 = this.f8537f;
        return ((((iHashCode2 * (-429739981)) ^ this.f8536e) * (-721379959)) ^ (str2 != null ? str2.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String string = this.f8532a.toString();
        int length = string.length();
        String str = this.f8533b;
        int length2 = String.valueOf(str).length();
        int i4 = this.f8534c;
        int length3 = String.valueOf(i4).length();
        float f10 = this.f8535d;
        int length4 = String.valueOf(f10).length();
        int i10 = this.f8536e;
        int length5 = String.valueOf(i10).length();
        String str2 = this.f8537f;
        StringBuilder sb2 = new StringBuilder(length + 46 + length2 + 16 + length3 + 23 + length4 + 74 + length5 + 33 + String.valueOf(str2).length() + 30);
        a4.a.u(sb2, "OverlayDisplayShowRequest{windowToken=", string, ", appId=", str);
        sb2.append(", layoutGravity=");
        sb2.append(i4);
        sb2.append(", layoutVerticalMargin=");
        sb2.append(f10);
        sb2.append(", displayMode=0, triggerMode=0, theme=0, sessionToken=null, windowWidthPx=");
        sb2.append(i10);
        sb2.append(", deeplinkUrl=null, adFieldEnifd=");
        sb2.append(str2);
        sb2.append(", thirdPartyAuthCallerId=null}");
        return sb2.toString();
    }
}
