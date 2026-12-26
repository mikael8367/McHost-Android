package p0;

import af.x2;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.m;
import wf.l;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends wf.g implements Collection, lg.b {
    public Object[] C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f29554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f29555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f29556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s0.b f29558e = new s0.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f29559f;

    public f(c cVar, Object[] objArr, Object[] objArr2, int i4) {
        this.f29554a = cVar;
        this.f29555b = objArr;
        this.f29556c = objArr2;
        this.f29557d = i4;
        this.f29559f = objArr;
        this.C = objArr2;
        this.D = cVar.a();
    }

    public static void f(Object[] objArr, int i4, Iterator it) {
        while (i4 < 32 && it.hasNext()) {
            objArr[i4] = it.next();
            i4++;
        }
    }

    public final boolean A(kg.c cVar) {
        Object[] objArrT;
        int i4;
        kg.c cVar2 = cVar;
        int iG = G();
        Object[] objArrQ = null;
        oj.a aVar = new oj.a(objArrQ, 1);
        boolean z2 = false;
        if (this.f29559f != null) {
            a aVarL = l(0);
            int iY = 32;
            while (iY == 32 && aVarL.hasNext()) {
                iY = y(cVar2, (Object[]) aVarL.next(), 32, aVar);
            }
            if (iY == 32) {
                int iZ = z(cVar2, iG, aVar);
                if (iZ == 0) {
                    s(this.f29559f, this.D, this.f29557d);
                }
                if (iZ != iG) {
                }
            } else {
                int i10 = (aVarL.f29544a - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iX = iY;
                while (aVarL.hasNext()) {
                    iX = x(cVar2, (Object[]) aVarL.next(), 32, iX, aVar, arrayList2, arrayList);
                    cVar2 = cVar;
                }
                int iX2 = x(cVar, this.C, iG, iX, aVar, arrayList2, arrayList);
                Object obj = aVar.f28842b;
                m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iX2, 32, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrT = this.f29559f;
                    m.c(objArrT);
                } else {
                    objArrT = t(this.f29559f, i10, this.f29557d, arrayList.iterator());
                }
                int size = i10 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    throw new IllegalArgumentException("invalid size");
                }
                if (size == 0) {
                    this.f29557d = 0;
                } else {
                    int i11 = size - 1;
                    while (true) {
                        i4 = this.f29557d;
                        if ((i11 >> i4) != 0) {
                            break;
                        }
                        this.f29557d = i4 - 5;
                        Object[] objArr2 = objArrT[0];
                        m.d(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrT = objArr2;
                    }
                    objArrQ = q(objArrT, i11, i4);
                }
                this.f29559f = objArrQ;
                this.C = objArr;
                this.D = size + iX2;
            }
            z2 = true;
        } else if (z(cVar2, iG, aVar) != iG) {
            z2 = true;
        }
        if (z2) {
            ((AbstractList) this).modCount++;
        }
        return z2;
    }

    public final Object[] B(Object[] objArr, int i4, int i10, oj.a aVar) {
        int iK = x2.k(i10, i4);
        if (i4 == 0) {
            Object obj = objArr[iK];
            Object[] objArrM = m(objArr);
            l.y(iK, iK + 1, 32, objArr, objArrM);
            objArrM[31] = aVar.f28842b;
            aVar.f28842b = obj;
            return objArrM;
        }
        int iK2 = objArr[31] == null ? x2.k(D() - 1, i4) : 31;
        Object[] objArrM2 = m(objArr);
        int i11 = i4 - 5;
        int i12 = iK + 1;
        if (i12 <= iK2) {
            while (true) {
                Object obj2 = objArrM2[iK2];
                m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM2[iK2] = B((Object[]) obj2, i11, 0, aVar);
                if (iK2 == i12) {
                    break;
                }
                iK2--;
            }
        }
        Object obj3 = objArrM2[iK];
        m.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM2[iK] = B((Object[]) obj3, i11, i10, aVar);
        return objArrM2;
    }

    public final Object C(Object[] objArr, int i4, int i10, int i11) {
        int i12 = this.D - i4;
        if (i12 == 1) {
            Object obj = this.C[0];
            s(objArr, i4, i10);
            return obj;
        }
        Object[] objArr2 = this.C;
        Object obj2 = objArr2[i11];
        Object[] objArrM = m(objArr2);
        l.y(i11, i11 + 1, i12, objArr2, objArrM);
        objArrM[i12 - 1] = null;
        this.f29559f = objArr;
        this.C = objArrM;
        this.D = (i4 + i12) - 1;
        this.f29557d = i10;
        return obj2;
    }

    public final int D() {
        int i4 = this.D;
        if (i4 <= 32) {
            return 0;
        }
        return (i4 - 1) & (-32);
    }

    public final Object[] E(Object[] objArr, int i4, int i10, Object obj, oj.a aVar) {
        int iK = x2.k(i10, i4);
        Object[] objArrM = m(objArr);
        if (i4 != 0) {
            Object obj2 = objArrM[iK];
            m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM[iK] = E((Object[]) obj2, i4 - 5, i10, obj, aVar);
            return objArrM;
        }
        if (objArrM != objArr) {
            ((AbstractList) this).modCount++;
        }
        aVar.f28842b = objArrM[iK];
        objArrM[iK] = obj;
        return objArrM;
    }

    public final void F(Collection collection, int i4, Object[] objArr, int i10, Object[][] objArr2, int i11, Object[] objArr3) {
        Object[] objArrO;
        if (i11 < 1) {
            throw new IllegalArgumentException("requires at least one nullBuffer");
        }
        Object[] objArrM = m(objArr);
        objArr2[0] = objArrM;
        int i12 = i4 & 31;
        int size = ((collection.size() + i4) - 1) & 31;
        int i13 = (i10 - i12) + size;
        if (i13 < 32) {
            l.y(size + 1, i12, i10, objArrM, objArr3);
        } else {
            int i14 = i13 - 31;
            if (i11 == 1) {
                objArrO = objArrM;
            } else {
                objArrO = o();
                i11--;
                objArr2[i11] = objArrO;
            }
            int i15 = i10 - i14;
            l.y(0, i15, i10, objArrM, objArr3);
            l.y(size + 1, i12, i15, objArrM, objArrO);
            objArr3 = objArrO;
        }
        Iterator it = collection.iterator();
        f(objArrM, i12, it);
        for (int i16 = 1; i16 < i11; i16++) {
            Object[] objArrO2 = o();
            f(objArrO2, 0, it);
            objArr2[i16] = objArrO2;
        }
        f(objArr3, 0, it);
    }

    public final int G() {
        int i4 = this.D;
        return i4 <= 32 ? i4 : i4 - ((i4 - 1) & (-32));
    }

    @Override // wf.g
    public final int a() {
        return this.D;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        e0.c(i4, a());
        if (i4 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iD = D();
        if (i4 >= iD) {
            j(i4 - iD, obj, this.f29559f);
            return;
        }
        oj.a aVar = new oj.a((Object) null, 1);
        Object[] objArr = this.f29559f;
        m.c(objArr);
        j(0, aVar.f28842b, i(objArr, this.f29557d, i4, obj, aVar));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        Collection collection2;
        f fVar;
        Object[] objArrO;
        e0.c(i4, this.D);
        if (i4 == this.D) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i10 = (i4 >> 5) << 5;
        int size = ((collection.size() + (this.D - i10)) - 1) / 32;
        if (size == 0) {
            int i11 = i4 & 31;
            int size2 = ((collection.size() + i4) - 1) & 31;
            Object[] objArr = this.C;
            Object[] objArrM = m(objArr);
            l.y(size2 + 1, i11, G(), objArr, objArrM);
            f(objArrM, i11, collection.iterator());
            this.C = objArrM;
            this.D = collection.size() + this.D;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iG = G();
        int size3 = collection.size() + this.D;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i4 >= D()) {
            objArrO = o();
            collection2 = collection;
            F(collection2, i4, this.C, iG, objArr2, size, objArrO);
            fVar = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            fVar = this;
            if (size3 > iG) {
                int i12 = size3 - iG;
                Object[] objArrN = n(fVar.C, i12);
                fVar.h(collection2, i4, i12, objArr2, size, objArrN);
                objArr2 = objArr2;
                objArrO = objArrN;
            } else {
                Object[] objArr3 = fVar.C;
                objArrO = o();
                int i13 = iG - size3;
                l.y(0, i13, iG, objArr3, objArrO);
                int i14 = 32 - i13;
                Object[] objArrN2 = n(fVar.C, i14);
                int i15 = size - 1;
                objArr2[i15] = objArrN2;
                fVar.h(collection2, i4, i14, objArr2, i15, objArrN2);
                collection2 = collection2;
            }
        }
        fVar.f29559f = u(fVar.f29559f, i10, objArr2);
        fVar.C = objArrO;
        fVar.D = collection2.size() + fVar.D;
        return true;
    }

    @Override // wf.g
    public final Object d(int i4) {
        e0.b(i4, a());
        ((AbstractList) this).modCount++;
        int iD = D();
        if (i4 >= iD) {
            return C(this.f29559f, iD, this.f29557d, i4 - iD);
        }
        oj.a aVar = new oj.a(this.C[0], 1);
        Object[] objArr = this.f29559f;
        m.c(objArr);
        C(B(objArr, this.f29557d, i4, aVar), iD, this.f29557d, 0);
        return aVar.f28842b;
    }

    public final c e() {
        c eVar;
        Object[] objArr = this.f29559f;
        if (objArr == this.f29555b && this.C == this.f29556c) {
            eVar = this.f29554a;
        } else {
            this.f29558e = new s0.b();
            this.f29555b = objArr;
            Object[] objArr2 = this.C;
            this.f29556c = objArr2;
            if (objArr != null) {
                eVar = new e(objArr, objArr2, this.D, this.f29557d);
            } else if (objArr2.length == 0) {
                eVar = i.f29566b;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, this.D);
                m.e(objArrCopyOf, "copyOf(this, newSize)");
                eVar = new i(objArrCopyOf);
            }
        }
        this.f29554a = eVar;
        return eVar;
    }

    public final int g() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        e0.b(i4, a());
        if (D() <= i4) {
            objArr = this.C;
        } else {
            objArr = this.f29559f;
            m.c(objArr);
            for (int i10 = this.f29557d; i10 > 0; i10 -= 5) {
                Object obj = objArr[x2.k(i4, i10)];
                m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    public final void h(Collection collection, int i4, int i10, Object[][] objArr, int i11, Object[] objArr2) {
        if (this.f29559f == null) {
            throw new IllegalStateException("root is null");
        }
        int i12 = i4 >> 5;
        a aVarL = l(D() >> 5);
        int i13 = i11;
        Object[] objArrN = objArr2;
        while (aVarL.f29544a - 1 != i12) {
            Object[] objArr3 = (Object[]) aVarL.previous();
            l.y(0, 32 - i10, 32, objArr3, objArrN);
            objArrN = n(objArr3, i10);
            i13--;
            objArr[i13] = objArrN;
        }
        Object[] objArr4 = (Object[]) aVarL.previous();
        int iD = i11 - (((D() >> 5) - 1) - i12);
        if (iD < i11) {
            objArr2 = objArr[iD];
            m.c(objArr2);
        }
        F(collection, i4, objArr4, 32, objArr, iD, objArr2);
    }

    public final Object[] i(Object[] objArr, int i4, int i10, Object obj, oj.a aVar) {
        Object obj2;
        int iK = x2.k(i10, i4);
        if (i4 == 0) {
            aVar.f28842b = objArr[31];
            Object[] objArrM = m(objArr);
            l.y(iK + 1, iK, 31, objArr, objArrM);
            objArrM[iK] = obj;
            return objArrM;
        }
        Object[] objArrM2 = m(objArr);
        int i11 = i4 - 5;
        Object obj3 = objArrM2[iK];
        m.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM2[iK] = i((Object[]) obj3, i11, i10, obj, aVar);
        while (true) {
            iK++;
            if (iK >= 32 || (obj2 = objArrM2[iK]) == null) {
                break;
            }
            objArrM2[iK] = i((Object[]) obj2, i11, 0, aVar.f28842b, aVar);
        }
        return objArrM2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i4, Object obj, Object[] objArr) {
        int iG = G();
        Object[] objArrM = m(this.C);
        if (iG >= 32) {
            Object[] objArr2 = this.C;
            Object obj2 = objArr2[31];
            l.y(i4 + 1, i4, 31, objArr2, objArrM);
            objArrM[i4] = obj;
            v(objArr, objArrM, p(obj2));
            return;
        }
        l.y(i4 + 1, i4, iG, this.C, objArrM);
        objArrM[i4] = obj;
        this.f29559f = objArr;
        this.C = objArrM;
        this.D++;
    }

    public final boolean k(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f29558e;
    }

    public final a l(int i4) {
        Object[] objArr = this.f29559f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iD = D() >> 5;
        e0.c(i4, iD);
        int i10 = this.f29557d;
        return i10 == 0 ? new d(objArr, i4) : new j(objArr, i4, iD, i10 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        e0.c(i4, this.D);
        return new h(this, i4);
    }

    public final Object[] m(Object[] objArr) {
        if (objArr == null) {
            return o();
        }
        if (k(objArr)) {
            return objArr;
        }
        Object[] objArrO = o();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        l.A(0, length, 6, objArr, objArrO);
        return objArrO;
    }

    public final Object[] n(Object[] objArr, int i4) {
        if (k(objArr)) {
            l.y(i4, 0, 32 - i4, objArr, objArr);
            return objArr;
        }
        Object[] objArrO = o();
        l.y(i4, 0, 32 - i4, objArr, objArrO);
        return objArrO;
    }

    public final Object[] o() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f29558e;
        return objArr;
    }

    public final Object[] p(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f29558e;
        return objArr;
    }

    public final Object[] q(Object[] objArr, int i4, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("shift should be positive");
        }
        if (i10 == 0) {
            return objArr;
        }
        int iK = x2.k(i4, i10);
        Object obj = objArr[iK];
        m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objQ = q((Object[]) obj, i4, i10 - 5);
        if (iK < 31) {
            int i11 = iK + 1;
            if (objArr[i11] != null) {
                if (k(objArr)) {
                    Arrays.fill(objArr, i11, 32, (Object) null);
                }
                Object[] objArrO = o();
                l.y(0, 0, i11, objArr, objArrO);
                objArr = objArrO;
            }
        }
        if (objQ == objArr[iK]) {
            return objArr;
        }
        Object[] objArrM = m(objArr);
        objArrM[iK] = objQ;
        return objArrM;
    }

    public final Object[] r(Object[] objArr, int i4, int i10, oj.a aVar) {
        Object[] objArrR;
        int iK = x2.k(i10 - 1, i4);
        if (i4 == 5) {
            aVar.f28842b = objArr[iK];
            objArrR = null;
        } else {
            Object obj = objArr[iK];
            m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrR = r((Object[]) obj, i4 - 5, i10, aVar);
        }
        if (objArrR == null && iK == 0) {
            return null;
        }
        Object[] objArrM = m(objArr);
        objArrM[iK] = objArrR;
        return objArrM;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return A(new b(1, collection));
    }

    public final void s(Object[] objArr, int i4, int i10) {
        Object obj = null;
        if (i10 == 0) {
            this.f29559f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.C = objArr;
            this.D = i4;
            this.f29557d = i10;
            return;
        }
        oj.a aVar = new oj.a(obj, 1);
        m.c(objArr);
        Object[] objArrR = r(objArr, i10, i4, aVar);
        m.c(objArrR);
        Object obj2 = aVar.f28842b;
        m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.C = (Object[]) obj2;
        this.D = i4;
        if (objArrR[1] == null) {
            this.f29559f = (Object[]) objArrR[0];
            this.f29557d = i10 - 5;
        } else {
            this.f29559f = objArrR;
            this.f29557d = i10;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        e0.b(i4, a());
        if (D() > i4) {
            oj.a aVar = new oj.a((Object) null, 1);
            Object[] objArr = this.f29559f;
            m.c(objArr);
            this.f29559f = E(objArr, this.f29557d, i4, obj, aVar);
            return aVar.f28842b;
        }
        Object[] objArrM = m(this.C);
        if (objArrM != this.C) {
            ((AbstractList) this).modCount++;
        }
        int i10 = i4 & 31;
        Object obj2 = objArrM[i10];
        objArrM[i10] = obj;
        this.C = objArrM;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i4, int i10, Iterator it) {
        if (!it.hasNext()) {
            throw new IllegalArgumentException("invalid buffersIterator");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("negative shift");
        }
        if (i10 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrM = m(objArr);
        int iK = x2.k(i4, i10);
        int i11 = i10 - 5;
        objArrM[iK] = t((Object[]) objArrM[iK], i4, i11, it);
        while (true) {
            iK++;
            if (iK >= 32 || !it.hasNext()) {
                break;
            }
            objArrM[iK] = t((Object[]) objArrM[iK], 0, i11, it);
        }
        return objArrM;
    }

    public final Object[] u(Object[] objArr, int i4, Object[][] objArr2) {
        kotlin.jvm.internal.b bVarI = m.i(objArr2);
        int i10 = i4 >> 5;
        int i11 = this.f29557d;
        Object[] objArrT = i10 < (1 << i11) ? t(objArr, i4, i11, bVarI) : m(objArr);
        while (bVarI.hasNext()) {
            this.f29557d += 5;
            objArrT = p(objArrT);
            int i12 = this.f29557d;
            t(objArrT, 1 << i12, i12, bVarI);
        }
        return objArrT;
    }

    public final void v(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.D;
        int i10 = i4 >> 5;
        int i11 = this.f29557d;
        if (i10 > (1 << i11)) {
            this.f29559f = w(p(objArr), objArr2, this.f29557d + 5);
            this.C = objArr3;
            this.f29557d += 5;
            this.D++;
            return;
        }
        if (objArr == null) {
            this.f29559f = objArr2;
            this.C = objArr3;
            this.D = i4 + 1;
        } else {
            this.f29559f = w(objArr, objArr2, i11);
            this.C = objArr3;
            this.D++;
        }
    }

    public final Object[] w(Object[] objArr, Object[] objArr2, int i4) {
        int iK = x2.k(a() - 1, i4);
        Object[] objArrM = m(objArr);
        if (i4 == 5) {
            objArrM[iK] = objArr2;
            return objArrM;
        }
        objArrM[iK] = w((Object[]) objArrM[iK], objArr2, i4 - 5);
        return objArrM;
    }

    public final int x(kg.c cVar, Object[] objArr, int i4, int i10, oj.a aVar, ArrayList arrayList, ArrayList arrayList2) {
        if (k(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = aVar.f28842b;
        m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrO = objArr2;
        for (int i11 = 0; i11 < i4; i11++) {
            Object obj2 = objArr[i11];
            if (!((Boolean) cVar.invoke(obj2)).booleanValue()) {
                if (i10 == 32) {
                    objArrO = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : o();
                    i10 = 0;
                }
                objArrO[i10] = obj2;
                i10++;
            }
        }
        aVar.f28842b = objArrO;
        if (objArr2 != objArrO) {
            arrayList2.add(objArr2);
        }
        return i10;
    }

    public final int y(kg.c cVar, Object[] objArr, int i4, oj.a aVar) {
        Object[] objArrM = objArr;
        int i10 = i4;
        boolean z2 = false;
        for (int i11 = 0; i11 < i4; i11++) {
            Object obj = objArr[i11];
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                if (!z2) {
                    objArrM = m(objArr);
                    z2 = true;
                    i10 = i11;
                }
            } else if (z2) {
                objArrM[i10] = obj;
                i10++;
            }
        }
        aVar.f28842b = objArrM;
        return i10;
    }

    public final int z(kg.c cVar, int i4, oj.a aVar) {
        int iY = y(cVar, this.C, i4, aVar);
        if (iY == i4) {
            return i4;
        }
        Object obj = aVar.f28842b;
        m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iY, i4, (Object) null);
        this.C = objArr;
        this.D -= i4 - iY;
        return iY;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iG = G();
        if (iG < 32) {
            Object[] objArrM = m(this.C);
            objArrM[iG] = obj;
            this.C = objArrM;
            this.D = a() + 1;
        } else {
            v(this.f29559f, this.C, p(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iG = G();
        Iterator it = collection.iterator();
        if (32 - iG >= collection.size()) {
            Object[] objArrM = m(this.C);
            f(objArrM, iG, it);
            this.C = objArrM;
            this.D = collection.size() + this.D;
            return true;
        }
        int size = ((collection.size() + iG) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrM2 = m(this.C);
        f(objArrM2, iG, it);
        objArr[0] = objArrM2;
        for (int i4 = 1; i4 < size; i4++) {
            Object[] objArrO = o();
            f(objArrO, 0, it);
            objArr[i4] = objArrO;
        }
        this.f29559f = u(this.f29559f, D(), objArr);
        Object[] objArrO2 = o();
        f(objArrO2, 0, it);
        this.C = objArrO2;
        this.D = collection.size() + this.D;
        return true;
    }
}
