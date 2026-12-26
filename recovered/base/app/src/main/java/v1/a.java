package v1;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import c1.d;
import kotlin.jvm.internal.m;
import s1.f0;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f34002a;

    public a(n nVar) {
        this.f34002a = nVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        n nVar = this.f34002a;
        nVar.getClass();
        m.c(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            kg.a aVar = (kg.a) nVar.f34145c;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (itemId == 1) {
            kg.a aVar2 = (kg.a) nVar.f34146d;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (itemId == 2) {
            kg.a aVar3 = (kg.a) nVar.f34147e;
            if (aVar3 != null) {
                aVar3.invoke();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            kg.a aVar4 = (kg.a) nVar.f34148f;
            if (aVar4 != null) {
                aVar4.invoke();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        n nVar = this.f34002a;
        nVar.getClass();
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (((kg.a) nVar.f34145c) != null) {
            n.i(1, menu);
        }
        if (((kg.a) nVar.f34146d) != null) {
            n.i(2, menu);
        }
        if (((kg.a) nVar.f34147e) != null) {
            n.i(3, menu);
        }
        if (((kg.a) nVar.f34148f) != null) {
            n.i(4, menu);
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ((f0) this.f34002a.f34143a).invoke();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        d dVar = (d) this.f34002a.f34144b;
        if (rect != null) {
            rect.set((int) dVar.f2942a, (int) dVar.f2943b, (int) dVar.f2944c, (int) dVar.f2945d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        n nVar = this.f34002a;
        nVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        n.j(menu, 1, (kg.a) nVar.f34145c);
        n.j(menu, 2, (kg.a) nVar.f34146d);
        n.j(menu, 3, (kg.a) nVar.f34147e);
        n.j(menu, 4, (kg.a) nVar.f34148f);
        return true;
    }
}
