package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cm1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6920f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f6921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6925e;

    static {
        r5.a("media3.datasource");
    }

    public cm1(Uri uri, long j, long j10) {
        this(uri, Collections.EMPTY_MAP, j, j10, 0);
    }

    public final String toString() {
        String string = this.f6921a.toString();
        int length = string.length();
        long j = this.f6923c;
        int length2 = String.valueOf(j).length();
        long j10 = this.f6924d;
        int length3 = String.valueOf(j10).length();
        int i4 = this.f6925e;
        StringBuilder sb2 = new StringBuilder(length + 15 + length2 + 2 + length3 + 8 + String.valueOf(i4).length() + 1);
        sb2.append("DataSpec[GET ");
        sb2.append(string);
        sb2.append(", ");
        sb2.append(j);
        s.f0.x(sb2, ", ", j10, ", null, ");
        return l.c.f(i4, "]", sb2);
    }

    public cm1(Uri uri, Map map, long j, long j10, int i4) {
        boolean z2 = false;
        boolean z8 = j >= 0;
        iz.l(z8);
        iz.l(z8);
        if (j10 > 0) {
            z2 = true;
        } else if (j10 == -1) {
            j10 = -1;
            z2 = true;
        }
        iz.l(z2);
        uri.getClass();
        this.f6921a = uri;
        this.f6922b = Collections.unmodifiableMap(new HashMap(map));
        this.f6923c = j;
        this.f6924d = j10;
        this.f6925e = i4;
    }
}
