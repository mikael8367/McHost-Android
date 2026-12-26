package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q2 extends cg.c {
    public w2 C;
    public /* synthetic */ Object D;
    public final /* synthetic */ v2 E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f4654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.h f4655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f4657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f4658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(v2 v2Var, cg.c cVar) {
        super(cVar);
        this.E = v2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return v2.a(this.E, null, null, null, this);
    }
}
