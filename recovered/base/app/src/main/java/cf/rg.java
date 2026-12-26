package cf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rg extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ tg D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.e f4778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jb f4779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.a0 f4780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f4781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f4782f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg(tg tgVar, cg.c cVar) {
        super(cVar);
        this.D = tgVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.b(null, null, null, null, null, null, this);
    }
}
