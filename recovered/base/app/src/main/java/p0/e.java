package p0;

import af.x2;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.m;
import wf.l;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f29550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f29551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29553d;

    public e(Object[] objArr, Object[] objArr2, int i4, int i10) {
        this.f29550a = objArr;
        this.f29551b = objArr2;
        this.f29552c = i4;
        this.f29553d = i10;
        if (a() > 32) {
            int length = objArr2.length;
        } else {
            throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + a()).toString());
        }
    }

    public static Object[] k(Object[] objArr, int i4, int i10, Object obj, oj.a aVar) {
        Object[] objArrCopyOf;
        int iK = x2.k(i10, i4);
        if (i4 == 0) {
            if (iK == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                m.e(objArrCopyOf, "copyOf(this, newSize)");
            }
            l.y(iK + 1, iK, 31, objArr, objArrCopyOf);
            aVar.f28842b = objArr[31];
            objArrCopyOf[iK] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        m.e(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i4 - 5;
        Object obj2 = objArr[iK];
        m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iK] = k((Object[]) obj2, i11, i10, obj, aVar);
        while (true) {
            iK++;
            if (iK >= 32 || objArrCopyOf2[iK] == null) {
                break;
            }
            Object obj3 = objArr[iK];
            m.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iK] = k((Object[]) obj3, i11, 0, aVar.f28842b, aVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] m(Object[] objArr, int i4, int i10, oj.a aVar) {
        Object[] objArrM;
        int iK = x2.k(i10, i4);
        if (i4 == 5) {
            aVar.f28842b = objArr[iK];
            objArrM = null;
        } else {
            Object obj = objArr[iK];
            m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM = m((Object[]) obj, i4 - 5, i10, aVar);
        }
        if (objArrM == null && iK == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iK] = objArrM;
        return objArrCopyOf;
    }

    public static Object[] s(int i4, int i10, Object obj, Object[] objArr) {
        int iK = x2.k(i10, i4);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        if (i4 == 0) {
            objArrCopyOf[iK] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iK];
        m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf[iK] = s(i4 - 5, i10, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // wf.a
    public final int a() {
        return this.f29552c;
    }

    @Override // p0.c
    public final c d(int i4, Object obj) {
        int i10 = this.f29552c;
        e0.c(i4, i10);
        if (i4 == i10) {
            return e(obj);
        }
        int iR = r();
        Object[] objArr = this.f29550a;
        if (i4 >= iR) {
            return l(i4 - iR, obj, objArr);
        }
        oj.a aVar = new oj.a((Object) null, 1);
        return l(0, aVar.f28842b, k(objArr, this.f29553d, i4, obj, aVar));
    }

    @Override // p0.c
    public final c e(Object obj) {
        int iR = r();
        int i4 = this.f29552c;
        int i10 = i4 - iR;
        Object[] objArr = this.f29550a;
        Object[] objArr2 = this.f29551b;
        if (i10 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return n(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i10] = obj;
        return new e(objArr, objArrCopyOf, i4 + 1, this.f29553d);
    }

    @Override // p0.c
    public final f g() {
        return new f(this, this.f29550a, this.f29551b, this.f29553d);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object[] objArr;
        e0.b(i4, a());
        if (r() <= i4) {
            objArr = this.f29551b;
        } else {
            objArr = this.f29550a;
            for (int i10 = this.f29553d; i10 > 0; i10 -= 5) {
                Object obj = objArr[x2.k(i4, i10)];
                m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i4 & 31];
    }

    @Override // p0.c
    public final c h(b bVar) {
        f fVar = new f(this, this.f29550a, this.f29551b, this.f29553d);
        fVar.A(bVar);
        return fVar.e();
    }

    @Override // p0.c
    public final c i(int i4) {
        e0.b(i4, this.f29552c);
        int iR = r();
        Object[] objArr = this.f29550a;
        int i10 = this.f29553d;
        return i4 >= iR ? q(objArr, iR, i10, i4 - iR) : q(p(objArr, i10, i4, new oj.a(this.f29551b[0], 1)), iR, i10, 0);
    }

    @Override // p0.c
    public final c j(int i4, Object obj) {
        int i10 = this.f29552c;
        e0.b(i4, i10);
        int iR = r();
        Object[] objArr = this.f29550a;
        Object[] objArr2 = this.f29551b;
        int i11 = this.f29553d;
        if (iR > i4) {
            return new e(s(i11, i4, obj, objArr), objArr2, i10, i11);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i4 & 31] = obj;
        return new e(objArr, objArrCopyOf, i10, i11);
    }

    public final e l(int i4, Object obj, Object[] objArr) {
        int iR = r();
        int i10 = this.f29552c;
        int i11 = i10 - iR;
        Object[] objArr2 = this.f29551b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        if (i11 < 32) {
            l.y(i4 + 1, i4, i11, objArr2, objArrCopyOf);
            objArrCopyOf[i4] = obj;
            return new e(objArr, objArrCopyOf, i10 + 1, this.f29553d);
        }
        Object obj2 = objArr2[31];
        l.y(i4 + 1, i4, i11 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return n(objArr, objArrCopyOf, objArr3);
    }

    @Override // wf.e, java.util.List
    public final ListIterator listIterator(int i4) {
        e0.c(i4, this.f29552c);
        return new g(i4, this.f29552c, (this.f29553d / 5) + 1, this.f29550a, this.f29551b);
    }

    public final e n(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i4 = this.f29552c;
        int i10 = i4 >> 5;
        int i11 = this.f29553d;
        if (i10 <= (1 << i11)) {
            return new e(o(objArr, objArr2, i11), objArr3, i4 + 1, i11);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i12 = i11 + 5;
        return new e(o(objArr4, objArr2, i12), objArr3, i4 + 1, i12);
    }

    public final Object[] o(Object[] objArr, Object[] objArr2, int i4) {
        Object[] objArrCopyOf;
        int iK = x2.k(a() - 1, i4);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            m.e(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i4 == 5) {
            objArrCopyOf[iK] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iK] = o((Object[]) objArrCopyOf[iK], objArr2, i4 - 5);
        return objArrCopyOf;
    }

    public final Object[] p(Object[] objArr, int i4, int i10, oj.a aVar) {
        Object[] objArrCopyOf;
        int iK = x2.k(i10, i4);
        if (i4 == 0) {
            if (iK == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                m.e(objArrCopyOf, "copyOf(this, newSize)");
            }
            l.y(iK, iK + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = aVar.f28842b;
            aVar.f28842b = objArr[iK];
            return objArrCopyOf;
        }
        int iK2 = objArr[31] == null ? x2.k(r() - 1, i4) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        m.e(objArrCopyOf2, "copyOf(this, newSize)");
        int i11 = i4 - 5;
        int i12 = iK + 1;
        if (i12 <= iK2) {
            while (true) {
                Object obj = objArrCopyOf2[iK2];
                m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iK2] = p((Object[]) obj, i11, 0, aVar);
                if (iK2 == i12) {
                    break;
                }
                iK2--;
            }
        }
        Object obj2 = objArrCopyOf2[iK];
        m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iK] = p((Object[]) obj2, i11, i10, aVar);
        return objArrCopyOf2;
    }

    public final c q(Object[] objArr, int i4, int i10, int i11) {
        int i12 = this.f29552c - i4;
        Object obj = null;
        if (i12 != 1) {
            Object[] objArr2 = this.f29551b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            m.e(objArrCopyOf, "copyOf(this, newSize)");
            int i13 = i12 - 1;
            if (i11 < i13) {
                l.y(i11, i11 + 1, i12, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i13] = null;
            return new e(objArr, objArrCopyOf, (i4 + i12) - 1, i10);
        }
        if (i10 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                m.e(objArr, "copyOf(this, newSize)");
            }
            return new i(objArr);
        }
        oj.a aVar = new oj.a(obj, 1);
        Object[] objArrM = m(objArr, i10, i4 - 1, aVar);
        m.c(objArrM);
        Object obj2 = aVar.f28842b;
        m.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj2;
        if (objArrM[1] != null) {
            return new e(objArrM, objArr3, i4, i10);
        }
        Object obj3 = objArrM[0];
        m.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new e((Object[]) obj3, objArr3, i4, i10 - 5);
    }

    public final int r() {
        return (this.f29552c - 1) & (-32);
    }
}
