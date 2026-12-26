package com.google.android.gms.internal.play_billing;

import cf.rc;
import cf.th;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Map, Serializable {
    public static final e0 C = new e0(0, null, new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient b0 f17975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c0 f17976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient d0 f17977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f17978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f17979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f17980f;

    public e0(int i4, Object obj, Object[] objArr) {
        this.f17978d = obj;
        this.f17979e = objArr;
        this.f17980f = i4;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01be  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public static e0 a(int i4, Object[] objArr, com.google.android.gms.common.api.internal.j0 j0Var) {
        int iHighestOneBit;
        boolean z2;
        int i10;
        char c10;
        ?? r7;
        char c11;
        short[] sArr;
        boolean z8;
        int i11;
        ?? r16;
        boolean z10;
        ?? r10;
        Object[] objArr2;
        w wVar;
        boolean z11;
        int i12 = i4;
        Object[] objArrCopyOf = objArr;
        if (i12 == 0) {
            return C;
        }
        w wVar2 = null;
        ?? r11 = 0;
        w wVar3 = null;
        w wVar4 = null;
        boolean z12 = false;
        int i13 = 1;
        if (i12 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new e0(1, null, objArrCopyOf);
        }
        rc.w(i12, objArrCopyOf.length >> 1);
        char c12 = 2;
        int iMax = Math.max(i12, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i12 != 1) {
            int i14 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i15 = 0;
                int i16 = 0;
                while (i15 < i12) {
                    int i17 = i16 + i16;
                    int i18 = i15 + i15;
                    Object obj = objArrCopyOf[i18];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i18 ^ i13];
                    Objects.requireNonNull(obj2);
                    int iR = th.R(obj.hashCode());
                    while (true) {
                        int i19 = iR & i14;
                        z8 = z12;
                        i11 = i13;
                        int i20 = bArr[i19] & 255;
                        if (i20 == 255) {
                            bArr[i19] = (byte) i17;
                            if (i16 < i15) {
                                objArrCopyOf[i17] = obj;
                                objArrCopyOf[i17 ^ 1] = obj2;
                            }
                            i16++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i20 == true ? 1 : 0])) {
                            int i21 = ~i20;
                            Object obj3 = objArrCopyOf[i21 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            w wVar5 = new w(obj, obj2, obj3);
                            objArrCopyOf[i21 == true ? 1 : 0] = obj2;
                            wVar3 = wVar5;
                            break;
                        }
                        iR = i19 + 1;
                        z12 = z8;
                        i13 = i11;
                    }
                    i15++;
                    z12 = z8;
                    i13 = i11;
                }
                z2 = z12;
                i10 = i13;
                if (i16 == i12) {
                    c10 = 2;
                    r7 = bArr;
                    r16 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z2 ? 1 : 0] = bArr;
                    sArr[i10] = Integer.valueOf(i16);
                    sArr[2] = wVar3;
                    r11 = sArr;
                    z11 = z2;
                }
            } else {
                z2 = false;
                i10 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i22 = 0;
                    for (int i23 = 0; i23 < i12; i23++) {
                        int i24 = i22 + i22;
                        int i25 = i23 + i23;
                        Object obj4 = objArrCopyOf[i25];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i25 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iR2 = th.R(obj4.hashCode());
                        while (true) {
                            int i26 = iR2 & i14;
                            char c13 = (char) sArr[i26];
                            if (c13 == 65535) {
                                sArr[i26] = (short) i24;
                                if (i22 < i23) {
                                    objArrCopyOf[i24] = obj4;
                                    objArrCopyOf[i24 ^ 1] = obj5;
                                }
                                i22++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c13])) {
                                int i27 = c13 ^ 1;
                                Object obj6 = objArrCopyOf[i27 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                w wVar6 = new w(obj4, obj5, obj6);
                                objArrCopyOf[i27 == true ? 1 : 0] = obj5;
                                wVar4 = wVar6;
                                break;
                            }
                            iR2 = i26 + 1;
                        }
                    }
                    if (i22 == i12) {
                        r11 = sArr;
                        z11 = z2;
                    } else {
                        r11 = new Object[]{sArr, Integer.valueOf(i22), wVar4};
                        z11 = z2;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < i12) {
                        int i30 = i29 + i29;
                        int i31 = i28 + i28;
                        Object obj7 = objArrCopyOf[i31];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i31 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iR3 = th.R(obj7.hashCode());
                        while (true) {
                            int i32 = iR3 & i14;
                            int i33 = iArr[i32];
                            if (i33 == -1) {
                                iArr[i32] = i30;
                                if (i29 < i28) {
                                    objArrCopyOf[i30] = obj7;
                                    objArrCopyOf[i30 ^ 1] = obj8;
                                }
                                i29++;
                                c11 = c12;
                                break;
                            }
                            c11 = c12;
                            if (obj7.equals(objArrCopyOf[i33])) {
                                int i34 = i33 ^ 1;
                                Object obj9 = objArrCopyOf[i34];
                                Objects.requireNonNull(obj9);
                                w wVar7 = new w(obj7, obj8, obj9);
                                objArrCopyOf[i34] = obj8;
                                wVar2 = wVar7;
                                break;
                            }
                            iR3 = i32 + 1;
                            c12 = c11;
                        }
                        i28++;
                        c12 = c11;
                    }
                    c10 = c12;
                    if (i29 == i12) {
                        r7 = iArr;
                        r16 = z2;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i29);
                        objArr3[c10] = wVar2;
                        r7 = objArr3;
                        r16 = z2;
                    }
                }
            }
            z10 = r7 instanceof Object[];
            r10 = r7;
            if (z10) {
                objArr2 = (Object[]) r7;
                wVar = (w) objArr2[c10];
                if (j0Var != null) {
                    throw wVar.a();
                }
                j0Var.f6015d = wVar;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i10]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r10 = obj10;
                i12 = iIntValue;
            }
            return new e0(i12, r10, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z11 = false;
        i12 = 1;
        i10 = 1;
        c10 = 2;
        r7 = r11;
        r16 = z11;
        z10 = r7 instanceof Object[];
        r10 = r7;
        if (z10) {
            objArr2 = (Object[]) r7;
            wVar = (w) objArr2[c10];
            if (j0Var != null) {
                throw wVar.a();
            }
            j0Var.f6015d = wVar;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i10]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r10 = obj11;
            i12 = iIntValue2;
        }
        return new e0(i12, r10, objArrCopyOf);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        d0 d0Var = this.f17977c;
        if (d0Var == null) {
            d0Var = new d0(this.f17979e, 1, this.f17980f);
            this.f17977c = d0Var;
        }
        return d0Var.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        b0 b0Var = this.f17975a;
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0(this, this.f17979e, this.f17980f);
        this.f17975a = b0Var2;
        return b0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i4 = this.f17980f;
            Object[] objArr = this.f17979e;
            if (i4 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f17978d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iR = th.R(obj.hashCode());
                    while (true) {
                        int i10 = iR & length;
                        int i11 = bArr[i10] & 255;
                        if (i11 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i11])) {
                            obj2 = objArr[i11 ^ 1];
                        } else {
                            iR = i10 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iR2 = th.R(obj.hashCode());
                    while (true) {
                        int i12 = iR2 & length2;
                        char c10 = (char) sArr[i12];
                        if (c10 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c10])) {
                            obj2 = objArr[c10 ^ 1];
                        } else {
                            iR2 = i12 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iR3 = th.R(obj.hashCode());
                    while (true) {
                        int i13 = iR3 & length3;
                        int i14 = iArr[i13];
                        if (i14 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i14])) {
                            obj2 = objArr[i14 ^ 1];
                        } else {
                            iR3 = i13 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        b0 b0Var = this.f17975a;
        if (b0Var == null) {
            b0Var = new b0(this, this.f17979e, this.f17980f);
            this.f17975a = b0Var;
        }
        Iterator it = b0Var.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c0 c0Var = this.f17976b;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this, new d0(this.f17979e, 0, this.f17980f));
        this.f17976b = c0Var2;
        return c0Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f17980f;
    }

    public final String toString() {
        int i4 = this.f17980f;
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i4) * 8, 1073741824L));
        sb2.append('{');
        boolean z2 = true;
        for (Map.Entry entry : (b0) entrySet()) {
            if (!z2) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z2 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        d0 d0Var = this.f17977c;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0Var2 = new d0(this.f17979e, 1, this.f17980f);
        this.f17977c = d0Var2;
        return d0Var2;
    }
}
