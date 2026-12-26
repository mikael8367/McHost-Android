package cf;

import com.google.android.gms.internal.ads.oa0;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g6 extends cg.c {
    public File C;
    public long D;
    public /* synthetic */ Object E;
    public final /* synthetic */ oa0 F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f3760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i8 f3761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j8 f3762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bf.x0 f3763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f3764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f3765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(oa0 oa0Var, cg.c cVar) {
        super(cVar);
        this.F = oa0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.f(null, null, null, null, this);
    }
}
