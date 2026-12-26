package p0;

import af.x2;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f29569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29570e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i4, int i10, int i11) {
        super(i4, i10);
        this.f29568c = i11;
        Object[] objArr2 = new Object[i11];
        this.f29569d = objArr2;
        ?? r7 = i4 == i10 ? 1 : 0;
        this.f29570e = r7;
        objArr2[0] = objArr;
        c(i4 - r7, 1);
    }

    public final Object a() {
        int i4 = this.f29544a & 31;
        Object obj = this.f29569d[this.f29568c - 1];
        m.d(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i4];
    }

    public final void c(int i4, int i10) {
        int i11 = (this.f29568c - i10) * 5;
        while (i10 < this.f29568c) {
            Object[] objArr = this.f29569d;
            Object obj = objArr[i10 - 1];
            m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i10] = ((Object[]) obj)[x2.k(i4, i11)];
            i11 -= 5;
            i10++;
        }
    }

    public final void d(int i4) {
        int i10 = 0;
        while (x2.k(this.f29544a, i10) == i4) {
            i10 += 5;
        }
        if (i10 > 0) {
            c(this.f29544a, ((this.f29568c - 1) - (i10 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i4 = this.f29544a + 1;
        this.f29544a = i4;
        if (i4 == this.f29545b) {
            this.f29570e = true;
            return objA;
        }
        d(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f29544a--;
        if (this.f29570e) {
            this.f29570e = false;
            return a();
        }
        d(31);
        return a();
    }
}
