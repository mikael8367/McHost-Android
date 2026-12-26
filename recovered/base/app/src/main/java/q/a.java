package q;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f30058e;

    public a(int i4) {
        this.f30054a = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30055b < this.f30054a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objG;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f30055b;
        switch (this.f30057d) {
            case 0:
                objG = ((e) this.f30058e).g(i4);
                break;
            case 1:
                objG = ((e) this.f30058e).j(i4);
                break;
            default:
                objG = ((f) this.f30058e).f30069b[i4];
                break;
        }
        this.f30055b++;
        this.f30056c = true;
        return objG;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f30056c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i4 = this.f30055b - 1;
        this.f30055b = i4;
        switch (this.f30057d) {
            case 0:
                ((e) this.f30058e).h(i4);
                break;
            case 1:
                ((e) this.f30058e).h(i4);
                break;
            default:
                ((f) this.f30058e).a(i4);
                break;
        }
        this.f30054a--;
        this.f30056c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        this(fVar.f30070c);
        this.f30057d = 2;
        this.f30058e = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i4) {
        this(eVar.f30119c);
        this.f30057d = i4;
        switch (i4) {
            case 1:
                this.f30058e = eVar;
                this(eVar.f30119c);
                break;
            default:
                this.f30058e = eVar;
                break;
        }
    }
}
