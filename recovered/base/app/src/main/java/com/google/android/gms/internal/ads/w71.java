package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w71 implements Map, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w71 f14129d = new w71(0, null, new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Object f14130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient Object[] f14131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f14132c;

    public w71(int i4, Object obj, Object[] objArr) {
        this.f14130a = obj;
        this.f14131b = objArr;
        this.f14132c = i4;
    }

    public static w71 a(Map map) {
        if ((map instanceof w71) && !(map instanceof SortedMap)) {
            return (w71) map;
        }
        Set setEntrySet = map.entrySet();
        ob obVar = new ob(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        obVar.k(setEntrySet);
        return obVar.p(true);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static w71 d(int i4, Object[] objArr, ob obVar) {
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
        w61 w61Var;
        boolean z11;
        int i12 = i4;
        Object[] objArrCopyOf = objArr;
        if (i12 == 0) {
            return f14129d;
        }
        w61 w61Var2 = null;
        ?? r11 = 0;
        w61 w61Var3 = null;
        w61 w61Var4 = null;
        boolean z12 = false;
        int i13 = 1;
        if (i12 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new w71(1, null, objArrCopyOf);
        }
        iz.W(i12, objArrCopyOf.length >> 1);
        int iJ = b71.j(i12);
        char c12 = 2;
        if (i12 != 1) {
            int i14 = iJ - 1;
            if (iJ <= 128) {
                byte[] bArr = new byte[iJ];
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
                    int iA = tt.a(obj.hashCode());
                    while (true) {
                        int i19 = iA & i14;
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
                            w61 w61Var5 = new w61(obj, obj2, obj3);
                            objArrCopyOf[i21 == true ? 1 : 0] = obj2;
                            w61Var3 = w61Var5;
                            break;
                        }
                        iA = i19 + 1;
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
                    r11 = bArr;
                    z11 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z2 ? 1 : 0] = bArr;
                    sArr[i10] = Integer.valueOf(i16);
                    sArr[2] = w61Var3;
                    r11 = sArr;
                    z11 = z2;
                }
            } else {
                z2 = false;
                i10 = 1;
                if (iJ <= 32768) {
                    sArr = new short[iJ];
                    Arrays.fill(sArr, (short) -1);
                    int i22 = 0;
                    for (int i23 = 0; i23 < i12; i23++) {
                        int i24 = i22 + i22;
                        int i25 = i23 + i23;
                        Object obj4 = objArrCopyOf[i25];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i25 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iA2 = tt.a(obj4.hashCode());
                        while (true) {
                            int i26 = iA2 & i14;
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
                                w61 w61Var6 = new w61(obj4, obj5, obj6);
                                objArrCopyOf[i27 == true ? 1 : 0] = obj5;
                                w61Var4 = w61Var6;
                                break;
                            }
                            iA2 = i26 + 1;
                        }
                    }
                    if (i22 == i12) {
                        r11 = sArr;
                        z11 = z2;
                    } else {
                        r11 = new Object[]{sArr, Integer.valueOf(i22), w61Var4};
                        z11 = z2;
                    }
                } else {
                    int[] iArr = new int[iJ];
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
                        int iA3 = tt.a(obj7.hashCode());
                        while (true) {
                            int i32 = iA3 & i14;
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
                                w61 w61Var7 = new w61(obj7, obj8, obj9);
                                objArrCopyOf[i34] = obj8;
                                w61Var2 = w61Var7;
                                break;
                            }
                            iA3 = i32 + 1;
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
                        objArr3[c10] = w61Var2;
                        r7 = objArr3;
                        r16 = z2;
                    }
                }
            }
            z10 = r7 instanceof Object[];
            r10 = r7;
            if (z10) {
                objArr2 = (Object[]) r7;
                w61Var = (w61) objArr2[c10];
                if (obVar != null) {
                    throw w61Var.a();
                }
                obVar.f11264c = w61Var;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i10]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r10 = obj10;
                i12 = iIntValue;
            }
            return new w71(i12, r10, objArrCopyOf);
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
            w61Var = (w61) objArr2[c10];
            if (obVar != null) {
                throw w61Var.a();
            }
            obVar.f11264c = w61Var;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i10]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r10 = obj11;
            i12 = iIntValue2;
        }
        return new w71(i12, r10, objArrCopyOf);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final t71 entrySet() {
        return new t71(this, this.f14131b, this.f14132c);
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
        return new v71(this.f14131b, 1, this.f14132c).contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return yv0.j(obj, this);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i4 = this.f14132c;
            Object[] objArr = this.f14131b;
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
                Object obj4 = this.f14130a;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iA = tt.a(obj.hashCode());
                    while (true) {
                        int i10 = iA & length;
                        int i11 = bArr[i10] & 255;
                        if (i11 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i11])) {
                            obj2 = objArr[i11 ^ 1];
                        } else {
                            iA = i10 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iA2 = tt.a(obj.hashCode());
                    while (true) {
                        int i12 = iA2 & length2;
                        char c10 = (char) sArr[i12];
                        if (c10 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c10])) {
                            obj2 = objArr[c10 ^ 1];
                        } else {
                            iA2 = i12 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iA3 = tt.a(obj.hashCode());
                    while (true) {
                        int i13 = iA3 & length3;
                        int i14 = iArr[i13];
                        if (i14 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i14])) {
                            obj2 = objArr[i14 ^ 1];
                        } else {
                            iA3 = i13 + 1;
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
        return bp1.E(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new u71(this, new v71(this.f14131b, 0, this.f14132c));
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
        return this.f14132c;
    }

    public final String toString() {
        return yv0.u(this);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new v71(this.f14131b, 1, this.f14132c);
    }
}
