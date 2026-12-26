package m;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f28009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f28011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f28012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f28013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f28014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f28016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f28017i;
    public CharSequence j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f28018k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28019l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f28020m;

    public final void a(int i4) {
        View view;
        Toolbar toolbar = this.f28009a;
        int i10 = this.f28010b ^ i4;
        this.f28010b = i4;
        if (i10 != 0) {
            if ((i10 & 4) != 0) {
                if ((i4 & 4) != 0) {
                    b();
                }
                if ((this.f28010b & 4) != 0) {
                    Drawable drawable = this.f28014f;
                    if (drawable == null) {
                        drawable = this.f28020m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i10 & 3) != 0) {
                c();
            }
            if ((i10 & 8) != 0) {
                if ((i4 & 8) != 0) {
                    toolbar.setTitle(this.f28016h);
                    toolbar.setSubtitle(this.f28017i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.f28011c) == null) {
                return;
            }
            if ((i4 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        Toolbar toolbar = this.f28009a;
        if ((this.f28010b & 4) != 0) {
            if (TextUtils.isEmpty(this.j)) {
                toolbar.setNavigationContentDescription(this.f28019l);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i4 = this.f28010b;
        if ((i4 & 2) == 0) {
            drawable = null;
        } else if ((i4 & 1) == 0 || (drawable = this.f28013e) == null) {
            drawable = this.f28012d;
        }
        this.f28009a.setLogo(drawable);
    }
}
