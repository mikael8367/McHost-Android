package s4;

import r4.v;
import s.c0;
import s.d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f31958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f31959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f31960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(i iVar, kg.c cVar, kg.c cVar2, int i4) {
        super(1);
        this.f31957a = i4;
        this.f31958b = iVar;
        this.f31959c = cVar;
        this.f31960d = cVar2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f31957a;
        kg.c cVar = this.f31960d;
        kg.c cVar2 = this.f31959c;
        i iVar = this.f31958b;
        switch (i4) {
            case 0:
                s.l lVar = (s.l) obj;
                v vVar = ((r4.k) lVar.c()).f31339b;
                kotlin.jvm.internal.m.d(vVar, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar = (h) vVar;
                if (((Boolean) iVar.f31943c.getValue()).booleanValue()) {
                    int i10 = v.D;
                    for (v vVar2 : r4.g.c(hVar)) {
                    }
                    return (c0) cVar2.invoke(lVar);
                }
                int i11 = v.D;
                for (v vVar3 : r4.g.c(hVar)) {
                }
                return (c0) cVar.invoke(lVar);
            default:
                s.l lVar2 = (s.l) obj;
                v vVar4 = ((r4.k) lVar2.a()).f31339b;
                kotlin.jvm.internal.m.d(vVar4, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar2 = (h) vVar4;
                if (((Boolean) iVar.f31943c.getValue()).booleanValue()) {
                    int i12 = v.D;
                    for (v vVar5 : r4.g.c(hVar2)) {
                    }
                    return (d0) cVar2.invoke(lVar2);
                }
                int i13 = v.D;
                for (v vVar6 : r4.g.c(hVar2)) {
                }
                return (d0) cVar.invoke(lVar2);
        }
    }
}
