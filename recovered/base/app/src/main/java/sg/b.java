package sg;

import cf.l3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32177a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public pg.g f32180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f32182f;

    public b(c cVar) {
        this.f32182f = cVar;
        int iN = l3.n(0, 0, cVar.f32183a.length());
        this.f32178b = iN;
        this.f32179c = iN;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    public final void a() {
        vf.g gVar;
        int i4 = this.f32179c;
        if (i4 < 0) {
            this.f32177a = 0;
            this.f32180d = null;
            return;
        }
        c cVar = this.f32182f;
        int i10 = cVar.f32184b;
        if (i10 > 0) {
            int i11 = this.f32181e + 1;
            this.f32181e = i11;
            if (i11 >= i10) {
                this.f32180d = new pg.g(this.f32178b, k.m0(cVar.f32183a), 1);
                this.f32179c = -1;
            } else if (i4 > cVar.f32183a.length() && (gVar = (vf.g) cVar.f32185c.invoke(cVar.f32183a, Integer.valueOf(this.f32179c))) != null) {
                int iIntValue = ((Number) gVar.f34445a).intValue();
                int iIntValue2 = ((Number) gVar.f34446b).intValue();
                this.f32180d = l3.L(this.f32178b, iIntValue);
                int i12 = iIntValue + iIntValue2;
                this.f32178b = i12;
                this.f32179c = i12 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f32180d = new pg.g(this.f32178b, k.m0(cVar.f32183a), 1);
                this.f32179c = -1;
            }
        } else if (i4 > cVar.f32183a.length()) {
            this.f32180d = new pg.g(this.f32178b, k.m0(cVar.f32183a), 1);
            this.f32179c = -1;
        } else {
            int iIntValue3 = ((Number) gVar.f34445a).intValue();
            int iIntValue4 = ((Number) gVar.f34446b).intValue();
            this.f32180d = l3.L(this.f32178b, iIntValue3);
            int i13 = iIntValue3 + iIntValue4;
            this.f32178b = i13;
            this.f32179c = i13 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f32177a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f32177a == -1) {
            a();
        }
        return this.f32177a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f32177a == -1) {
            a();
        }
        if (this.f32177a == 0) {
            throw new NoSuchElementException();
        }
        pg.g gVar = this.f32180d;
        kotlin.jvm.internal.m.d(gVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f32180d = null;
        this.f32177a = -1;
        return gVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
