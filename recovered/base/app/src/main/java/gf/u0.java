package gf;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends cg.c {
    public xe.g C;
    public Collection D;
    public int E;
    public int F;
    public int G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f22780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.l f22782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xg.h f22783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Collection f22784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f22785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(androidx.room.l lVar, ag.c cVar) {
        super(cVar);
        this.f22782c = lVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22780a = obj;
        this.f22781b |= Integer.MIN_VALUE;
        return this.f22782c.emit(null, this);
    }
}
