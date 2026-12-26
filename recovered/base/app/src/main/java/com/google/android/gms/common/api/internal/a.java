package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.ads.zu;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zu f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.b f5971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5972d;

    public a(zu zuVar, com.google.android.gms.common.api.b bVar, String str) {
        this.f5970b = zuVar;
        this.f5971c = bVar;
        this.f5972d = str;
        this.f5969a = Arrays.hashCode(new Object[]{zuVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return w8.z.l(this.f5970b, aVar.f5970b) && w8.z.l(this.f5971c, aVar.f5971c) && w8.z.l(this.f5972d, aVar.f5972d);
    }

    public final int hashCode() {
        return this.f5969a;
    }
}
