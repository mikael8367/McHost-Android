package df;

import android.os.ParcelFileDescriptor;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends cg.c {
    public int C;
    public int D;
    public long E;
    public /* synthetic */ Object F;
    public final /* synthetic */ u0 G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kg.a f20101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f20102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ParcelFileDescriptor.AutoCloseOutputStream f20103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicBoolean f20104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f20105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20106f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(u0 u0Var, cg.c cVar) {
        super(cVar);
        this.G = u0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.r(null, null, null, false, null, null, this);
    }
}
