package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xa extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f5270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ za f5272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(za zaVar, cg.c cVar) {
        super(cVar);
        this.f5272c = zaVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5271b = obj;
        this.f5273d |= Integer.MIN_VALUE;
        return this.f5272c.g(null, null, this);
    }
}
