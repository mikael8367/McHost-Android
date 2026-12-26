package rg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements j, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f31602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31603c;

    public d(j sequence, int i4, int i10) {
        this.f31601a = i10;
        switch (i10) {
            case 1:
                this.f31602b = sequence;
                this.f31603c = i4;
                if (i4 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i4 + '.').toString());
            default:
                kotlin.jvm.internal.m.f(sequence, "sequence");
                this.f31602b = sequence;
                this.f31603c = i4;
                if (i4 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i4 + '.').toString());
        }
    }

    @Override // rg.e
    public final j a(int i4) {
        switch (this.f31601a) {
            case 0:
                int i10 = this.f31603c;
                int i11 = i10 + i4;
                return i11 < 0 ? new d(this, i4, 1) : new p(this.f31602b, i10, i11);
            default:
                return i4 >= this.f31603c ? this : new d(this.f31602b, i4, 1);
        }
    }

    @Override // rg.e
    public final j b(int i4) {
        switch (this.f31601a) {
            case 0:
                int i10 = this.f31603c + i4;
                return i10 < 0 ? new d(this, i4, 0) : new d(this.f31602b, i10, 0);
            default:
                int i11 = this.f31603c;
                return i4 >= i11 ? f.f31604a : new p(this.f31602b, i4, i11);
        }
    }

    @Override // rg.j
    public final Iterator iterator() {
        switch (this.f31601a) {
            case 0:
                return new c(this);
            default:
                return new c(this, (byte) 0);
        }
    }
}
