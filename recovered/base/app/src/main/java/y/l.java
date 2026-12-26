package y;

import kotlin.jvm.internal.d0;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l extends kotlin.jvm.internal.w implements qg.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36295a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i4, int i10, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i4);
        this.f36295a = i10;
    }

    @Override // kotlin.jvm.internal.d
    public final qg.b computeReflected() {
        d0.f26127a.getClass();
        return this;
    }

    @Override // qg.l
    public final Object get() {
        switch (this.f36295a) {
            case 0:
                return ((h2) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }

    @Override // kg.a
    public final Object invoke() {
        return get();
    }
}
