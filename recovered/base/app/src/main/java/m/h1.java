package m;

import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends c1 implements d1 {
    public static final Method V;
    public xc.c U;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                V = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // m.d1
    public final void b(l.j jVar, MenuItem menuItem) {
        xc.c cVar = this.U;
        if (cVar != null) {
            cVar.b(jVar, menuItem);
        }
    }

    @Override // m.d1
    public final void h(l.j jVar, l.k kVar) {
        xc.c cVar = this.U;
        if (cVar != null) {
            cVar.h(jVar, kVar);
        }
    }
}
