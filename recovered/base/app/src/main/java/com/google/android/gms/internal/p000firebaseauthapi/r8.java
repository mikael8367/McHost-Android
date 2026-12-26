package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f16772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f16773b;

    public r8(Class cls, Class cls2) {
        this.f16772a = cls;
        this.f16773b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r8)) {
            return false;
        }
        r8 r8Var = (r8) obj;
        return r8Var.f16772a.equals(this.f16772a) && r8Var.f16773b.equals(this.f16773b);
    }

    public final int hashCode() {
        return Objects.hash(this.f16772a, this.f16773b);
    }

    public final String toString() {
        return c.i(this.f16772a.getSimpleName(), " with primitive type: ", this.f16773b.getSimpleName());
    }
}
