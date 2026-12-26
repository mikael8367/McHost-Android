package hg;

import java.util.Iterator;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements rg.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23461b;

    public /* synthetic */ n(Object obj, int i4) {
        this.f23460a = i4;
        this.f23461b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [cg.h, kg.e] */
    @Override // rg.j
    public final Iterator iterator() {
        switch (this.f23460a) {
            case 0:
                return new m(this);
            case 1:
                return a2.i((cg.h) this.f23461b);
            case 2:
                return (Iterator) this.f23461b;
            case 3:
                return new rg.n((String) this.f23461b);
            case 4:
                return new sg.e((CharSequence) this.f23461b);
            case 5:
                return kotlin.jvm.internal.m.i((Object[]) this.f23461b);
            default:
                return ((Iterable) this.f23461b).iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(kg.e eVar) {
        this.f23460a = 1;
        this.f23461b = (cg.h) eVar;
    }
}
