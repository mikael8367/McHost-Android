package l;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j implements Menu {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f26159v = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f26161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q5.j f26164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f26165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f26166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f26168i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f26170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f26171m;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public k f26178t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26172n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26173o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26174p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26175q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f26176r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f26177s = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26179u = false;

    public j(Context context) {
        boolean zQ;
        boolean z2 = false;
        this.f26160a = context;
        Resources resources = context.getResources();
        this.f26161b = resources;
        this.f26165f = new ArrayList();
        this.f26166g = new ArrayList();
        this.f26167h = true;
        this.f26168i = new ArrayList();
        this.j = new ArrayList();
        this.f26169k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zQ = a3.e.q(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
                zQ = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zQ) {
                z2 = true;
            }
        }
        this.f26163d = z2;
    }

    public final k a(int i4, int i10, int i11, CharSequence charSequence) {
        int i12;
        int i13 = ((-65536) & i11) >> 16;
        if (i13 < 0 || i13 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i14 = (f26159v[i13] << 16) | (65535 & i11);
        k kVar = new k(this, i4, i10, i11, i14, charSequence);
        ArrayList arrayList = this.f26165f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((k) arrayList.get(size)).f26183d <= i14) {
                i12 = size + 1;
                arrayList.add(i12, kVar);
                o(true);
                return kVar;
            }
        }
        i12 = 0;
        arrayList.add(i12, kVar);
        o(true);
        return kVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i4, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        int i13;
        PackageManager packageManager = this.f26160a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i12 & 1) == 0) {
            removeGroup(i4);
        }
        for (int i14 = 0; i14 < size; i14++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i14);
            int i15 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i15 < 0 ? intent : intentArr[i15]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            k kVarA = a(i4, i10, i11, resolveInfo.loadLabel(packageManager));
            kVarA.setIcon(resolveInfo.loadIcon(packageManager));
            kVarA.f26186g = intent2;
            if (menuItemArr != null && (i13 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i13] = kVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(p pVar, Context context) {
        this.f26177s.add(new WeakReference(pVar));
        pVar.i(context, this);
        this.f26169k = true;
    }

    public final void c(boolean z2) {
        if (this.f26175q) {
            return;
        }
        this.f26175q = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                pVar.a(this, z2);
            }
        }
        this.f26175q = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        k kVar = this.f26178t;
        if (kVar != null) {
            d(kVar);
        }
        this.f26165f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f26170l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(k kVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
        boolean zK = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f26178t == kVar) {
            s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                p pVar = (p) weakReference.get();
                if (pVar != null) {
                    zK = pVar.k(kVar);
                    if (zK) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            r();
            if (zK) {
                this.f26178t = null;
            }
        }
        return zK;
    }

    public boolean e(j jVar, MenuItem menuItem) {
        m.m mVar;
        q5.j jVar2 = this.f26164e;
        return (jVar2 == null || (mVar = ((ActionMenuView) jVar2.f30337b).U) == null || !((Toolbar) ((q5.j) mVar).f30337b).f1068f0.a()) ? false : true;
    }

    public boolean f(k kVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
        boolean zB = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar != null) {
                zB = pVar.b(kVar);
                if (zB) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        r();
        if (zB) {
            this.f26178t = kVar;
        }
        return zB;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i4) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) arrayList.get(i10);
            if (kVar.f26180a == i4) {
                return kVar;
            }
            if (kVar.hasSubMenu() && (menuItemFindItem = kVar.f26193o.findItem(i4)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final k g(int i4, KeyEvent keyEvent) {
        ArrayList arrayList = this.f26176r;
        arrayList.clear();
        h(arrayList, i4, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (k) arrayList.get(0);
        }
        boolean zM = m();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) arrayList.get(i10);
            char c10 = zM ? kVar.j : kVar.f26187h;
            char[] cArr = keyData.meta;
            if ((c10 == cArr[0] && (metaState & 2) == 0) || ((c10 == cArr[2] && (metaState & 2) != 0) || (zM && c10 == '\b' && i4 == 67))) {
                return kVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i4) {
        return (MenuItem) this.f26165f.get(i4);
    }

    public final void h(List list, int i4, KeyEvent keyEvent) {
        boolean zM = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i4 == 67) {
            ArrayList arrayList = this.f26165f;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                k kVar = (k) arrayList.get(i10);
                if (kVar.hasSubMenu()) {
                    kVar.f26193o.h(list, i4, keyEvent);
                }
                char c10 = zM ? kVar.j : kVar.f26187h;
                if ((modifiers & 69647) == ((zM ? kVar.f26189k : kVar.f26188i) & 69647) && c10 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c10 == cArr[0] || c10 == cArr[2] || (zM && c10 == '\b' && i4 == 67)) && kVar.isEnabled()) {
                        list.add(kVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((k) arrayList.get(i4)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListK = k();
        if (this.f26169k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
            boolean zC = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                p pVar = (p) weakReference.get();
                if (pVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zC |= pVar.c();
                }
            }
            ArrayList arrayList = this.f26168i;
            ArrayList arrayList2 = this.j;
            if (zC) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListK.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k kVar = (k) arrayListK.get(i4);
                    if ((kVar.f26202x & 32) == 32) {
                        arrayList.add(kVar);
                    } else {
                        arrayList2.add(kVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.f26169k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i4, KeyEvent keyEvent) {
        return g(i4, keyEvent) != null;
    }

    public final ArrayList k() {
        boolean z2 = this.f26167h;
        ArrayList arrayList = this.f26166g;
        if (!z2) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f26165f;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            k kVar = (k) arrayList2.get(i4);
            if (kVar.isVisible()) {
                arrayList.add(kVar);
            }
        }
        this.f26167h = false;
        this.f26169k = true;
        return arrayList;
    }

    public boolean l() {
        return this.f26179u;
    }

    public boolean m() {
        return this.f26162c;
    }

    public boolean n() {
        return this.f26163d;
    }

    public final void o(boolean z2) {
        if (this.f26172n) {
            this.f26173o = true;
            if (z2) {
                this.f26174p = true;
                return;
            }
            return;
        }
        if (z2) {
            this.f26167h = true;
            this.f26169k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                pVar.f();
            }
        }
        r();
    }

    public final boolean p(MenuItem menuItem, l lVar, int i4) {
        boolean zExpandActionView;
        k kVar = (k) menuItem;
        boolean zJ = false;
        if (kVar == null || !kVar.isEnabled()) {
            return false;
        }
        j jVar = kVar.f26192n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = kVar.f26194p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(kVar)) && !jVar.e(jVar, kVar)) {
            Intent intent = kVar.f26186g;
            if (intent != null) {
                try {
                    jVar.f26160a.startActivity(intent);
                    zExpandActionView = true;
                } catch (ActivityNotFoundException e10) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
                    zExpandActionView = false;
                }
            }
            zExpandActionView = false;
        } else {
            zExpandActionView = true;
        }
        if ((kVar.f26203y & 8) != 0 && kVar.f26204z != null) {
            zExpandActionView |= kVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (kVar.hasSubMenu()) {
            if ((i4 & 4) == 0) {
                c(false);
            }
            if (!kVar.hasSubMenu()) {
                t tVar = new t(this.f26160a, this, kVar);
                kVar.f26193o = tVar;
                tVar.setHeaderTitle(kVar.f26184e);
            }
            t tVar2 = kVar.f26193o;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f26177s;
            if (!copyOnWriteArrayList.isEmpty()) {
                zJ = lVar != null ? lVar.j(tVar2) : false;
                for (WeakReference weakReference : copyOnWriteArrayList) {
                    p pVar = (p) weakReference.get();
                    if (pVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zJ) {
                        zJ = pVar.j(tVar2);
                    }
                }
            }
            zExpandActionView |= zJ;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i4 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i4, int i10) {
        return p(findItem(i4), null, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i4, KeyEvent keyEvent, int i10) {
        k kVarG = g(i4, keyEvent);
        boolean zP = kVarG != null ? p(kVarG, null, i10) : false;
        if ((i10 & 2) != 0) {
            c(true);
        }
        return zP;
    }

    public final void q(int i4, CharSequence charSequence, int i10, View view) {
        if (view != null) {
            this.f26171m = view;
            this.f26170l = null;
        } else {
            if (i4 > 0) {
                this.f26170l = this.f26161b.getText(i4);
            } else if (charSequence != null) {
                this.f26170l = charSequence;
            }
            if (i10 > 0) {
                this.f26160a.getDrawable(i10);
            }
        }
        o(false);
    }

    public final void r() {
        this.f26172n = false;
        if (this.f26173o) {
            this.f26173o = false;
            o(this.f26174p);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i4) {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (((k) arrayList.get(i11)).f26181b == i4) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            int size2 = arrayList.size() - i11;
            while (true) {
                int i12 = i10 + 1;
                if (i10 >= size2 || ((k) arrayList.get(i11)).f26181b != i4) {
                    break;
                }
                if (i11 >= 0 && i11 < arrayList.size()) {
                    arrayList.remove(i11);
                }
                i10 = i12;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i4) {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((k) arrayList.get(i10)).f26180a == i4) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i10);
        o(true);
    }

    public final void s() {
        if (this.f26172n) {
            return;
        }
        this.f26172n = true;
        this.f26173o = false;
        this.f26174p = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i4, boolean z2, boolean z8) {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) arrayList.get(i10);
            if (kVar.f26181b == i4) {
                kVar.f26202x = (kVar.f26202x & (-5)) | (z8 ? 4 : 0);
                kVar.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f26179u = z2;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i4, boolean z2) {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) arrayList.get(i10);
            if (kVar.f26181b == i4) {
                kVar.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i4, boolean z2) {
        ArrayList arrayList = this.f26165f;
        int size = arrayList.size();
        boolean z8 = false;
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = (k) arrayList.get(i10);
            if (kVar.f26181b == i4) {
                int i11 = kVar.f26202x;
                int i12 = (i11 & (-9)) | (z2 ? 0 : 8);
                kVar.f26202x = i12;
                if (i11 != i12) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f26162c = z2;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f26165f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4) {
        return a(0, 0, 0, this.f26161b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4) {
        return addSubMenu(0, 0, 0, this.f26161b.getString(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i10, int i11, CharSequence charSequence) {
        return a(i4, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i10, int i11, CharSequence charSequence) {
        k kVarA = a(i4, i10, i11, charSequence);
        t tVar = new t(this.f26160a, this, kVarA);
        kVarA.f26193o = tVar;
        tVar.setHeaderTitle(kVarA.f26184e);
        return tVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i10, int i11, int i12) {
        return a(i4, i10, i11, this.f26161b.getString(i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i10, int i11, int i12) {
        return addSubMenu(i4, i10, i11, this.f26161b.getString(i12));
    }

    public j j() {
        return this;
    }
}
