package wf;

import cf.jg;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f35045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35047c;

    public d(e eVar, int i4, int i10) {
        this.f35045a = eVar;
        this.f35046b = i4;
        jg.g(i4, i10, eVar.a());
        this.f35047c = i10 - i4;
    }

    @Override // wf.a
    public final int a() {
        return this.f35047c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i10 = this.f35047c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return this.f35045a.get(this.f35046b + i4);
    }

    @Override // wf.e, java.util.List
    public final List subList(int i4, int i10) {
        jg.g(i4, i10, this.f35047c);
        int i11 = this.f35046b;
        return new d(this.f35045a, i4 + i11, i11 + i10);
    }
}
