package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f7951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f7952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7953e;

    public fb(int i4, byte[] bArr, Map map, List list, boolean z2) {
        this.f7949a = i4;
        this.f7950b = bArr;
        this.f7951c = map;
        this.f7952d = list == null ? null : Collections.unmodifiableList(list);
        this.f7953e = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    public fb(int i4, byte[] bArr, Map map, boolean z2) {
        ?? arrayList;
        if (map == null) {
            arrayList = 0;
        } else if (map.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new bb((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(i4, bArr, map, arrayList, z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    public fb(int i4, byte[] bArr, boolean z2, List list) {
        ?? treeMap;
        if (list == null) {
            treeMap = 0;
        } else if (list.isEmpty()) {
            treeMap = Collections.EMPTY_MAP;
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bb bbVar = (bb) it.next();
                treeMap.put(bbVar.f6530a, bbVar.f6531b);
            }
        }
        this(i4, bArr, treeMap, list, z2);
    }
}
