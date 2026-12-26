package p0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f29560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f29561d;

    public g(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        super(i4, i10);
        this.f29560c = objArr2;
        int i12 = (i10 - 1) & (-32);
        this.f29561d = new j(objArr, i4 > i12 ? i12 : i4, i12, i11);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f29561d;
        if (jVar.hasNext()) {
            this.f29544a++;
            return jVar.next();
        }
        int i4 = this.f29544a;
        this.f29544a = i4 + 1;
        return this.f29560c[i4 - jVar.f29545b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f29544a;
        j jVar = this.f29561d;
        int i10 = jVar.f29545b;
        if (i4 <= i10) {
            this.f29544a = i4 - 1;
            return jVar.previous();
        }
        int i11 = i4 - 1;
        this.f29544a = i11;
        return this.f29560c[i11 - i10];
    }
}
