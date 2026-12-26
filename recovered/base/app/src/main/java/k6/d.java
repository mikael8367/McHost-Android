package k6;

import p6.i;
import p6.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.c {
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ f E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f25447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e6.b f25448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f25449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f25451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e6.c f25452f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, cg.c cVar) {
        super(cVar);
        this.E = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.c(null, null, null, null, null, this);
    }
}
