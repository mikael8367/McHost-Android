package l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends j implements SubMenu {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j f26222w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final k f26223x;

    public t(Context context, j jVar, k kVar) {
        super(context);
        this.f26222w = jVar;
        this.f26223x = kVar;
    }

    @Override // l.j
    public final boolean d(k kVar) {
        return this.f26222w.d(kVar);
    }

    @Override // l.j
    public final boolean e(j jVar, MenuItem menuItem) {
        return super.e(jVar, menuItem) || this.f26222w.e(jVar, menuItem);
    }

    @Override // l.j
    public final boolean f(k kVar) {
        return this.f26222w.f(kVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f26223x;
    }

    @Override // l.j
    public final j j() {
        return this.f26222w.j();
    }

    @Override // l.j
    public final boolean l() {
        return this.f26222w.l();
    }

    @Override // l.j
    public final boolean m() {
        return this.f26222w.m();
    }

    @Override // l.j
    public final boolean n() {
        return this.f26222w.n();
    }

    @Override // l.j, android.view.Menu
    public final void setGroupDividerEnabled(boolean z2) {
        this.f26222w.setGroupDividerEnabled(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f26223x.setIcon(drawable);
        return this;
    }

    @Override // l.j, android.view.Menu
    public final void setQwertyMode(boolean z2) {
        this.f26222w.setQwertyMode(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i4) {
        q(0, null, i4, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i4) {
        q(i4, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i4) {
        this.f26223x.setIcon(i4);
        return this;
    }
}
