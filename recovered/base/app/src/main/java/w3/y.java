package w3;

import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f34709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f34711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34712e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, cg.c cVar) {
        super(cVar);
        this.f34711d = zVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34710c = obj;
        this.f34712e |= Integer.MIN_VALUE;
        return z.a(this.f34711d, this);
    }
}
