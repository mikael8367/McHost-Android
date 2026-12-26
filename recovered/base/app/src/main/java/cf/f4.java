package cf;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends cg.c {
    public Iterator C;
    public jb D;
    public /* synthetic */ Object E;
    public final /* synthetic */ d F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.e f3657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f3658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f3659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f3660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Set f3661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f3662f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(d dVar, cg.c cVar) {
        super(cVar);
        this.F = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.o0(null, null, null, null, this);
    }
}
