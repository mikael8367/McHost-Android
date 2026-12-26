package p2;

import e3.e0;
import java.lang.reflect.Field;
import s1.b1;
import t1.s;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f29579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.a f29580c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(n nVar, androidx.compose.ui.node.a aVar, int i4) {
        super(1);
        this.f29578a = i4;
        this.f29579b = nVar;
        this.f29580c = aVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f29578a;
        r rVar = r.f34459a;
        androidx.compose.ui.node.a aVar = this.f29580c;
        n nVar = this.f29579b;
        switch (i4) {
            case 0:
                b1 b1Var = (b1) obj;
                s sVar = b1Var instanceof s ? (s) b1Var : null;
                if (sVar != null) {
                    sVar.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(nVar, aVar);
                    sVar.getAndroidViewsHandler$ui_release().addView(nVar);
                    sVar.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(aVar, nVar);
                    Field field = e0.f20544a;
                    nVar.setImportantForAccessibility(1);
                    e0.d(nVar, new t1.n(sVar, aVar, sVar));
                }
                if (nVar.getView().getParent() != nVar) {
                    nVar.addView(nVar.getView());
                }
                break;
            case 1:
                j.b(nVar, aVar);
                break;
            default:
                j.b(nVar, aVar);
                break;
        }
        return rVar;
    }
}
