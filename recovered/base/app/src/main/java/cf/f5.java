package cf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f5 extends cg.c {
    public Iterator C;
    public jb D;
    public Map E;
    public String F;
    public long G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public /* synthetic */ Object M;
    public final /* synthetic */ d N;
    public int O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.e f3664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f3665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f3666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f3667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3668f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(d dVar, cg.c cVar) {
        super(cVar);
        this.N = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.M = obj;
        this.O |= Integer.MIN_VALUE;
        return this.N.r(null, null, 0L, null, this);
    }
}
