package o;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28511b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f28512c;

    public d(f fVar) {
        this.f28512c = fVar;
    }

    @Override // o.e
    public final void a(c cVar) {
        c cVar2 = this.f28510a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f28509d;
            this.f28510a = cVar3;
            this.f28511b = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f28511b) {
            return this.f28512c.f28513a != null;
        }
        c cVar = this.f28510a;
        return (cVar == null || cVar.f28508c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f28511b) {
            this.f28511b = false;
            this.f28510a = this.f28512c.f28513a;
        } else {
            c cVar = this.f28510a;
            this.f28510a = cVar != null ? cVar.f28508c : null;
        }
        return this.f28510a;
    }
}
