package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j0 f4802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.h f4803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f4805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4806f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(v2 v2Var, cg.c cVar) {
        super(cVar);
        this.f4805e = v2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4804d = obj;
        this.f4806f |= Integer.MIN_VALUE;
        return this.f4805e.j(null, null, null, this);
    }
}
