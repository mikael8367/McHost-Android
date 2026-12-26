package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15866c;

    public zy1(String str, boolean z2, boolean z8) {
        this.f15864a = str;
        this.f15865b = z2;
        this.f15866c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != zy1.class) {
            return false;
        }
        zy1 zy1Var = (zy1) obj;
        return TextUtils.equals(this.f15864a, zy1Var.f15864a) && this.f15865b == zy1Var.f15865b && this.f15866c == zy1Var.f15866c;
    }

    public final int hashCode() {
        return ((((this.f15864a.hashCode() + 31) * 31) + (true != this.f15865b ? 1237 : 1231)) * 31) + (true != this.f15866c ? 1237 : 1231);
    }
}
