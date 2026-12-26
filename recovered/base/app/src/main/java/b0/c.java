package b0;

import e.e;
import kotlin.jvm.internal.n;
import t1.s;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1810c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, Object obj, boolean z2) {
        super(0);
        this.f1808a = i4;
        this.f1810c = obj;
        this.f1809b = z2;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [kg.a, kotlin.jvm.internal.k] */
    @Override // kg.a
    public final Object invoke() {
        switch (this.f1808a) {
            case 0:
                ((kg.c) this.f1810c).invoke(Boolean.valueOf(!this.f1809b));
                break;
            case 1:
                e eVar = (e) this.f1810c;
                eVar.f18942a = this.f1809b;
                ?? r7 = eVar.f18944c;
                if (r7 != 0) {
                    r7.invoke();
                }
                break;
            default:
                s sVar = (s) this.f1810c;
                if (this.f1809b) {
                    sVar.clearFocus();
                } else {
                    sVar.requestFocus();
                }
                break;
        }
        return r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z2, s sVar) {
        super(0);
        this.f1808a = 2;
        this.f1809b = z2;
        this.f1810c = sVar;
    }
}
