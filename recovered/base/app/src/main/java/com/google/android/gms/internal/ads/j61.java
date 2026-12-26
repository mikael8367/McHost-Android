package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j61 implements Map, Serializable {
    public static final Object C = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f9292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f9293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object[] f9294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f9295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f9296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f9297f;

    public final int[] a() {
        int[] iArr = this.f9293b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] c() {
        Object[] objArr = this.f9294c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        if (e()) {
            return;
        }
        this.f9296e += 32;
        Map mapF = f();
        if (mapF != null) {
            this.f9296e = Math.min(Math.max(size(), 3), 1073741823);
            mapF.clear();
            this.f9292a = null;
            this.f9297f = 0;
            return;
        }
        Arrays.fill(c(), 0, this.f9297f, (Object) null);
        Arrays.fill(d(), 0, this.f9297f, (Object) null);
        Object obj = this.f9292a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f9297f, 0);
        this.f9297f = 0;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.containsKey(obj);
        }
        return j(obj) != -1;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.containsValue(obj);
        }
        for (int i4 = 0; i4 < this.f9297f; i4++) {
            if (Objects.equals(obj, d()[i4])) {
                return true;
            }
        }
        return false;
    }

    public final Object[] d() {
        Object[] objArr = this.f9295d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final boolean e() {
        return this.f9292a == null;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new h61(this, 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return yv0.j(obj, this);
    }

    public final Map f() {
        Object obj = this.f9292a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void g(int i4, int i10) {
        Object obj = this.f9292a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrC = c();
        Object[] objArrD = d();
        int size = size();
        int i11 = size - 1;
        if (i4 >= i11) {
            objArrC[i4] = null;
            objArrD[i4] = null;
            iArrA[i4] = 0;
            return;
        }
        int i12 = i4 + 1;
        Object obj2 = objArrC[i11];
        objArrC[i4] = obj2;
        objArrD[i4] = objArrD[i11];
        objArrC[i11] = null;
        objArrD[i11] = null;
        iArrA[i4] = iArrA[i11];
        iArrA[i11] = 0;
        int iP = tt.p(obj2) & i10;
        int iO = hf1.o(iP, obj);
        if (iO == size) {
            hf1.t(iP, obj, i12);
            return;
        }
        while (true) {
            int i13 = iO - 1;
            int i14 = iArrA[i13];
            int i15 = i14 & i10;
            if (i15 == size) {
                iArrA[i13] = (i14 & (~i10)) | (i10 & i12);
                return;
            }
            iO = i15;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.get(obj);
        }
        int iJ = j(obj);
        if (iJ == -1) {
            return null;
        }
        return d()[iJ];
    }

    public final int h() {
        return (1 << (this.f9296e & 31)) - 1;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return new h61(this, 0).hashCode();
    }

    public final int i(int i4, int i10, int i11, int i12) {
        int i13 = i10 - 1;
        Object objC = hf1.c(i10);
        if (i12 != 0) {
            hf1.t(i11 & i13, objC, i12 + 1);
        }
        Object obj = this.f9292a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i14 = 0; i14 <= i4; i14++) {
            int iO = hf1.o(i14, obj);
            while (iO != 0) {
                int i15 = iO - 1;
                int i16 = iArrA[i15];
                int i17 = ((~i4) & i16) | i14;
                int i18 = i17 & i13;
                int iO2 = hf1.o(i18, objC);
                hf1.t(i18, objC, iO);
                iArrA[i15] = ((~i13) & i17) | (iO2 & i13);
                iO = i16 & i4;
            }
        }
        this.f9292a = objC;
        this.f9296e = ((32 - Integer.numberOfLeadingZeros(i13)) & 31) | (this.f9296e & (-32));
        return i13;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(Object obj) {
        if (e()) {
            return -1;
        }
        int iP = tt.p(obj);
        int iH = h();
        Object obj2 = this.f9292a;
        Objects.requireNonNull(obj2);
        int iO = hf1.o(iP & iH, obj2);
        if (iO != 0) {
            int i4 = ~iH;
            int i10 = iP & i4;
            do {
                int i11 = iO - 1;
                int i12 = a()[i11];
                if ((i12 & i4) == i10 && Objects.equals(obj, c()[i11])) {
                    return i11;
                }
                iO = i12 & iH;
            } while (iO != 0);
        }
        return -1;
    }

    public final Object k(Object obj) {
        if (!e()) {
            int iH = h();
            Object obj2 = this.f9292a;
            Objects.requireNonNull(obj2);
            int iV = hf1.v(obj, null, iH, obj2, a(), c(), null);
            if (iV != -1) {
                Object obj3 = d()[iV];
                g(iV, iH);
                this.f9297f--;
                this.f9296e += 32;
                return obj3;
            }
        }
        return C;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new h61(this, 1);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i4;
        int i10 = 32;
        if (e()) {
            iz.P("Arrays already allocated", e());
            int i11 = this.f9296e;
            int iMax = Math.max(i11 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f9292a = hf1.c(iMax2);
            this.f9296e = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f9296e & (-32));
            this.f9293b = new int[i11];
            this.f9294c = new Object[i11];
            this.f9295d = new Object[i11];
        }
        Map mapF = f();
        if (mapF != null) {
            return mapF.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrC = c();
        Object[] objArrD = d();
        int i12 = this.f9297f;
        int i13 = i12 + 1;
        int iP = tt.p(obj);
        int iH = h();
        int i14 = iP & iH;
        Object obj3 = this.f9292a;
        Objects.requireNonNull(obj3);
        int iO = hf1.o(i14, obj3);
        if (iO == 0) {
            if (i13 > iH) {
                iH = i(iH, (iH + 1) * (iH < 32 ? 4 : 2), iP, i12);
            } else {
                Object obj4 = this.f9292a;
                Objects.requireNonNull(obj4);
                hf1.t(i14, obj4, i13);
            }
            i4 = 1;
        } else {
            int i15 = ~iH;
            int i16 = iP & i15;
            int i17 = 0;
            while (true) {
                int i18 = iO - 1;
                int i19 = iArrA[i18];
                i4 = 1;
                int i20 = i19 & i15;
                int i21 = i10;
                if (i20 == i16 && Objects.equals(obj, objArrC[i18])) {
                    Object obj5 = objArrD[i18];
                    objArrD[i18] = obj2;
                    return obj5;
                }
                int i22 = i19 & iH;
                int i23 = i17 + 1;
                if (i22 == 0) {
                    if (i23 < 9) {
                        if (i13 <= iH) {
                            iArrA[i18] = (i13 & iH) | i20;
                            break;
                        }
                        iH = i(iH, (iH < i21 ? 4 : 2) * (iH + 1), iP, i12);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h() + 1, 1.0f);
                    int i24 = isEmpty() ? -1 : 0;
                    while (i24 >= 0) {
                        linkedHashMap.put(c()[i24], d()[i24]);
                        int i25 = i24 + 1;
                        i24 = i25 < this.f9297f ? i25 : -1;
                    }
                    this.f9292a = linkedHashMap;
                    this.f9293b = null;
                    this.f9294c = null;
                    this.f9295d = null;
                    this.f9296e += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                iO = i22;
                i17 = i23;
                i10 = i21;
            }
        }
        int length = a().length;
        if (i13 > length) {
            int i26 = i4;
            int iMin = Math.min(1073741823, (Math.max(i26, length >>> 1) + length) | i26);
            if (iMin != length) {
                this.f9293b = Arrays.copyOf(a(), iMin);
                this.f9294c = Arrays.copyOf(c(), iMin);
                this.f9295d = Arrays.copyOf(d(), iMin);
            }
        }
        a()[i12] = (~iH) & iP;
        c()[i12] = obj;
        d()[i12] = obj2;
        this.f9297f = i13;
        this.f9296e += 32;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Map mapF = f();
        if (mapF != null) {
            return mapF.remove(obj);
        }
        Object objK = k(obj);
        if (objK == C) {
            return null;
        }
        return objK;
    }

    @Override // java.util.Map
    public final int size() {
        Map mapF = f();
        return mapF != null ? mapF.size() : this.f9297f;
    }

    public final String toString() {
        return yv0.u(this);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new b61(1, this);
    }
}
