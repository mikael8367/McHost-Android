package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f11585h;

    public pb(String str, String str2, long j, long j10, long j11, long j12, List list) {
        this.f11579b = str;
        this.f11580c = true == "".equals(str2) ? null : str2;
        this.f11581d = j;
        this.f11582e = j10;
        this.f11583f = j11;
        this.f11584g = j12;
        this.f11585h = list;
    }

    public static pb a(qb qbVar) throws IOException {
        if (sb.h(qbVar) != 538247942) {
            throw new IOException();
        }
        String strL = sb.l(qbVar);
        String strL2 = sb.l(qbVar);
        long j = sb.j(qbVar);
        long j10 = sb.j(qbVar);
        long j11 = sb.j(qbVar);
        long j12 = sb.j(qbVar);
        int iH = sb.h(qbVar);
        if (iH < 0) {
            throw new IOException(s.f0.m(iH, "readHeaderList size=", new StringBuilder(String.valueOf(iH).length() + 20)));
        }
        List arrayList = iH == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i4 = 0; i4 < iH; i4++) {
            arrayList.add(new bb(sb.l(qbVar).intern(), sb.l(qbVar).intern()));
        }
        return new pb(strL, strL2, j, j10, j11, j12, arrayList);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public pb(String str, ya yaVar) {
        String str2 = yaVar.f14805b;
        long j = yaVar.f14806c;
        long j10 = yaVar.f14807d;
        long j11 = yaVar.f14808e;
        long j12 = yaVar.f14809f;
        ?? arrayList = yaVar.f14811h;
        if (arrayList == 0) {
            Map map = yaVar.f14810g;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new bb((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j, j10, j11, j12, arrayList);
    }
}
