package n0;

import cf.th;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.m;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f28281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f28282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28283c = 0;

    public f(Object[] objArr) {
        this.f28281a = objArr;
    }

    public final void a(int i4, Object obj) {
        h(this.f28283c + 1);
        Object[] objArr = this.f28281a;
        int i10 = this.f28283c;
        if (i4 != i10) {
            l.y(i4 + 1, i4, i10, objArr, objArr);
        }
        objArr[i4] = obj;
        this.f28283c++;
    }

    public final void b(Object obj) {
        h(this.f28283c + 1);
        Object[] objArr = this.f28281a;
        int i4 = this.f28283c;
        objArr[i4] = obj;
        this.f28283c = i4 + 1;
    }

    public final void c(int i4, f fVar) {
        if (fVar.j()) {
            return;
        }
        h(this.f28283c + fVar.f28283c);
        Object[] objArr = this.f28281a;
        int i10 = this.f28283c;
        if (i4 != i10) {
            l.y(fVar.f28283c + i4, i4, i10, objArr, objArr);
        }
        l.y(i4, 0, fVar.f28283c, fVar.f28281a, objArr);
        this.f28283c += fVar.f28283c;
    }

    public final boolean d(int i4, Collection collection) {
        int i10 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        h(collection.size() + this.f28283c);
        Object[] objArr = this.f28281a;
        if (i4 != this.f28283c) {
            l.y(collection.size() + i4, i4, this.f28283c, objArr, objArr);
        }
        for (Object obj : collection) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                th.N();
                throw null;
            }
            objArr[i10 + i4] = obj;
            i10 = i11;
        }
        this.f28283c = collection.size() + this.f28283c;
        return true;
    }

    public final List e() {
        c cVar = this.f28282b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f28282b = cVar2;
        return cVar2;
    }

    public final void f() {
        Object[] objArr = this.f28281a;
        int i4 = this.f28283c;
        while (true) {
            i4--;
            if (-1 >= i4) {
                this.f28283c = 0;
                return;
            }
            objArr[i4] = null;
        }
    }

    public final boolean g(Object obj) {
        int i4 = this.f28283c - 1;
        if (i4 >= 0) {
            for (int i10 = 0; !m.a(this.f28281a[i10], obj); i10++) {
                if (i10 != i4) {
                }
            }
            return true;
        }
        return false;
    }

    public final void h(int i4) {
        Object[] objArr = this.f28281a;
        if (objArr.length < i4) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i4, objArr.length * 2));
            m.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f28281a = objArrCopyOf;
        }
    }

    public final int i(Object obj) {
        int i4 = this.f28283c;
        if (i4 <= 0) {
            return -1;
        }
        Object[] objArr = this.f28281a;
        int i10 = 0;
        while (!m.a(obj, objArr[i10])) {
            i10++;
            if (i10 >= i4) {
                return -1;
            }
        }
        return i10;
    }

    public final boolean j() {
        return this.f28283c == 0;
    }

    public final boolean k() {
        return this.f28283c != 0;
    }

    public final boolean l(Object obj) {
        int i4 = i(obj);
        if (i4 < 0) {
            return false;
        }
        m(i4);
        return true;
    }

    public final Object m(int i4) {
        Object[] objArr = this.f28281a;
        Object obj = objArr[i4];
        int i10 = this.f28283c;
        if (i4 != i10 - 1) {
            l.y(i4, i4 + 1, i10, objArr, objArr);
        }
        int i11 = this.f28283c - 1;
        this.f28283c = i11;
        objArr[i11] = null;
        return obj;
    }

    public final void n(int i4, int i10) {
        if (i10 > i4) {
            int i11 = this.f28283c;
            if (i10 < i11) {
                Object[] objArr = this.f28281a;
                l.y(i4, i10, i11, objArr, objArr);
            }
            int i12 = this.f28283c;
            int i13 = i12 - (i10 - i4);
            int i14 = i12 - 1;
            if (i13 <= i14) {
                int i15 = i13;
                while (true) {
                    this.f28281a[i15] = null;
                    if (i15 == i14) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f28283c = i13;
        }
    }

    public final Object o(int i4, Object obj) {
        Object[] objArr = this.f28281a;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }
}
