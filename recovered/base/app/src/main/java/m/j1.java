package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.fatfrog.mchost.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static j1 f27908g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f27910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f27911b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f27912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v7.n f27914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f27907f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i1 f27909h = new i1(6);

    public static synchronized j1 b() {
        try {
            if (f27908g == null) {
                f27908g = new j1();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f27908g;
    }

    public static synchronized PorterDuffColorFilter e(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        i1 i1Var = f27909h;
        i1Var.getClass();
        int i10 = (31 + i4) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) i1Var.c(Integer.valueOf(mode.hashCode() + i10));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i4, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i4) {
        Drawable drawableNewDrawable;
        Object obj;
        if (this.f27912c == null) {
            this.f27912c = new TypedValue();
        }
        TypedValue typedValue = this.f27912c;
        context.getResources().getValue(i4, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            q.j jVar = (q.j) this.f27911b.get(context);
            drawableNewDrawable = null;
            if (jVar != null) {
                int iB = r.a.b(jVar.f30075b, jVar.f30077d, j);
                if (iB < 0 || (obj = jVar.f30076c[iB]) == q.k.f30078a) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        int iB2 = r.a.b(jVar.f30075b, jVar.f30077d, j);
                        if (iB2 >= 0) {
                            Object[] objArr = jVar.f30076c;
                            Object obj2 = objArr[iB2];
                            Object obj3 = q.k.f30078a;
                            if (obj2 != obj3) {
                                objArr[iB2] = obj3;
                                jVar.f30074a = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableN = null;
        if (this.f27914e != null) {
            if (i4 == R.drawable.abc_cab_background_top_material) {
                layerDrawableN = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131230737)});
            } else if (i4 == R.drawable.abc_ratingbar_material) {
                layerDrawableN = v7.n.n(this, context, R.dimen.abc_star_big);
            } else if (i4 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableN = v7.n.n(this, context, R.dimen.abc_star_medium);
            } else if (i4 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableN = v7.n.n(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableN == null) {
            return layerDrawableN;
        }
        layerDrawableN.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableN.getConstantState();
                if (constantState2 != null) {
                    q.j jVar2 = (q.j) this.f27911b.get(context);
                    if (jVar2 == null) {
                        jVar2 = new q.j((Object) null);
                        this.f27911b.put(context, jVar2);
                    }
                    jVar2.c(j, new WeakReference(constantState2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return layerDrawableN;
    }

    public final synchronized Drawable c(Context context, int i4) {
        return d(context, i4);
    }

    public final synchronized Drawable d(Context context, int i4) {
        Drawable drawableA;
        try {
            if (!this.f27913d) {
                this.f27913d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof n5.a) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f27913d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i4);
            if (drawableA == null) {
                drawableA = context.getDrawable(i4);
            }
            if (drawableA != null) {
                drawableA = g(context, i4, drawableA);
            }
            if (drawableA != null) {
                k0.a(drawableA);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i4) {
        ColorStateList colorStateList;
        q.v vVar;
        WeakHashMap weakHashMap = this.f27910a;
        ColorStateList colorStateListO = null;
        colorStateList = (weakHashMap == null || (vVar = (q.v) weakHashMap.get(context)) == null) ? null : (ColorStateList) vVar.d(i4);
        if (colorStateList == null) {
            v7.n nVar = this.f27914e;
            if (nVar != null) {
                colorStateListO = nVar.o(context, i4);
            }
            if (colorStateListO != null) {
                if (this.f27910a == null) {
                    this.f27910a = new WeakHashMap();
                }
                q.v vVar2 = (q.v) this.f27910a.get(context);
                if (vVar2 == null) {
                    vVar2 = new q.v(0);
                    this.f27910a.put(context, vVar2);
                }
                vVar2.b(i4, colorStateListO);
            }
            colorStateList = colorStateListO;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Drawable g(Context context, int i4, Drawable drawable) {
        int i10;
        int iRound;
        Drawable drawableMutate;
        int iC;
        ColorStateList colorStateListF = f(context, i4);
        if (colorStateListF != null) {
            Drawable drawableMutate2 = drawable.mutate();
            drawableMutate2.setTintList(colorStateListF);
            PorterDuff.Mode mode = null;
            if (this.f27914e != null && i4 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
            return drawableMutate2;
        }
        if (this.f27914e != null) {
            if (i4 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC2 = o1.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = o.f27939b;
                v7.n.q(drawableFindDrawableByLayerId, iC2, mode2);
                v7.n.q(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), o1.c(context, R.attr.colorControlNormal), mode2);
                v7.n.q(layerDrawable.findDrawableByLayerId(android.R.id.progress), o1.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i4 == R.drawable.abc_ratingbar_material || i4 == R.drawable.abc_ratingbar_indicator_material || i4 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = o1.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = o.f27939b;
                v7.n.q(drawableFindDrawableByLayerId2, iB, mode3);
                v7.n.q(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), o1.c(context, R.attr.colorControlActivated), mode3);
                v7.n.q(layerDrawable2.findDrawableByLayerId(android.R.id.progress), o1.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        v7.n nVar = this.f27914e;
        if (nVar != null) {
            PorterDuff.Mode mode4 = o.f27939b;
            boolean z2 = true;
            if (v7.n.k((int[]) nVar.f34143a, i4)) {
                i10 = R.attr.colorControlNormal;
            } else if (v7.n.k((int[]) nVar.f34145c, i4)) {
                i10 = R.attr.colorControlActivated;
            } else {
                if (v7.n.k((int[]) nVar.f34146d, i4)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i4 == 2131230757) {
                        iRound = Math.round(40.8f);
                        i10 = 16842800;
                    } else if (i4 != R.drawable.abc_dialog_material_background) {
                        z2 = false;
                        i10 = 0;
                    }
                    if (z2) {
                        drawableMutate = drawable.mutate();
                        iC = o1.c(context, i10);
                        synchronized (o.class) {
                            PorterDuffColorFilter porterDuffColorFilterE = e(iC, mode4);
                        }
                        drawableMutate.setColorFilter(porterDuffColorFilterE);
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                    }
                }
                i10 = 16842801;
            }
            iRound = -1;
            if (z2) {
                drawableMutate = drawable.mutate();
                iC = o1.c(context, i10);
                synchronized (o.class) {
                    PorterDuffColorFilter porterDuffColorFilterE2 = e(iC, mode4);
                    drawableMutate.setColorFilter(porterDuffColorFilterE2);
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                }
            }
        }
        return drawable;
    }
}
