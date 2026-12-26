package cf;

import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ce extends cg.c {
    public File C;
    public String D;
    public Exception E;
    public /* synthetic */ Object F;
    public final /* synthetic */ fe G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f3415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f3416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f3417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f3418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public we.d f3419f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(fe feVar, cg.c cVar) {
        super(cVar);
        this.G = feVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.b(null, null, null, null, null, this);
    }
}
