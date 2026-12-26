package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zl f15698b = new zl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zl f15699c = new zl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zl f15700d = new zl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15701a;

    public /* synthetic */ zl(int i4) {
        this.f15701a = i4;
    }

    public static final String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i4 = 0;
        int i10 = 0;
        while (i10 < str.length() && str.charAt(i10) == ',') {
            i10++;
        }
        while (length > 0) {
            int i11 = length - 1;
            if (str.charAt(i11) != ',') {
                break;
            }
            length = i11;
        }
        if (length < i10) {
            return null;
        }
        if (i10 != 0) {
            i4 = i10;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i4, length);
    }

    public final String a(String str, String str2) {
        switch (this.f15701a) {
            case 0:
                return str2;
            case 1:
                return str != null ? str : str2;
            default:
                String strB = b(str);
                String strB2 = b(str2);
                if (TextUtils.isEmpty(strB)) {
                    return strB2;
                }
                if (TextUtils.isEmpty(strB2)) {
                    return strB;
                }
                return a4.a.j(new StringBuilder(String.valueOf(strB).length() + 1 + String.valueOf(strB2).length()), strB, ",", strB2);
        }
    }
}
