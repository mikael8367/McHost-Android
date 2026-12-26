package w3;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.b f34618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f34619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileLock f34620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f34623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, cg.c cVar) {
        super(cVar);
        this.f34623f = p0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34622e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f34623f.a(null, this);
    }
}
