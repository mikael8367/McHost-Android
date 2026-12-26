package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f8879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v61 f8881c;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public i2(Uri uri, v61 v61Var) {
        List list = Collections.EMPTY_LIST;
        this.f8879a = uri;
        ArrayList arrayList = ea.f7593a;
        this.f8880b = list;
        this.f8881c = v61Var;
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArr = new Object[4];
        if (v61Var.size() <= 0) {
            v61.p(objArr, 0);
        } else {
            v61Var.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return this.f8879a.equals(i2Var.f8879a) && this.f8880b.equals(i2Var.f8880b) && this.f8881c.equals(i2Var.f8881c);
    }

    public final int hashCode() {
        return (int) ((((long) ((this.f8881c.hashCode() + com.google.android.recaptcha.internal.a.e(this.f8880b, this.f8879a.hashCode() * 923521, 961)) * 31)) * 31) - Long.MAX_VALUE);
    }
}
