package q2;

import af.x2;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.t0;
import cf.j3;
import cf.x5;
import com.fatfrog.mchost.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends d.p {
    public final o C;
    public final int D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.a f30299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f30300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f30301f;

    public s(kg.a aVar, p pVar, View view, m2.l lVar, m2.b bVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || pVar.f30297e) ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f30299d = aVar;
        this.f30300e = pVar;
        this.f30301f = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.D = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        x5.m(window, this.f30300e.f30297e);
        o oVar = new o(getContext(), window);
        oVar.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        oVar.setClipChildren(false);
        oVar.setElevation(bVar.W(f10));
        oVar.setOutlineProvider(new r(0));
        this.C = oVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(oVar);
        t0.l(oVar, t0.f(view));
        oVar.setTag(R.id.view_tree_view_model_store_owner, t0.g(view));
        j3.w(oVar, j3.k(view));
        d(this.f30299d, this.f30300e, lVar);
        x2.a(this.f18938c, this, new a(this, 1));
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof o) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    public final void d(kg.a aVar, p pVar, m2.l lVar) {
        Window window;
        this.f30299d = aVar;
        this.f30300e = pVar;
        z zVar = pVar.f30295c;
        boolean z2 = pVar.f30296d;
        boolean zB = k.b(this.f30301f);
        int iOrdinal = zVar.ordinal();
        int i4 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    throw new bb.m(false);
                }
                zB = false;
            }
        }
        Window window2 = getWindow();
        kotlin.jvm.internal.m.c(window2);
        window2.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = lVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 != 1) {
                throw new bb.m(false);
            }
            i4 = 1;
        }
        o oVar = this.C;
        oVar.setLayoutDirection(i4);
        if (z2 && !oVar.G && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        oVar.G = z2;
        if (Build.VERSION.SDK_INT < 31) {
            if (pVar.f30297e) {
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setSoftInputMode(this.D);
                    return;
                }
                return;
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.f30300e.f30294b) {
            this.f30299d.invoke();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
