package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ee extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f3616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public we.d f3617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f3618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fe f3620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(fe feVar, cg.c cVar) {
        super(cVar);
        this.f3620f = feVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3619e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f3620f.e(null, null, this);
    }
}
