package cf;

import com.google.android.gms.internal.ads.oa0;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h6 extends cg.c {
    public Iterator C;
    public i8 D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ oa0 G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f3851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fe f3852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f3853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j8 f3854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bf.x0 f3855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f3856f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(oa0 oa0Var, cg.c cVar) {
        super(cVar);
        this.G = oa0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.v(null, null, null, null, this);
    }
}
