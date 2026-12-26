package gf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ androidx.room.l D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f22845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ug.c0 f22846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f22847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xe.g f22848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.D = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.c(null, this);
    }
}
