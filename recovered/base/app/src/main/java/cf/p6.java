package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p6 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f4565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z6 f4569f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(z6 z6Var, cg.c cVar) {
        super(cVar);
        this.f4569f = z6Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4568e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f4569f.b(null, 0L, null, null, null, null, this);
    }
}
