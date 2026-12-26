package la;

import cf.th;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.play_billing.f0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kb.a2;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Map, Serializable {
    public static final x C = new x(0, null, new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient u f26594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient v f26595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient w f26596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f26597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f26598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f26599f;

    public x(int i4, Object obj, Object[] objArr) {
        this.f26597d = obj;
        this.f26598e = objArr;
        this.f26599f = i4;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public static x a(int i4, Object[] objArr, j0 j0Var) {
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
        h hVar;
        boolean z11;
        int i12 = i4;
        Object[] objArrCopyOf = objArr;
        if (i12 == 0) {
            return C;
        }
        h hVar2 = null;
        ?? r11 = 0;
        h hVar3 = null;
        h hVar4 = null;
        boolean z12 = false;
        int i13 = 1;
        if (i12 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new x(1, null, objArrCopyOf);
        }
        th.n(i12, objArrCopyOf.length >> 1);
        int i14 = i.i(i12);
        char c12 = 2;
        if (i12 != 1) {
            int i15 = i14 - 1;
            if (i14 <= 128) {
                byte[] bArr = new byte[i14];
                Arrays.fill(bArr, (byte) -1);
                int i16 = 0;
                int i17 = 0;
                while (i16 < i12) {
                    int i18 = i16 * 2;
                    int i19 = i17 * 2;
                    Object obj = objArrCopyOf[i18];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i18 ^ i13];
                    Objects.requireNonNull(obj2);
                    int iM = a2.m(obj.hashCode());
                    while (true) {
                        int i20 = iM & i15;
                        z8 = z12;
                        i11 = i13;
                        int i21 = bArr[i20] & 255;
                        if (i21 == 255) {
                            bArr[i20] = (byte) i19;
                            if (i17 < i16) {
                                objArrCopyOf[i19] = obj;
                                objArrCopyOf[i19 ^ 1] = obj2;
                            }
                            i17++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i21 == true ? 1 : 0])) {
                            int i22 = ~i21;
                            Object obj3 = objArrCopyOf[i22 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            hVar3 = new h(obj, obj2, obj3);
                            objArrCopyOf[i22 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iM = i20 + 1;
                        z12 = z8;
                        i13 = i11;
                    }
                    i16++;
                    z12 = z8;
                    i13 = i11;
                }
                z2 = z12;
                i10 = i13;
                if (i17 == i12) {
                    r11 = bArr;
                    z11 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z2 ? 1 : 0] = bArr;
                    sArr[i10] = Integer.valueOf(i17);
                    sArr[2] = hVar3;
                    r11 = sArr;
                    z11 = z2;
                }
            } else {
                z2 = false;
                i10 = 1;
                if (i14 <= 32768) {
                    sArr = new short[i14];
                    Arrays.fill(sArr, (short) -1);
                    int i23 = 0;
                    for (int i24 = 0; i24 < i12; i24++) {
                        int i25 = i24 * 2;
                        int i26 = i23 * 2;
                        Object obj4 = objArrCopyOf[i25];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i25 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM2 = a2.m(obj4.hashCode());
                        while (true) {
                            int i27 = iM2 & i15;
                            int i28 = sArr[i27] & 65535;
                            if (i28 == 65535) {
                                sArr[i27] = (short) i26;
                                if (i23 < i24) {
                                    objArrCopyOf[i26] = obj4;
                                    objArrCopyOf[i26 ^ 1] = obj5;
                                }
                                i23++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i28 == true ? 1 : 0])) {
                                int i29 = ~i28;
                                Object obj6 = objArrCopyOf[i29 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                hVar4 = new h(obj4, obj5, obj6);
                                objArrCopyOf[i29 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iM2 = i27 + 1;
                        }
                    }
                    if (i23 == i12) {
                        r11 = sArr;
                        z11 = z2;
                    } else {
                        r11 = new Object[]{sArr, Integer.valueOf(i23), hVar4};
                        z11 = z2;
                    }
                } else {
                    int[] iArr = new int[i14];
                    Arrays.fill(iArr, -1);
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < i12) {
                        int i32 = i30 * 2;
                        int i33 = i31 * 2;
                        Object obj7 = objArrCopyOf[i32];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i32 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iM3 = a2.m(obj7.hashCode());
                        while (true) {
                            int i34 = iM3 & i15;
                            int i35 = iArr[i34];
                            if (i35 == -1) {
                                iArr[i34] = i33;
                                if (i31 < i30) {
                                    objArrCopyOf[i33] = obj7;
                                    objArrCopyOf[i33 ^ 1] = obj8;
                                }
                                i31++;
                                c11 = c12;
                                break;
                            }
                            c11 = c12;
                            if (obj7.equals(objArrCopyOf[i35])) {
                                int i36 = i35 ^ 1;
                                Object obj9 = objArrCopyOf[i36];
                                Objects.requireNonNull(obj9);
                                hVar2 = new h(obj7, obj8, obj9);
                                objArrCopyOf[i36] = obj8;
                                break;
                            }
                            iM3 = i34 + 1;
                            c12 = c11;
                        }
                        i30++;
                        c12 = c11;
                    }
                    c10 = c12;
                    if (i31 == i12) {
                        r7 = iArr;
                        r16 = z2;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i31);
                        objArr3[c10] = hVar2;
                        r7 = objArr3;
                        r16 = z2;
                    }
                }
            }
            z10 = r7 instanceof Object[];
            r10 = r7;
            if (z10) {
                objArr2 = (Object[]) r7;
                hVar = (h) objArr2[c10];
                if (j0Var != null) {
                    throw hVar.a();
                }
                j0Var.f6015d = hVar;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i10]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                r10 = obj10;
                i12 = iIntValue;
            }
            return new x(i12, r10, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z11 = false;
        i10 = 1;
        c10 = 2;
        r7 = r11;
        r16 = z11;
        z10 = r7 instanceof Object[];
        r10 = r7;
        if (z10) {
            objArr2 = (Object[]) r7;
            hVar = (h) objArr2[c10];
            if (j0Var != null) {
                throw hVar.a();
            }
            j0Var.f6015d = hVar;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i10]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 * 2);
            r10 = obj11;
            i12 = iIntValue2;
        }
        return new x(i12, r10, objArrCopyOf);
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
        w wVar = this.f26596c;
        if (wVar == null) {
            wVar = new w(this.f26598e, 1, this.f26599f);
            this.f26596c = wVar;
        }
        return wVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        u uVar = this.f26594a;
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(this, this.f26598e, this.f26599f);
        this.f26594a = uVar2;
        return uVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return ((i) entrySet()).equals(((Map) obj).entrySet());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.f26598e;
            if (this.f26599f == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f26597d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM = a2.m(obj.hashCode());
                    while (true) {
                        int i4 = iM & length;
                        int i10 = bArr[i4] & 255;
                        if (i10 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i10])) {
                            obj2 = objArr[i10 ^ 1];
                        } else {
                            iM = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM2 = a2.m(obj.hashCode());
                    while (true) {
                        int i11 = iM2 & length2;
                        int i12 = sArr[i11] & 65535;
                        if (i12 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                        } else {
                            iM2 = i11 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM3 = a2.m(obj.hashCode());
                    while (true) {
                        int i13 = iM3 & length3;
                        int i14 = iArr[i13];
                        if (i14 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i14])) {
                            obj2 = objArr[i14 ^ 1];
                        } else {
                            iM3 = i13 + 1;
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
        u uVar = this.f26594a;
        if (uVar == null) {
            uVar = new u(this, this.f26598e, this.f26599f);
            this.f26594a = uVar;
        }
        return e0.j(uVar);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        v vVar = this.f26595b;
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this, new w(this.f26598e, 0, this.f26599f));
        this.f26595b = vVar2;
        return vVar2;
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
        return this.f26599f;
    }

    public final String toString() {
        int i4 = this.f26599f;
        ea.z.d(i4, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i4) * 8, 1073741824L));
        sb2.append('{');
        f0 it = ((u) entrySet()).iterator();
        boolean z2 = true;
        while (true) {
            d dVar = (d) it;
            if (!dVar.hasNext()) {
                sb2.append('}');
                return sb2.toString();
            }
            Map.Entry entry = (Map.Entry) dVar.next();
            if (!z2) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z2 = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        w wVar = this.f26596c;
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(this.f26598e, 1, this.f26599f);
        this.f26596c = wVar2;
        return wVar2;
    }
}
