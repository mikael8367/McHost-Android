package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f17690f = new t(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f17691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f17692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f17693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f17694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17695e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.v, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.measurement.v] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public v(v vVar, v vVar2) {
        Object obj;
        Object[] objArr;
        ?? abstractMap = new AbstractMap();
        abstractMap.f17693c = new u(abstractMap, -1);
        abstractMap.f17694d = null;
        abstractMap.f17695e = null;
        int size = vVar2.size() + vVar.size();
        int i4 = vVar.f17692b[vVar.size()] + vVar2.f17692b[vVar2.size()];
        int i10 = size + 1;
        Object[] objArr2 = new Object[i4];
        int[] iArr = new int[i10];
        int i11 = 0;
        iArr[0] = size;
        Map.Entry entryD = vVar.d(0);
        Map.Entry entryD2 = vVar2.d(0);
        int i12 = 0;
        int i13 = 0;
        int iA = size;
        int i14 = 0;
        while (true) {
            if (entryD == null && entryD2 == null) {
                break;
            }
            i14++;
            if (entryD != null) {
                if (entryD2 != null) {
                    int iCompareTo = ((String) entryD.getKey()).compareTo((String) entryD2.getKey());
                    if (iCompareTo == 0) {
                        int i15 = i12 + 1;
                        int i16 = i13 + 1;
                        objArr2[i14] = new AbstractMap.SimpleImmutableEntry((String) entryD.getKey(), new u(abstractMap, i14));
                        u uVar = (u) entryD.getValue();
                        u uVar2 = (u) entryD2.getValue();
                        int i17 = 0;
                        int i18 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            int iB = uVar.b();
                            v vVar3 = uVar.f17674b;
                            if (i17 >= iB - uVar.a() && i18 >= uVar2.b() - uVar2.a()) {
                                break;
                            }
                            int iCompare = i17 == uVar.b() - uVar.a() ? 1 : i18 == uVar2.b() - uVar2.a() ? -1 : 0;
                            if (iCompare == 0) {
                                t tVar = w.f17740b;
                                iCompare = w.f17740b.compare(vVar3.f17691a[uVar.a() + i17], uVar2.f17674b.f17691a[uVar2.a() + i18]);
                            }
                            if (iCompare < 0) {
                                i17++;
                                obj = vVar3.f17691a[uVar.a() + i17];
                            } else {
                                int i19 = i18 + 1;
                                Object obj2 = uVar2.f17674b.f17691a[uVar2.a() + i18];
                                if (iCompare == 0) {
                                    i18 = i19;
                                    obj = obj2;
                                    i17++;
                                } else {
                                    i18 = i19;
                                    obj = obj2;
                                    i17 = i17;
                                }
                            }
                            objArr2[iA] = obj;
                            abstractMap = this;
                            iA++;
                        }
                        iArr[i14] = iA;
                        entryD = vVar.d(i16);
                        entryD2 = vVar2.d(i15);
                        i13 = i16;
                        i12 = i15;
                        i11 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i11 = 0;
                        abstractMap = this;
                    }
                }
                i13++;
                iA = a(entryD, i14, iA, objArr2, iArr);
                entryD = vVar.d(i13);
                i11 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryD;
            i12++;
            int iA2 = a(entryD2, i14, iA, objArr2, iArr);
            entryD2 = vVar2.d(i12);
            iA = iA2;
            entryD = entry;
            i11 = 0;
            abstractMap = this;
        }
        int i20 = iArr[i11];
        int i21 = i20 - i14;
        if (i21 != 0) {
            for (int i22 = i11; i22 <= i14; i22++) {
                iArr[i22] = iArr[i22] - i21;
            }
            int i23 = iArr[i14];
            int i24 = i23 - i14;
            if (c(i4, i23)) {
                objArr = new Object[i23];
                System.arraycopy(objArr2, i11, objArr, i11, i14);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i20, objArr, i14, i24);
            objArr2 = objArr;
        }
        abstractMap.f17691a = objArr2;
        int i25 = iArr[i11] + 1;
        abstractMap.f17692b = c(i10, i25) ? Arrays.copyOf(iArr, i25) : iArr;
    }

    public static boolean c(int i4, int i10) {
        return i4 > 16 && i4 * 9 > i10 * 10;
    }

    public final int a(Map.Entry entry, int i4, int i10, Object[] objArr, int[] iArr) {
        u uVar = (u) entry.getValue();
        int iB = uVar.b() - uVar.a();
        System.arraycopy(uVar.f17674b.f17691a, uVar.a(), objArr, i10, iB);
        objArr[i4] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new u(this, i4));
        int i11 = i10 + iB;
        iArr[i4 + 1] = i11;
        return i11;
    }

    public final Map.Entry d(int i4) {
        if (i4 < this.f17692b[0]) {
            return (Map.Entry) this.f17691a[i4];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f17693c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f17694d == null) {
            this.f17694d = Integer.valueOf(super.hashCode());
        }
        return this.f17694d.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f17695e == null) {
            this.f17695e = super.toString();
        }
        return this.f17695e;
    }

    public v() {
        List list = Collections.EMPTY_LIST;
        this.f17693c = new u(this, -1);
        this.f17694d = null;
        this.f17695e = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.f17691a = c(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.f17692b = iArr;
                return;
            }
            throw s.f0.l(it2);
        }
        throw s.f0.l(it);
    }
}
