package y;

import cf.jg;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z.s f36284b;

    public /* synthetic */ h(z.s sVar, int i4) {
        this.f36283a = i4;
        this.f36284b = sVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f36283a) {
            case 0:
                Object obj3 = ((r) obj).j;
                z.s sVar = this.f36284b;
                return jg.i(Integer.valueOf(sVar.a(obj3)), Integer.valueOf(sVar.a(((r) obj2).j)));
            default:
                Object obj4 = ((r) obj2).j;
                z.s sVar2 = this.f36284b;
                return jg.i(Integer.valueOf(sVar2.a(obj4)), Integer.valueOf(sVar2.a(((r) obj).j)));
        }
    }
}
