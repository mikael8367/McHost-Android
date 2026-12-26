package ze;

import java.util.Iterator;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends cg.c {
    public final /* synthetic */ u C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f37391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f37392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f37396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, cg.c cVar) {
        super(cVar);
        this.C = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f37396f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(this);
    }
}
