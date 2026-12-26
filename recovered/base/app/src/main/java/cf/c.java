package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f3332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f3336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, cg.c cVar) {
        super(cVar);
        this.f3336e = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3335d = obj;
        this.f3337f |= Integer.MIN_VALUE;
        return this.f3336e.k0(null, null, 0L, null, this);
    }
}
