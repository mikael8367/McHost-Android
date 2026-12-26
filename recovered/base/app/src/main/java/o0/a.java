package o0;

import java.util.List;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends wf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0.c f28517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28519c;

    public a(p0.c cVar, int i4, int i10) {
        this.f28517a = cVar;
        this.f28518b = i4;
        e0.d(i4, i10, cVar.a());
        this.f28519c = i10 - i4;
    }

    @Override // wf.a
    public final int a() {
        return this.f28519c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        e0.b(i4, this.f28519c);
        return this.f28517a.get(this.f28518b + i4);
    }

    @Override // wf.e, java.util.List
    public final List subList(int i4, int i10) {
        e0.d(i4, i10, this.f28519c);
        int i11 = this.f28518b;
        return new a(this.f28517a, i4 + i11, i11 + i10);
    }
}
