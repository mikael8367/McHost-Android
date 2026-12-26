package cf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ng extends cg.c {
    public int C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ d G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f4443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.e f4444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jb f4445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f4446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f4447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public jb f4448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(d dVar, cg.c cVar) {
        super(cVar);
        this.G = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.r0(null, null, null, null, null, null, this);
    }
}
