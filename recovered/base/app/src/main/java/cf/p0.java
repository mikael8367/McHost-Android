package cf;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends cg.c {
    public final /* synthetic */ q0 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f4542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public fc f4544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f4545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4547f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, cg.c cVar) {
        super(cVar);
        this.C = q0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4547f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, null, null, this);
    }
}
