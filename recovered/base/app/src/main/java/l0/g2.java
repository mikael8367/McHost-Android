package l0;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26283b;

    public /* synthetic */ g2(Object obj, int i4) {
        this.f26282a = i4;
        this.f26283b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f26282a) {
            case 0:
                return new v1((t1) this.f26283b, null);
            case 1:
                return new sg.b((sg.c) this.f26283b);
            default:
                return kotlin.jvm.internal.m.i((Object[]) this.f26283b);
        }
    }

    public g2(t1 t1Var, h0 h0Var) {
        this.f26282a = 0;
        this.f26283b = t1Var;
    }
}
