package f6;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements xg.h, kotlin.jvm.internal.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21631b;

    public /* synthetic */ j(Object obj, int i4) {
        this.f21630a = i4;
        this.f21631b = obj;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        int i4 = this.f21630a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f21631b;
        switch (i4) {
            case 0:
                ((l) obj2).k((i) obj);
                bg.a aVar = bg.a.f2840a;
                break;
            default:
                ((AtomicReference) obj2).set((gd.g) obj);
                bg.a aVar2 = bg.a.f2840a;
                break;
        }
        return rVar;
    }

    public final boolean equals(Object obj) {
        switch (this.f21630a) {
            case 0:
                if ((obj instanceof xg.h) && (obj instanceof kotlin.jvm.internal.h)) {
                    return getFunctionDelegate().equals(((kotlin.jvm.internal.h) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof xg.h) && (obj instanceof kotlin.jvm.internal.h)) {
                    return kotlin.jvm.internal.m.a(getFunctionDelegate(), ((kotlin.jvm.internal.h) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.h
    public final vf.a getFunctionDelegate() {
        switch (this.f21630a) {
            case 0:
                return new kotlin.jvm.internal.a(2, 4, l.class, (l) this.f21631b, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V");
            default:
                return new kotlin.jvm.internal.a(2, 4, AtomicReference.class, (AtomicReference) this.f21631b, "set", "set(Ljava/lang/Object;)V");
        }
    }

    public final int hashCode() {
        switch (this.f21630a) {
            case 0:
                return getFunctionDelegate().hashCode();
            default:
                return getFunctionDelegate().hashCode();
        }
    }
}
