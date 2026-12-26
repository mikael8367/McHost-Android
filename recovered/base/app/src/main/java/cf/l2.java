package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 extends cg.c {
    public long C;
    public long D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ v2 G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dc f4194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f4195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f4196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f4197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0 f4198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0 f4199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(v2 v2Var, cg.c cVar) {
        super(cVar);
        this.G = v2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.i(null, null, this);
    }
}
