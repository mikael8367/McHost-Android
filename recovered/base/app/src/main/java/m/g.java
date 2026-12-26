package m;

import android.content.Context;
import android.view.View;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends l.n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f27885l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f27886m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Context context, l.j jVar2, View view) {
        super(context, jVar2, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f27886m = jVar;
        this.f26212f = 8388613;
        xc.c cVar = jVar.R;
        this.f26214h = cVar;
        l.l lVar = this.f26215i;
        if (lVar != null) {
            lVar.h(cVar);
        }
    }

    @Override // l.n
    public final void c() {
        switch (this.f27885l) {
            case 0:
                j jVar = this.f27886m;
                jVar.O = null;
                jVar.getClass();
                super.c();
                break;
            default:
                j jVar2 = this.f27886m;
                l.j jVar3 = jVar2.f27903c;
                if (jVar3 != null) {
                    jVar3.c(true);
                }
                jVar2.N = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Context context, l.t tVar, View view) {
        super(context, tVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f27886m = jVar;
        if ((tVar.f26223x.f26202x & 32) != 32) {
            View view2 = jVar.D;
            this.f26211e = view2 == null ? jVar.C : view2;
        }
        xc.c cVar = jVar.R;
        this.f26214h = cVar;
        l.l lVar = this.f26215i;
        if (lVar != null) {
            lVar.h(cVar);
        }
    }
}
