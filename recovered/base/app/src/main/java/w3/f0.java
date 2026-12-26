package w3;

import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileOutputStream f34565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileOutputStream f34566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f34568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34569e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, cg.c cVar) {
        super(cVar);
        this.f34568d = g0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34567c = obj;
        this.f34569e |= Integer.MIN_VALUE;
        return this.f34568d.b(null, this);
    }
}
