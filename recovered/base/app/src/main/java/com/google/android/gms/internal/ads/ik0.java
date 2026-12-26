package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ik0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f9076e;

    public ik0(String str, String str2, int i4, long j, Integer num) {
        this.f9072a = str;
        this.f9073b = str2;
        this.f9074c = i4;
        this.f9075d = j;
        this.f9076e = num;
    }

    public final String toString() {
        Integer num;
        int i4 = this.f9074c;
        long j = this.f9075d;
        String str = this.f9072a;
        StringBuilder sb2 = new StringBuilder(a4.a.b(String.valueOf(str).length(), 1, String.valueOf(i4).length(), 1, String.valueOf(j).length()));
        sb2.append(str);
        sb2.append(".");
        sb2.append(i4);
        sb2.append(".");
        sb2.append(j);
        String string = sb2.toString();
        String str2 = this.f9073b;
        if (!TextUtils.isEmpty(str2)) {
            string = a4.a.j(new StringBuilder(string.length() + 1 + String.valueOf(str2).length()), string, ".", str2);
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.v2)).booleanValue() || (num = this.f9076e) == null || TextUtils.isEmpty(str2)) {
            return string;
        }
        StringBuilder sb3 = new StringBuilder(string.length() + 1 + num.toString().length());
        sb3.append(string);
        sb3.append(".");
        sb3.append(num);
        return sb3.toString();
    }
}
