package ed;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cg.c {
    public final /* synthetic */ c C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f20866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f20867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f20868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f20869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20871f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, cg.c cVar2) {
        super(cVar2);
        this.C = cVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20871f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.b(this);
    }
}
