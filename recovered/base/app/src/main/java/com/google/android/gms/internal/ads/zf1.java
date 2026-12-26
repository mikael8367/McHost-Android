package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f15652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f15653b;

    public /* synthetic */ zf1(Class cls, Class cls2) {
        this.f15652a = cls;
        this.f15653b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zf1)) {
            return false;
        }
        zf1 zf1Var = (zf1) obj;
        return zf1Var.f15652a.equals(this.f15652a) && zf1Var.f15653b.equals(this.f15653b);
    }

    public final int hashCode() {
        return Objects.hash(this.f15652a, this.f15653b);
    }

    public final String toString() {
        String simpleName = this.f15652a.getSimpleName();
        String simpleName2 = this.f15653b.getSimpleName();
        return a4.a.j(new StringBuilder(simpleName.length() + 22 + simpleName2.length()), simpleName, " with primitive type: ", simpleName2);
    }
}
