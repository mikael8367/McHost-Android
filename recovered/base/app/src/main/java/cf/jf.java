package cf;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jf extends cg.c {
    public jb C;
    public /* synthetic */ Object D;
    public final /* synthetic */ d E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.e f4067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f4069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedHashMap f4071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f4072f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(d dVar, cg.c cVar) {
        super(cVar);
        this.E = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.n0(null, null, null, this);
    }
}
