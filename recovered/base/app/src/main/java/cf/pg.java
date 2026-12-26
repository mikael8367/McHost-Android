package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class pg extends cg.c {
    public final /* synthetic */ d C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.e f4613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f4615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w4 f4616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w4 f4617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(d dVar, cg.c cVar) {
        super(cVar);
        this.C = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4618f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.s0(null, null, null, null, null, null, this);
    }
}
