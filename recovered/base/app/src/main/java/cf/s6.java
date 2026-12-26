package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s6 extends cg.c {
    public final /* synthetic */ z6 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jb f4815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f4816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.f f4817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f4818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public sc f4819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4820f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(z6 z6Var, cg.c cVar) {
        super(cVar);
        this.C = z6Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4820f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.e(null, null, null, this);
    }
}
