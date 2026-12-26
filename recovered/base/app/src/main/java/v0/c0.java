package v0;

import cf.th;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements ListIterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33909a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33911c;

    public c0(sg.f fVar, int i4) {
        this.f33911c = fVar;
        List list = (List) fVar.f32192b;
        if (i4 >= 0 && i4 <= fVar.a()) {
            this.f33910b = list.listIterator(fVar.a() - i4);
            return;
        }
        StringBuilder sbD = x8.b.d("Position index ", i4, " must be in range [");
        sbD.append(new pg.g(0, fVar.a(), 1));
        sbD.append("].");
        throw new IndexOutOfBoundsException(sbD.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f33909a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f33909a) {
            case 0:
                return ((kotlin.jvm.internal.a0) this.f33910b).f26120a < ((d0) this.f33911c).f33917d - 1;
            default:
                return ((ListIterator) this.f33910b).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f33909a) {
            case 0:
                return ((kotlin.jvm.internal.a0) this.f33910b).f26120a >= 0;
            default:
                return ((ListIterator) this.f33910b).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f33909a) {
            case 0:
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.f33910b;
                int i4 = a0Var.f26120a + 1;
                d0 d0Var = (d0) this.f33911c;
                s.b(i4, d0Var.f33917d);
                a0Var.f26120a = i4;
                return d0Var.get(i4);
            default:
                return ((ListIterator) this.f33910b).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f33909a) {
            case 0:
                return ((kotlin.jvm.internal.a0) this.f33910b).f26120a + 1;
            default:
                sg.f fVar = (sg.f) this.f33911c;
                return th.B(fVar) - ((ListIterator) this.f33910b).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f33909a) {
            case 0:
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.f33910b;
                int i4 = a0Var.f26120a;
                d0 d0Var = (d0) this.f33911c;
                s.b(i4, d0Var.f33917d);
                a0Var.f26120a = i4 - 1;
                return d0Var.get(i4);
            default:
                return ((ListIterator) this.f33910b).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f33909a) {
            case 0:
                return ((kotlin.jvm.internal.a0) this.f33910b).f26120a;
            default:
                sg.f fVar = (sg.f) this.f33911c;
                return th.B(fVar) - ((ListIterator) this.f33910b).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f33909a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f33909a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c0(kotlin.jvm.internal.a0 a0Var, d0 d0Var) {
        this.f33910b = a0Var;
        this.f33911c = d0Var;
    }
}
