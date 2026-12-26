package o;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f28504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28505c;

    public b(c cVar, c cVar2, int i4) {
        this.f28505c = i4;
        this.f28503a = cVar2;
        this.f28504b = cVar;
    }

    @Override // o.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f28503a == cVar && cVar == this.f28504b) {
            this.f28504b = null;
            this.f28503a = null;
        }
        c cVar3 = this.f28503a;
        if (cVar3 == cVar) {
            switch (this.f28505c) {
                case 0:
                    cVar2 = cVar3.f28509d;
                    break;
                default:
                    cVar2 = cVar3.f28508c;
                    break;
            }
            this.f28503a = cVar2;
        }
        c cVar4 = this.f28504b;
        if (cVar4 == cVar) {
            c cVar5 = this.f28503a;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f28504b = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f28505c) {
            case 0:
                return cVar.f28508c;
            default:
                return cVar.f28509d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f28504b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f28504b;
        c cVar2 = this.f28503a;
        this.f28504b = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
