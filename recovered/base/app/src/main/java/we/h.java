package we;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends cg.c {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ m F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f35007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f35009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35012f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, ag.c cVar) {
        super(cVar);
        this.F = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return m.o(this.F, null, 0, this);
    }
}
