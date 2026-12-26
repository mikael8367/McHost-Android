package q9;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f30430b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f30431a;

    public p(Object obj) {
        this.f30431a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30431a != f30430b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f30431a;
        Object obj2 = f30430b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f30431a = obj2;
        return obj;
    }
}
