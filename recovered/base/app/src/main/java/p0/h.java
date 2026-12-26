package p0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f29562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f29564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29565f;

    public h(f fVar, int i4) {
        super(i4, fVar.D);
        this.f29562c = fVar;
        this.f29563d = fVar.g();
        this.f29565f = -1;
        c();
    }

    public final void a() {
        if (this.f29563d != this.f29562c.g()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p0.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i4 = this.f29544a;
        f fVar = this.f29562c;
        fVar.add(i4, obj);
        this.f29544a++;
        this.f29545b = fVar.a();
        this.f29563d = fVar.g();
        this.f29565f = -1;
        c();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void c() {
        f fVar = this.f29562c;
        Object[] objArr = fVar.f29559f;
        if (objArr == null) {
            this.f29564e = null;
            return;
        }
        int i4 = (fVar.D - 1) & (-32);
        int i10 = this.f29544a;
        if (i10 > i4) {
            i10 = i4;
        }
        int i11 = (fVar.f29557d / 5) + 1;
        j jVar = this.f29564e;
        if (jVar == null) {
            this.f29564e = new j(objArr, i10, i4, i11);
            return;
        }
        jVar.f29544a = i10;
        jVar.f29545b = i4;
        jVar.f29568c = i11;
        if (jVar.f29569d.length < i11) {
            jVar.f29569d = new Object[i11];
        }
        jVar.f29569d[0] = objArr;
        ?? r7 = i10 == i4 ? 1 : 0;
        jVar.f29570e = r7;
        jVar.c(i10 - r7, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f29544a;
        this.f29565f = i4;
        j jVar = this.f29564e;
        f fVar = this.f29562c;
        if (jVar == null) {
            Object[] objArr = fVar.C;
            this.f29544a = i4 + 1;
            return objArr[i4];
        }
        if (jVar.hasNext()) {
            this.f29544a++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.C;
        int i10 = this.f29544a;
        this.f29544a = i10 + 1;
        return objArr2[i10 - jVar.f29545b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f29544a;
        this.f29565f = i4 - 1;
        j jVar = this.f29564e;
        f fVar = this.f29562c;
        if (jVar == null) {
            Object[] objArr = fVar.C;
            int i10 = i4 - 1;
            this.f29544a = i10;
            return objArr[i10];
        }
        int i11 = jVar.f29545b;
        if (i4 <= i11) {
            this.f29544a = i4 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.C;
        int i12 = i4 - 1;
        this.f29544a = i12;
        return objArr2[i12 - i11];
    }

    @Override // p0.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i4 = this.f29565f;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f29562c;
        fVar.d(i4);
        int i10 = this.f29565f;
        if (i10 < this.f29544a) {
            this.f29544a = i10;
        }
        this.f29545b = fVar.a();
        this.f29563d = fVar.g();
        this.f29565f = -1;
        c();
    }

    @Override // p0.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i4 = this.f29565f;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f29562c;
        fVar.set(i4, obj);
        this.f29563d = fVar.g();
        c();
    }
}
