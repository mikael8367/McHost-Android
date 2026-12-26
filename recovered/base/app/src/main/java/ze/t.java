package ze;

import java.util.Iterator;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ u D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f37457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f37458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, cg.c cVar) {
        super(cVar);
        this.D = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.p(false, this);
    }
}
