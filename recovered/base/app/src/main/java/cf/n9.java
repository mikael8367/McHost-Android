package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wa f4413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4414c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(wa waVar, cg.c cVar) {
        super(cVar);
        this.f4413b = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4412a = obj;
        this.f4414c |= Integer.MIN_VALUE;
        return this.f4413b.i(null, 0L, this);
    }
}
