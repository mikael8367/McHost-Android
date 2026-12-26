package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vn1 extends tn1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final co1 f13951a = new co1();

    public final tn1 e(String str) {
        return (tn1) this.f13951a.get(str);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof vn1) && ((vn1) obj).f13951a.equals(this.f13951a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f13951a.hashCode();
    }
}
