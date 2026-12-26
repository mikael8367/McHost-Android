package p0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29548c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f29549d;

    public d(Object[] objArr, int i4, int i10) {
        super(i4, i10);
        this.f29549d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f29548c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f29549d;
                int i4 = this.f29544a;
                this.f29544a = i4 + 1;
                return objArr[i4];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f29544a++;
                return this.f29549d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f29548c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f29549d;
                int i4 = this.f29544a - 1;
                this.f29544a = i4;
                return objArr[i4];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f29544a--;
                return this.f29549d;
        }
    }

    public d(Object obj, int i4) {
        super(i4, 1);
        this.f29549d = obj;
    }
}
