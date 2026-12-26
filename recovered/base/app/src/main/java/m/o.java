package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f27939b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o f27940c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f27941a;

    public static synchronized void b() {
        if (f27940c == null) {
            o oVar = new o();
            f27940c = oVar;
            oVar.f27941a = j1.b();
            j1 j1Var = f27940c.f27941a;
            v7.n nVar = new v7.n();
            nVar.f34143a = new int[]{2131230796, 2131230794, 2131230720};
            nVar.f34144b = new int[]{2131230744, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            nVar.f34145c = new int[]{2131230793, 2131230795, 2131230737, R.drawable.abc_text_cursor_material, 2131230790, 2131230791, 2131230792};
            nVar.f34146d = new int[]{2131230769, R.drawable.abc_cab_background_internal_bg, 2131230768};
            nVar.f34147e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
            nVar.f34148f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
            synchronized (j1Var) {
                j1Var.f27914e = nVar;
            }
        }
    }

    public static void c(Drawable drawable, q1 q1Var, int[] iArr) {
        PorterDuff.Mode mode = j1.f27907f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = q1Var.f27967d;
        if (!z2 && !q1Var.f27966c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z2 ? q1Var.f27964a : null;
        PorterDuff.Mode mode2 = q1Var.f27966c ? q1Var.f27965b : j1.f27907f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = j1.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable a(Context context, int i4) {
        return this.f27941a.c(context, i4);
    }
}
