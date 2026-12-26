package ze;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f37413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f37416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, cg.c cVar) {
        super(cVar);
        this.f37416d = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f37415c = obj;
        this.f37417e |= Integer.MIN_VALUE;
        return this.f37416d.d(this);
    }
}
