package k6;

import kotlin.jvm.internal.c0;
import p6.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.c {
    public c0 C;
    public c0 D;
    public /* synthetic */ Object E;
    public final /* synthetic */ f F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f25441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f25442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f25443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f25445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c0 f25446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, cg.c cVar) {
        super(cVar);
        this.F = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return f.b(this.F, null, null, null, null, this);
    }
}
