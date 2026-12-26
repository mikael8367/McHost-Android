package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import l.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public CharSequence A;
    public final /* synthetic */ c D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f25134a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25142i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f25143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f25144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25145m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f25146n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f25148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f25149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f25151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f25152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f25153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f25154v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25155w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f25156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f25157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f25158z;
    public ColorStateList B = null;
    public PorterDuff.Mode C = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25135b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25136c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25137d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25138e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25139f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25140g = true;

    public b(c cVar, Menu menu) {
        this.D = cVar;
        this.f25134a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.D.f25163c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e10) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        c cVar = this.D;
        Context context = cVar.f25163c;
        boolean z2 = false;
        menuItem.setChecked(this.f25151s).setVisible(this.f25152t).setEnabled(this.f25153u).setCheckable(this.f25150r >= 1).setTitleCondensed(this.f25144l).setIcon(this.f25145m);
        int i4 = this.f25154v;
        if (i4 >= 0) {
            menuItem.setShowAsAction(i4);
        }
        if (this.f25157y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (cVar.f25164d == null) {
                cVar.f25164d = c.a(context);
            }
            Object obj = cVar.f25164d;
            String str = this.f25157y;
            a aVar = new a();
            aVar.f25132a = obj;
            Class<?> cls = obj.getClass();
            try {
                aVar.f25133b = cls.getMethod(str, a.f25131c);
                menuItem.setOnMenuItemClickListener(aVar);
            } catch (Exception e10) {
                StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbO.append(cls.getName());
                InflateException inflateException = new InflateException(sbO.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }
        if (this.f25150r >= 2 && (menuItem instanceof k)) {
            k kVar = (k) menuItem;
            kVar.f26202x = (kVar.f26202x & (-5)) | 4;
        }
        String str2 = this.f25156x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, c.f25159e, cVar.f25161a));
            z2 = true;
        }
        int i10 = this.f25155w;
        if (i10 > 0) {
            if (z2) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        CharSequence charSequence = this.f25158z;
        boolean z8 = menuItem instanceof k;
        if (z8) {
            ((k) menuItem).c(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.A;
        if (z8) {
            ((k) menuItem).e(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c10 = this.f25146n;
        int i11 = this.f25147o;
        if (z8) {
            ((k) menuItem).setAlphabeticShortcut(c10, i11);
        } else {
            menuItem.setAlphabeticShortcut(c10, i11);
        }
        char c11 = this.f25148p;
        int i12 = this.f25149q;
        if (z8) {
            ((k) menuItem).setNumericShortcut(c11, i12);
        } else {
            menuItem.setNumericShortcut(c11, i12);
        }
        PorterDuff.Mode mode = this.C;
        if (mode != null) {
            if (z8) {
                ((k) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.B;
        if (colorStateList != null) {
            if (z8) {
                ((k) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
