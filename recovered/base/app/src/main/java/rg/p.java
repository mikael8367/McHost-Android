package rg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements j, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f31626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31628c;

    public p(j sequence, int i4, int i10) {
        kotlin.jvm.internal.m.f(sequence, "sequence");
        this.f31626a = sequence;
        this.f31627b = i4;
        this.f31628c = i10;
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "startIndex should be non-negative, but is ").toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(l.c.e(i10, "endIndex should be non-negative, but is ").toString());
        }
        if (i10 < i4) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("endIndex should be not less than startIndex, but was ", i10, i4, " < ").toString());
        }
    }

    @Override // rg.e
    public final j a(int i4) {
        int i10 = this.f31628c;
        int i11 = this.f31627b;
        return i4 >= i10 - i11 ? this : new p(this.f31626a, i11, i4 + i11);
    }

    @Override // rg.e
    public final j b(int i4) {
        int i10 = this.f31628c;
        int i11 = this.f31627b;
        return i4 >= i10 - i11 ? f.f31604a : new p(this.f31626a, i11 + i4, i10);
    }

    @Override // rg.j
    public final Iterator iterator() {
        return new r0.c(this);
    }
}
