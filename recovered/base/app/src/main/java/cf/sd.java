package cf;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class sd extends cg.c {
    public Object C;
    public qd D;
    public /* synthetic */ Object E;
    public final /* synthetic */ td F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q7 f4849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z6 f4850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f4851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f4852f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(td tdVar, cg.c cVar) {
        super(cVar);
        this.F = tdVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(null, null, null, null, this);
    }
}
