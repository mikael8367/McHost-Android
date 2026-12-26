package wf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f35041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35044d;

    public c0(Object[] objArr, int i4) {
        this.f35041a = objArr;
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i4 <= objArr.length) {
            this.f35042b = objArr.length;
            this.f35044d = i4;
        } else {
            StringBuilder sbD = x8.b.d("ring buffer filled size: ", i4, " cannot be larger than the buffer size: ");
            sbD.append(objArr.length);
            throw new IllegalArgumentException(sbD.toString().toString());
        }
    }

    @Override // wf.a
    public final int a() {
        return this.f35044d;
    }

    public final void d(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "n shouldn't be negative but it is ").toString());
        }
        if (i4 > this.f35044d) {
            StringBuilder sbD = x8.b.d("n shouldn't be greater than the buffer size: n = ", i4, ", size = ");
            sbD.append(this.f35044d);
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        if (i4 > 0) {
            int i10 = this.f35043c;
            int i11 = this.f35042b;
            int i12 = (i10 + i4) % i11;
            Object[] objArr = this.f35041a;
            if (i10 > i12) {
                Arrays.fill(objArr, i10, i11, (Object) null);
                Arrays.fill(objArr, 0, i12, (Object) null);
            } else {
                Arrays.fill(objArr, i10, i12, (Object) null);
            }
            this.f35043c = i12;
            this.f35044d -= i4;
        }
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, iA, ", size: "));
        }
        return this.f35041a[(this.f35043c + i4) % this.f35042b];
    }

    @Override // wf.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new b0(this);
    }

    @Override // wf.a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // wf.a, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.m.f(array, "array");
        int length = array.length;
        int i4 = this.f35044d;
        if (length < i4) {
            array = Arrays.copyOf(array, i4);
            kotlin.jvm.internal.m.e(array, "copyOf(...)");
        }
        int i10 = this.f35044d;
        int i11 = this.f35043c;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            objArr = this.f35041a;
            if (i13 >= i10 || i11 >= this.f35042b) {
                break;
            }
            array[i13] = objArr[i11];
            i13++;
            i11++;
        }
        while (i13 < i10) {
            array[i13] = objArr[i12];
            i13++;
            i12++;
        }
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }
}
