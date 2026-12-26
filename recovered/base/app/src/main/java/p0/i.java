package p0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.m;
import wf.l;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f29566b = new i(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f29567a;

    public i(Object[] objArr) {
        this.f29567a = objArr;
    }

    @Override // wf.a
    public final int a() {
        return this.f29567a.length;
    }

    @Override // p0.c
    public final c d(int i4, Object obj) {
        Object[] objArr = this.f29567a;
        e0.c(i4, objArr.length);
        if (i4 == objArr.length) {
            return e(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            l.A(0, i4, 6, objArr, objArr2);
            l.y(i4 + 1, i4, objArr.length, objArr, objArr2);
            objArr2[i4] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m.e(objArrCopyOf, "copyOf(this, size)");
        l.y(i4 + 1, i4, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // p0.c
    public final c e(Object obj) {
        Object[] objArr = this.f29567a;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new e(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new i(objArrCopyOf);
    }

    @Override // p0.c
    public final c f(Collection collection) {
        Object[] objArr = this.f29567a;
        if (collection.size() + objArr.length > 32) {
            f fVarG = g();
            fVarG.addAll(collection);
            return fVarG.e();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i(objArrCopyOf);
    }

    @Override // p0.c
    public final f g() {
        return new f(this, null, this.f29567a, 0);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        e0.b(i4, a());
        return this.f29567a[i4];
    }

    @Override // p0.c
    public final c h(b bVar) {
        Object[] objArr = this.f29567a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z2 = false;
        for (int i4 = 0; i4 < length2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z2) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    m.e(objArrCopyOf, "copyOf(this, size)");
                    z2 = true;
                    length = i4;
                }
            } else if (z2) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f29566b : new i(l.D(objArrCopyOf, 0, length));
    }

    @Override // p0.c
    public final c i(int i4) {
        Object[] objArr = this.f29567a;
        e0.b(i4, objArr.length);
        if (objArr.length == 1) {
            return f29566b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        m.e(objArrCopyOf, "copyOf(this, newSize)");
        l.y(i4, i4 + 1, objArr.length, objArr, objArrCopyOf);
        return new i(objArrCopyOf);
    }

    @Override // wf.e, java.util.List
    public final int indexOf(Object obj) {
        return l.M(obj, this.f29567a);
    }

    @Override // p0.c
    public final c j(int i4, Object obj) {
        Object[] objArr = this.f29567a;
        e0.b(i4, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m.e(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i4] = obj;
        return new i(objArrCopyOf);
    }

    @Override // wf.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f29567a;
        m.f(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i4 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i4 >= 0) {
                        length = i4;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i10 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i10 < 0) {
                        break;
                    }
                    length2 = i10;
                }
            }
        }
        return -1;
    }

    @Override // wf.e, java.util.List
    public final ListIterator listIterator(int i4) {
        Object[] objArr = this.f29567a;
        e0.c(i4, objArr.length);
        return new d(objArr, i4, objArr.length);
    }
}
