package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f17740b = new t(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f17741c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f17742a;

    static {
        List list = Collections.EMPTY_LIST;
        f17741c = new w(new v());
    }

    public w(v vVar) {
        this.f17742a = vVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && ((w) obj).f17742a.equals(this.f17742a);
    }

    public final int hashCode() {
        return ~this.f17742a.hashCode();
    }

    public final String toString() {
        return this.f17742a.toString();
    }
}
