package e6;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends cg.c {
    public final /* synthetic */ i C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f20734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p6.a f20735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p6.i f20736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f20737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f20738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, cg.c cVar) {
        super(cVar);
        this.C = iVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20739f = obj;
        this.D |= Integer.MIN_VALUE;
        return i.a(this.C, null, 0, this);
    }
}
