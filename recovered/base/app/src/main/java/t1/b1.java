package t1;

import com.mcdroid.MainActivity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends a {
    public final l0.a1 E;
    public boolean F;

    public b1(MainActivity mainActivity) {
        super(mainActivity);
        this.E = l0.p.M(null, l0.o0.f26392e);
    }

    @Override // t1.a
    public final void a(int i4, l0.o oVar) throws Throwable {
        oVar.X(420213850);
        kg.e eVar = (kg.e) this.E.getValue();
        if (eVar != null) {
            eVar.invoke(oVar, 0);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.s(this, i4, 15);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return b1.class.getName();
    }

    @Override // t1.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.F;
    }

    public final void setContent(kg.e eVar) {
        this.F = true;
        this.E.setValue(eVar);
        if (isAttachedToWindow()) {
            if (this.f32508d == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            d();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
