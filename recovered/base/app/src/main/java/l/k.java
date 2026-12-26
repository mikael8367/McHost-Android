package l;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import cf.x5;
import com.google.protobuf.CodedOutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements MenuItem {
    public MenuItem.OnActionExpandListener A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f26184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f26185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f26186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f26187h;
    public char j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f26190l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f26192n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f26193o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f26194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f26195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f26196r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f26204z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26188i = CodedOutputStream.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26189k = CodedOutputStream.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26191m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f26197s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f26198t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26199u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f26200v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f26201w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f26202x = 16;
    public boolean B = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26203y = 0;

    public k(j jVar, int i4, int i10, int i11, int i12, CharSequence charSequence) {
        this.f26192n = jVar;
        this.f26180a = i10;
        this.f26181b = i4;
        this.f26182c = i11;
        this.f26183d = i12;
        this.f26184e = charSequence;
    }

    public static void a(int i4, int i10, String str, StringBuilder sb2) {
        if ((i4 & i10) == i10) {
            sb2.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f26201w && (this.f26199u || this.f26200v)) {
            drawable = drawable.mutate();
            if (this.f26199u) {
                drawable.setTintList(this.f26197s);
            }
            if (this.f26200v) {
                drawable.setTintMode(this.f26198t);
            }
            this.f26201w = false;
        }
        return drawable;
    }

    public final k c(CharSequence charSequence) {
        this.f26195q = charSequence;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f26203y & 8) == 0) {
            return false;
        }
        if (this.f26204z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f26192n.d(this);
        }
        return false;
    }

    public final void d(boolean z2) {
        if (z2) {
            this.f26202x |= 32;
        } else {
            this.f26202x &= -33;
        }
    }

    public final k e(CharSequence charSequence) {
        this.f26196r = charSequence;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.f26203y & 8) == 0 || this.f26204z == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f26192n.f(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f26204z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f26189k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f26195q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f26181b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f26190l;
        if (drawable != null) {
            return b(drawable);
        }
        int i4 = this.f26191m;
        if (i4 == 0) {
            return null;
        }
        Drawable drawableG = x5.g(this.f26192n.f26160a, i4);
        this.f26191m = 0;
        this.f26190l = drawableG;
        return b(drawableG);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f26197s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f26198t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f26186g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f26180a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f26188i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f26187h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f26182c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f26193o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f26184e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f26185f;
        return charSequence != null ? charSequence : this.f26184e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f26196r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f26193o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f26202x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f26202x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f26202x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f26202x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i4;
        this.f26204z = view;
        if (view != null && view.getId() == -1 && (i4 = this.f26180a) > 0) {
            view.setId(i4);
        }
        j jVar = this.f26192n;
        jVar.f26169k = true;
        jVar.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.j == c10) {
            return this;
        }
        this.j = Character.toLowerCase(c10);
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        int i4 = this.f26202x;
        int i10 = (z2 ? 1 : 0) | (i4 & (-2));
        this.f26202x = i10;
        if (i4 != i10) {
            this.f26192n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        int i4 = this.f26202x;
        int i10 = i4 & 4;
        j jVar = this.f26192n;
        if (i10 == 0) {
            int i11 = (i4 & (-3)) | (z2 ? 2 : 0);
            this.f26202x = i11;
            if (i4 != i11) {
                jVar.o(false);
            }
            return this;
        }
        ArrayList arrayList = jVar.f26165f;
        int size = arrayList.size();
        jVar.s();
        for (int i12 = 0; i12 < size; i12++) {
            k kVar = (k) arrayList.get(i12);
            if (kVar.f26181b == this.f26181b && (kVar.f26202x & 4) != 0 && kVar.isCheckable()) {
                boolean z8 = kVar == this;
                int i13 = kVar.f26202x;
                int i14 = (z8 ? 2 : 0) | (i13 & (-3));
                kVar.f26202x = i14;
                if (i13 != i14) {
                    kVar.f26192n.o(false);
                }
            }
        }
        jVar.r();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f26202x |= 16;
        } else {
            this.f26202x &= -17;
        }
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f26191m = 0;
        this.f26190l = drawable;
        this.f26201w = true;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f26197s = colorStateList;
        this.f26199u = true;
        this.f26201w = true;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f26198t = mode;
        this.f26200v = true;
        this.f26201w = true;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f26186g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.f26187h == c10) {
            return this;
        }
        this.f26187h = c10;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f26194p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f26187h = c10;
        this.j = Character.toLowerCase(c11);
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i4) {
        int i10 = i4 & 3;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f26203y = i4;
        j jVar = this.f26192n;
        jVar.f26169k = true;
        jVar.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f26184e = charSequence;
        this.f26192n.o(false);
        t tVar = this.f26193o;
        if (tVar != null) {
            tVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f26185f = charSequence;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        int i4 = this.f26202x;
        int i10 = (z2 ? 0 : 8) | (i4 & (-9));
        this.f26202x = i10;
        if (i4 != i10) {
            j jVar = this.f26192n;
            jVar.f26167h = true;
            jVar.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f26184e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i4) {
        if (this.j == c10 && this.f26189k == i4) {
            return this;
        }
        this.j = Character.toLowerCase(c10);
        this.f26189k = KeyEvent.normalizeMetaState(i4);
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i4) {
        if (this.f26187h == c10 && this.f26188i == i4) {
            return this;
        }
        this.f26187h = c10;
        this.f26188i = KeyEvent.normalizeMetaState(i4);
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i4, int i10) {
        this.f26187h = c10;
        this.f26188i = KeyEvent.normalizeMetaState(i4);
        this.j = Character.toLowerCase(c11);
        this.f26189k = KeyEvent.normalizeMetaState(i10);
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f26190l = null;
        this.f26191m = i4;
        this.f26201w = true;
        this.f26192n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        setTitle(this.f26192n.f26160a.getString(i4));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        int i10;
        j jVar = this.f26192n;
        Context context = jVar.f26160a;
        View viewInflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) new LinearLayout(context), false);
        this.f26204z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i10 = this.f26180a) > 0) {
            viewInflate.setId(i10);
        }
        jVar.f26169k = true;
        jVar.o(true);
        return this;
    }
}
