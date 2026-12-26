package df;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e4 extends cg.c {
    public final /* synthetic */ l4 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f19840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f19841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f19842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f19843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f19845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.C = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19845f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.L(null, null, this);
    }
}
