package qf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k4 extends cg.c {
    public b1 C;
    public String D;
    public Object E;
    public kotlin.jvm.internal.c0 F;
    public /* synthetic */ Object G;
    public final /* synthetic */ o4 H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p4 f30778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f30779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f30780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f30781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j1 f30782f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(o4 o4Var, cg.c cVar) {
        super(cVar);
        this.H = o4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.c(null, null, this);
    }
}
