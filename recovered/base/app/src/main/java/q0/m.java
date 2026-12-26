package q0;

import cf.a5;
import cf.l3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f30152e = new m(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0.b f30155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f30156d;

    public m(int i4, int i10, Object[] objArr, s0.b bVar) {
        this.f30153a = i4;
        this.f30154b = i10;
        this.f30155c = bVar;
        this.f30156d = objArr;
    }

    public static m j(int i4, Object obj, Object obj2, int i10, Object obj3, Object obj4, int i11, s0.b bVar) {
        if (i11 > 30) {
            return new m(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iP = a5.p(i4, i11);
        int iP2 = a5.p(i10, i11);
        if (iP != iP2) {
            return new m((1 << iP) | (1 << iP2), 0, iP < iP2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new m(0, 1 << iP, new Object[]{j(i4, obj, obj2, i10, obj3, obj4, i11 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i4, int i10, int i11, Object obj, Object obj2, int i12, s0.b bVar) {
        Object obj3 = this.f30156d[i4];
        m mVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i4), i11, obj, obj2, i12 + 5, bVar);
        int iT = t(i10);
        int i13 = iT + 1;
        Object[] objArr = this.f30156d;
        Object[] objArr2 = new Object[objArr.length - 1];
        wf.l.A(0, i4, 6, objArr, objArr2);
        wf.l.y(i4, i4 + 2, i13, objArr, objArr2);
        objArr2[iT - 1] = mVarJ;
        wf.l.y(iT, i13, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f30154b == 0) {
            return this.f30156d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f30153a);
        int length = this.f30156d.length;
        for (int i4 = iBitCount * 2; i4 < length; i4++) {
            iBitCount += s(i4).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        pg.e eVarI = l3.I(l3.L(0, this.f30156d.length), 2);
        int i4 = eVarI.f29947a;
        int i10 = eVarI.f29948b;
        int i11 = eVarI.f29949c;
        if ((i11 > 0 && i4 <= i10) || (i11 < 0 && i10 <= i4)) {
            while (!kotlin.jvm.internal.m.a(obj, this.f30156d[i4])) {
                if (i4 != i10) {
                    i4 += i11;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i4, Object obj, int i10) {
        int iP = 1 << a5.p(i4, i10);
        if (h(iP)) {
            return kotlin.jvm.internal.m.a(obj, this.f30156d[f(iP)]);
        }
        if (!i(iP)) {
            return false;
        }
        m mVarS = s(t(iP));
        return i10 == 30 ? mVarS.c(obj) : mVarS.d(i4, obj, i10 + 5);
    }

    public final boolean e(m mVar) {
        if (this == mVar) {
            return true;
        }
        if (this.f30154b == mVar.f30154b && this.f30153a == mVar.f30153a) {
            int length = this.f30156d.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (this.f30156d[i4] == mVar.f30156d[i4]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i4) {
        return Integer.bitCount((i4 - 1) & this.f30153a) * 2;
    }

    public final Object g(int i4, Object obj, int i10) {
        int iP = 1 << a5.p(i4, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (kotlin.jvm.internal.m.a(obj, this.f30156d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iP)) {
            return null;
        }
        m mVarS = s(t(iP));
        if (i10 != 30) {
            return mVarS.g(i4, obj, i10 + 5);
        }
        pg.e eVarI = l3.I(l3.L(0, mVarS.f30156d.length), 2);
        int i11 = eVarI.f29947a;
        int i12 = eVarI.f29948b;
        int i13 = eVarI.f29949c;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return null;
        }
        while (!kotlin.jvm.internal.m.a(obj, mVarS.f30156d[i11])) {
            if (i11 == i12) {
                return null;
            }
            i11 += i13;
        }
        return mVarS.x(i11);
    }

    public final boolean h(int i4) {
        return (i4 & this.f30153a) != 0;
    }

    public final boolean i(int i4) {
        return (i4 & this.f30154b) != 0;
    }

    public final m k(int i4, e eVar) {
        eVar.c(eVar.f30141f - 1);
        eVar.f30139d = x(i4);
        Object[] objArr = this.f30156d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f30155c != eVar.f30137b) {
            return new m(0, 0, a5.d(objArr, i4), eVar.f30137b);
        }
        this.f30156d = a5.d(objArr, i4);
        return this;
    }

    public final m l(int i4, Object obj, Object obj2, int i10, e eVar) {
        e eVar2;
        m mVarL;
        int iP = 1 << a5.p(i4, i10);
        boolean zH = h(iP);
        s0.b bVar = this.f30155c;
        if (zH) {
            int iF = f(iP);
            if (!kotlin.jvm.internal.m.a(obj, this.f30156d[iF])) {
                eVar.c(eVar.f30141f + 1);
                s0.b bVar2 = eVar.f30137b;
                if (bVar != bVar2) {
                    return new m(this.f30153a ^ iP, this.f30154b | iP, a(iF, iP, i4, obj, obj2, i10, bVar2), bVar2);
                }
                this.f30156d = a(iF, iP, i4, obj, obj2, i10, bVar2);
                this.f30153a ^= iP;
                this.f30154b |= iP;
                return this;
            }
            eVar.f30139d = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == eVar.f30137b) {
                this.f30156d[iF + 1] = obj2;
                return this;
            }
            eVar.f30140e++;
            Object[] objArr = this.f30156d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new m(this.f30153a, this.f30154b, objArrCopyOf, eVar.f30137b);
        }
        if (!i(iP)) {
            eVar.c(eVar.f30141f + 1);
            s0.b bVar3 = eVar.f30137b;
            int iF2 = f(iP);
            if (bVar != bVar3) {
                return new m(this.f30153a | iP, this.f30154b, a5.c(this.f30156d, iF2, obj, obj2), bVar3);
            }
            this.f30156d = a5.c(this.f30156d, iF2, obj, obj2);
            this.f30153a |= iP;
            return this;
        }
        int iT = t(iP);
        m mVarS = s(iT);
        if (i10 == 30) {
            pg.e eVarI = l3.I(l3.L(0, mVarS.f30156d.length), 2);
            int i11 = eVarI.f29947a;
            int i12 = eVarI.f29948b;
            int i13 = eVarI.f29949c;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!kotlin.jvm.internal.m.a(obj, mVarS.f30156d[i11])) {
                        if (i11 == i12) {
                            eVar.c(eVar.f30141f + 1);
                            mVarL = new m(0, 0, a5.c(mVarS.f30156d, 0, obj, obj2), eVar.f30137b);
                            break;
                        }
                        i11 += i13;
                    } else {
                        eVar.f30139d = mVarS.x(i11);
                        if (mVarS.f30155c != eVar.f30137b) {
                            eVar.f30140e++;
                            Object[] objArr2 = mVarS.f30156d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            kotlin.jvm.internal.m.e(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i11 + 1] = obj2;
                            mVarL = new m(0, 0, objArrCopyOf2, eVar.f30137b);
                            break;
                        }
                        mVarS.f30156d[i11 + 1] = obj2;
                        mVarL = mVarS;
                        break;
                    }
                }
            } else {
                eVar.c(eVar.f30141f + 1);
                mVarL = new m(0, 0, a5.c(mVarS.f30156d, 0, obj, obj2), eVar.f30137b);
                break;
            }
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            mVarL = mVarS.l(i4, obj, obj2, i10 + 5, eVar2);
        }
        return mVarS == mVarL ? this : r(iT, mVarL, eVar2.f30137b);
    }

    public final m m(m mVar, int i4, s0.a aVar, e eVar) {
        m mVar2;
        Object[] objArr;
        m mVarJ;
        if (this == mVar) {
            aVar.f31789a += b();
            return this;
        }
        int i10 = 0;
        if (i4 > 30) {
            s0.b bVar = eVar.f30137b;
            int i11 = mVar.f30154b;
            Object[] objArr2 = this.f30156d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + mVar.f30156d.length);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f30156d.length;
            pg.e eVarI = l3.I(l3.L(0, mVar.f30156d.length), 2);
            int i12 = eVarI.f29947a;
            int i13 = eVarI.f29948b;
            int i14 = eVarI.f29949c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (c(mVar.f30156d[i12])) {
                        aVar.f31789a++;
                    } else {
                        Object[] objArr3 = mVar.f30156d;
                        objArrCopyOf[length] = objArr3[i12];
                        objArrCopyOf[length + 1] = objArr3[i12 + 1];
                        length += 2;
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12 += i14;
                }
            }
            if (length != this.f30156d.length) {
                if (length == mVar.f30156d.length) {
                    return mVar;
                }
                if (length == objArrCopyOf.length) {
                    return new m(0, 0, objArrCopyOf, bVar);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                kotlin.jvm.internal.m.e(objArrCopyOf2, "copyOf(this, newSize)");
                return new m(0, 0, objArrCopyOf2, bVar);
            }
        } else {
            int i15 = this.f30154b | mVar.f30154b;
            int i16 = this.f30153a;
            int i17 = mVar.f30153a;
            int i18 = (i16 ^ i17) & (~i15);
            int i19 = i16 & i17;
            int i20 = i18;
            while (i19 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i19);
                if (kotlin.jvm.internal.m.a(this.f30156d[f(iLowestOneBit)], mVar.f30156d[mVar.f(iLowestOneBit)])) {
                    i20 |= iLowestOneBit;
                } else {
                    i15 |= iLowestOneBit;
                }
                i19 ^= iLowestOneBit;
            }
            if ((i15 & i20) != 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (kotlin.jvm.internal.m.a(this.f30155c, eVar.f30137b) && this.f30153a == i20 && this.f30154b == i15) {
                mVar2 = this;
            } else {
                mVar2 = new m(i20, i15, new Object[Integer.bitCount(i15) + (Integer.bitCount(i20) * 2)], null);
            }
            int i21 = i15;
            int i22 = 0;
            while (i21 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i21);
                Object[] objArr4 = mVar2.f30156d;
                int length2 = (objArr4.length - 1) - i22;
                if (i(iLowestOneBit2)) {
                    mVarJ = s(t(iLowestOneBit2));
                    if (mVar.i(iLowestOneBit2)) {
                        mVarJ = mVarJ.m(mVar.s(mVar.t(iLowestOneBit2)), i4 + 5, aVar, eVar);
                        objArr = objArr4;
                    } else if (mVar.h(iLowestOneBit2)) {
                        int iF = mVar.f(iLowestOneBit2);
                        Object obj = mVar.f30156d[iF];
                        Object objX = mVar.x(iF);
                        int i23 = eVar.f30141f;
                        objArr = objArr4;
                        mVarJ = mVarJ.l(obj != null ? obj.hashCode() : i10, obj, objX, i4 + 5, eVar);
                        if (eVar.f30141f == i23) {
                            aVar.f31789a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (mVar.i(iLowestOneBit2)) {
                        m mVarS = mVar.s(mVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.f30156d[iF2];
                            int i24 = i4 + 5;
                            if (mVarS.d(obj2 != null ? obj2.hashCode() : 0, obj2, i24)) {
                                aVar.f31789a++;
                                mVarJ = mVarS;
                            } else {
                                mVarJ = mVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i24, eVar);
                            }
                        } else {
                            mVarJ = mVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.f30156d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = mVar.f(iLowestOneBit2);
                        Object obj4 = mVar.f30156d[iF4];
                        mVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, mVar.x(iF4), i4 + 5, eVar.f30137b);
                    }
                }
                objArr[length2] = mVarJ;
                i22++;
                i21 ^= iLowestOneBit2;
                i10 = 0;
            }
            int i25 = 0;
            while (i20 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i20);
                int i26 = i25 * 2;
                if (mVar.h(iLowestOneBit3)) {
                    int iF5 = mVar.f(iLowestOneBit3);
                    Object[] objArr5 = mVar2.f30156d;
                    objArr5[i26] = mVar.f30156d[iF5];
                    objArr5[i26 + 1] = mVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        aVar.f31789a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = mVar2.f30156d;
                    objArr6[i26] = this.f30156d[iF6];
                    objArr6[i26 + 1] = x(iF6);
                }
                i25++;
                i20 ^= iLowestOneBit3;
            }
            if (!e(mVar2)) {
                return mVar.e(mVar2) ? mVar : mVar2;
            }
        }
        return this;
    }

    public final m n(int i4, Object obj, int i10, e eVar) {
        m mVarN;
        int iP = 1 << a5.p(i4, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (kotlin.jvm.internal.m.a(obj, this.f30156d[iF])) {
                return p(iF, iP, eVar);
            }
        } else if (i(iP)) {
            int iT = t(iP);
            m mVarS = s(iT);
            if (i10 == 30) {
                pg.e eVarI = l3.I(l3.L(0, mVarS.f30156d.length), 2);
                int i11 = eVarI.f29947a;
                int i12 = eVarI.f29948b;
                int i13 = eVarI.f29949c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.m.a(obj, mVarS.f30156d[i11])) {
                            if (i11 == i12) {
                                mVarN = mVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            mVarN = mVarS.k(i11, eVar);
                            break;
                        }
                    }
                } else {
                    mVarN = mVarS;
                    break;
                }
            } else {
                mVarN = mVarS.n(i4, obj, i10 + 5, eVar);
            }
            return q(mVarS, mVarN, iT, iP, eVar.f30137b);
        }
        return this;
    }

    public final m o(int i4, Object obj, Object obj2, int i10, e eVar) {
        m mVar;
        m mVarO;
        int iP = 1 << a5.p(i4, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (kotlin.jvm.internal.m.a(obj, this.f30156d[iF]) && kotlin.jvm.internal.m.a(obj2, x(iF))) {
                return p(iF, iP, eVar);
            }
        } else if (i(iP)) {
            int iT = t(iP);
            m mVarS = s(iT);
            if (i10 == 30) {
                pg.e eVarI = l3.I(l3.L(0, mVarS.f30156d.length), 2);
                int i11 = eVarI.f29947a;
                int i12 = eVarI.f29948b;
                int i13 = eVarI.f29949c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.m.a(obj, mVarS.f30156d[i11]) || !kotlin.jvm.internal.m.a(obj2, mVarS.x(i11))) {
                            if (i11 == i12) {
                                mVarO = mVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            mVarO = mVarS.k(i11, eVar);
                            break;
                        }
                    }
                } else {
                    mVarO = mVarS;
                    break;
                }
                mVar = mVarS;
            } else {
                mVar = mVarS;
                mVarO = mVar.o(i4, obj, obj2, i10 + 5, eVar);
            }
            return q(mVar, mVarO, iT, iP, eVar.f30137b);
        }
        return this;
    }

    public final m p(int i4, int i10, e eVar) {
        eVar.c(eVar.f30141f - 1);
        eVar.f30139d = x(i4);
        Object[] objArr = this.f30156d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f30155c != eVar.f30137b) {
            return new m(i10 ^ this.f30153a, this.f30154b, a5.d(objArr, i4), eVar.f30137b);
        }
        this.f30156d = a5.d(objArr, i4);
        this.f30153a ^= i10;
        return this;
    }

    public final m q(m mVar, m mVar2, int i4, int i10, s0.b bVar) {
        s0.b bVar2 = this.f30155c;
        if (mVar2 != null) {
            return (bVar2 == bVar || mVar != mVar2) ? r(i4, mVar2, bVar) : this;
        }
        Object[] objArr = this.f30156d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new m(this.f30153a, i10 ^ this.f30154b, a5.e(objArr, i4), bVar);
        }
        this.f30156d = a5.e(objArr, i4);
        this.f30154b ^= i10;
        return this;
    }

    public final m r(int i4, m mVar, s0.b bVar) {
        Object[] objArr = this.f30156d;
        if (objArr.length == 1 && mVar.f30156d.length == 2 && mVar.f30154b == 0) {
            mVar.f30153a = this.f30154b;
            return mVar;
        }
        if (this.f30155c == bVar) {
            objArr[i4] = mVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i4] = mVar;
        return new m(this.f30153a, this.f30154b, objArrCopyOf, bVar);
    }

    public final m s(int i4) {
        Object obj = this.f30156d[i4];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (m) obj;
    }

    public final int t(int i4) {
        return (this.f30156d.length - 1) - Integer.bitCount((i4 - 1) & this.f30154b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e2, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e5, code lost:
    
        r14.f296c = w(r12, r4, (q0.m) r14.f296c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ef, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final a8.g u(java.lang.Object r12, int r13, int r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.m.u(java.lang.Object, int, int, java.lang.Object):a8.g");
    }

    public final m v(int i4, Object obj, int i10) {
        m mVarV;
        int iP = 1 << a5.p(i4, i10);
        if (h(iP)) {
            int iF = f(iP);
            if (kotlin.jvm.internal.m.a(obj, this.f30156d[iF])) {
                Object[] objArr = this.f30156d;
                if (objArr.length != 2) {
                    return new m(this.f30153a ^ iP, this.f30154b, a5.d(objArr, iF), null);
                }
                return null;
            }
            return this;
        }
        if (i(iP)) {
            int iT = t(iP);
            m mVarS = s(iT);
            if (i10 == 30) {
                pg.e eVarI = l3.I(l3.L(0, mVarS.f30156d.length), 2);
                int i11 = eVarI.f29947a;
                int i12 = eVarI.f29948b;
                int i13 = eVarI.f29949c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.m.a(obj, mVarS.f30156d[i11])) {
                            if (i11 == i12) {
                                mVarV = mVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            Object[] objArr2 = mVarS.f30156d;
                            if (objArr2.length != 2) {
                                mVarV = new m(0, 0, a5.d(objArr2, i11), null);
                                break;
                            }
                            mVarV = null;
                            break;
                        }
                    }
                } else {
                    mVarV = mVarS;
                    break;
                }
            } else {
                mVarV = mVarS.v(i4, obj, i10 + 5);
            }
            if (mVarV == null) {
                Object[] objArr3 = this.f30156d;
                if (objArr3.length != 1) {
                    return new m(this.f30153a, iP ^ this.f30154b, a5.e(objArr3, iT), null);
                }
                return null;
            }
            if (mVarS != mVarV) {
                return w(iT, iP, mVarV);
            }
        }
        return this;
    }

    public final m w(int i4, int i10, m mVar) {
        Object[] objArr = mVar.f30156d;
        if (objArr.length != 2 || mVar.f30154b != 0) {
            Object[] objArr2 = this.f30156d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i4] = mVar;
            return new m(this.f30153a, this.f30154b, objArrCopyOf, null);
        }
        if (this.f30156d.length == 1) {
            mVar.f30153a = this.f30154b;
            return mVar;
        }
        int iF = f(i10);
        Object[] objArr3 = this.f30156d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kotlin.jvm.internal.m.e(objArrCopyOf2, "copyOf(this, newSize)");
        wf.l.y(i4 + 2, i4 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        wf.l.y(iF + 2, iF, i4, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new m(this.f30153a ^ i10, i10 ^ this.f30154b, objArrCopyOf2, null);
    }

    public final Object x(int i4) {
        return this.f30156d[i4 + 1];
    }
}
