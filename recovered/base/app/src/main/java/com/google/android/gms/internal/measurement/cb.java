package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.j f17096b;

    public cb(Context context, ka.j jVar) {
        this.f17095a = context;
        this.f17096b = jVar;
    }

    public final boolean equals(Object obj) {
        ka.j jVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof cb) {
            cb cbVar = (cb) obj;
            ka.j jVar2 = cbVar.f17096b;
            if (this.f17095a.equals(cbVar.f17095a) && ((jVar = this.f17096b) != null ? jVar.equals(jVar2) : jVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f17095a.hashCode() ^ 1000003;
        ka.j jVar = this.f17096b;
        return (iHashCode * 1000003) ^ (jVar == null ? 0 : jVar.hashCode());
    }

    public final String toString() {
        String string = this.f17095a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f17096b);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        a4.a.u(sb2, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
