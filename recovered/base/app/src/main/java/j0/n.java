package j0;

import com.google.android.gms.internal.ads.b70;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b70 f24394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b70 f24396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b70 b70Var, cg.c cVar) {
        super(cVar);
        this.f24396c = b70Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24395b = obj;
        this.f24397d |= Integer.MIN_VALUE;
        return this.f24396c.b(null, null, this);
    }
}
