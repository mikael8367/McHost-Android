package j0;

import com.google.android.gms.internal.ads.b70;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b70 f24441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b70 f24443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24444d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b70 b70Var, cg.c cVar) {
        super(cVar);
        this.f24443c = b70Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24442b = obj;
        this.f24444d |= Integer.MIN_VALUE;
        return this.f24443c.a(null, null, null, this);
    }
}
