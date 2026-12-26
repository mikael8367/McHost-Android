package cf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jh extends cg.c {
    public kotlin.jvm.internal.b0 C;
    public w4 D;
    public w4 E;
    public Iterator F;
    public /* synthetic */ Object G;
    public final /* synthetic */ lh H;
    public int I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f4077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.e f4078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jb f4079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jb f4080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jb f4081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.a0 f4082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh(lh lhVar, cg.c cVar) {
        super(cVar);
        this.H = lhVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.a(null, null, null, null, null, null, this);
    }
}
