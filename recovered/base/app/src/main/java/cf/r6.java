package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r6 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f4747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z6 f4750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(z6 z6Var, cg.c cVar) {
        super(cVar);
        this.f4750e = z6Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4749d = obj;
        this.f4751f |= Integer.MIN_VALUE;
        return this.f4750e.d(0L, null, this, null, null, null);
    }
}
