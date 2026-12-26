package androidx.room;

import com.google.android.gms.internal.ads.sy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f1767c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, int i4) {
        super(i4, 2);
        this.f1767c = b0Var;
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void c(i5.c cVar) {
        this.f1767c.c(new j5.a(cVar));
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void d(i5.c cVar, int i4, int i10) {
        f(cVar, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void e(i5.c cVar) {
        j5.a aVar = new j5.a(cVar);
        b0 b0Var = this.f1767c;
        b0Var.e(aVar);
        b0Var.f1572h = cVar;
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void f(i5.c cVar, int i4, int i10) {
        this.f1767c.d(new j5.a(cVar), i4, i10);
    }
}
