package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f3384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d9 f3386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(d9 d9Var, ag.c cVar) {
        super(cVar);
        this.f3386c = d9Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3385b = obj;
        this.f3387d |= Integer.MIN_VALUE;
        return this.f3386c.v(null, null, this);
    }
}
