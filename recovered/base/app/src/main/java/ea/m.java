package ea;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.l1;
import androidx.lifecycle.a0;
import androidx.room.n0;
import cf.x5;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.yo0;
import com.google.android.play.core.hsdp.service.HsdpLoadingPanelContainer;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.unity3d.services.UnityAdsConstants;
import d1.c0;
import d1.h0;
import java.util.HashMap;
import java.util.Map;
import t1.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f20796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f20798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f20799h;

    public m(Context context, s9.c cVar, s9.c cVar2, boolean z2, boolean z8, boolean z10) {
        boolean z11 = false;
        if (z10 && (context instanceof Activity)) {
            z11 = true;
        }
        k9.e eVar = context instanceof Activity ? new k9.e((Activity) context) : null;
        this.f20799h = null;
        this.f20795d = context;
        this.f20796e = cVar;
        this.f20797f = cVar2;
        this.f20792a = z2;
        this.f20793b = z8;
        this.f20794c = z11;
        this.f20798g = eVar;
    }

    public static void h(String str, n6.a aVar, HashMap map, v vVar, Activity activity) {
        int iU = l1.u(activity, activity.getResources().getConfiguration().screenWidthDp);
        int iW = l1.w(activity);
        x xVar = (x) vVar;
        Activity activity2 = xVar.f20831b;
        String packageName = activity2.getPackageName();
        IBinder windowToken = activity2.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            throw new IllegalStateException("Window token is null, cannot open HPOA service.");
        }
        w wVar = new w(xVar, str, packageName, windowToken, iU, iW, aVar, map);
        t tVar = xVar.f20830a;
        if (tVar == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("callerId", packageName);
        bundle.putBinder("windowToken", windowToken);
        tVar.a(new n0(7, xVar, bundle, wVar));
    }

    public float[] a(Object obj) {
        float[] fArrA = (float[]) this.f20799h;
        if (fArrA == null) {
            fArrA = c0.a();
            this.f20799h = fArrA;
        }
        if (this.f20793b) {
            this.f20794c = f0.s(b(obj), fArrA);
            this.f20793b = false;
        }
        if (this.f20794c) {
            return fArrA;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kg.e, kotlin.jvm.internal.n] */
    public float[] b(Object obj) {
        float[] fArrA = (float[]) this.f20798g;
        if (fArrA == null) {
            fArrA = c0.a();
            this.f20798g = fArrA;
        }
        if (!this.f20792a) {
            return fArrA;
        }
        Matrix matrix = (Matrix) this.f20796e;
        if (matrix == null) {
            matrix = new Matrix();
            this.f20796e = matrix;
        }
        ((kotlin.jvm.internal.n) this.f20795d).invoke(obj, matrix);
        Matrix matrix2 = (Matrix) this.f20797f;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            h0.s(matrix, fArrA);
            this.f20796e = matrix2;
            this.f20797f = matrix;
        }
        this.f20792a = false;
        return fArrA;
    }

    public void c(String str) {
        f fVar = (f) ((y) ((s9.c) this.f20797f).zza());
        if (((o) fVar.f20774c.get(str)) == null) {
            Log.w("HsdpClientImpl", "No active overlay for target package: " + str + ". Please call show() first.");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("callingPackage", fVar.f20772a.getPackageName());
            bundle.putString("targetPackage", str);
            bundle.putString("sdkVersion", "2.0.0");
            bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
            fVar.f20773b.a(new yo0(22, fVar, bundle));
        }
        f();
    }

    public void d() {
        this.f20792a = true;
        this.f20793b = true;
    }

    public void e(String str, String str2, n6.a aVar, HashMap map, boolean z2) throws PackageManager.NameNotFoundException {
        s9.c cVar = (s9.c) this.f20796e;
        Context context = (Context) this.f20795d;
        Intent intentR = we.c.r(str, str2, context.getPackageName(), map);
        if (!this.f20793b) {
            Activity activity = (Activity) context;
            if (((k9.e) this.f20798g) == null) {
                throw new IllegalStateException("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
            }
            intentR.addFlags(536870912);
            intentR.addFlags(262144);
            if (activity.getPackageManager().resolveActivity(intentR, 65536) != null) {
                g();
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
                activity.startActivityForResult(intentR, 0);
                h(str, aVar, map, (v) cVar.zza(), activity);
                return;
            }
            if (!this.f20792a) {
                activity.startActivityForResult(we.c.n(str, str2, map), 0);
                return;
            } else {
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
                h(str, aVar, map, (v) cVar.zza(), activity);
                return;
            }
        }
        Uri data = intentR.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString("errorMessage", "Deeplink URL is null.");
            aVar.r(bundle);
            return;
        }
        String string = data.toString();
        if (context instanceof Activity) {
            s9.c cVar2 = (s9.c) this.f20797f;
            Activity activity2 = (Activity) context;
            IInterface iInterface = (da.g) ((f) ((y) cVar2.zza())).f20773b.f20820k;
            if (iInterface == null || !((th) iInterface).f13255b.isBinderAlive()) {
                g();
            }
            ((f) ((y) cVar2.zza())).a(str, string, activity2.getWindow().getDecorView().getWindowToken(), l1.u(activity2, activity2.getResources().getConfiguration().screenWidthDp), l1.w(activity2), z2, !this.f20794c ? new i(this, aVar, activity2, str, str2, map) : new k(this, aVar, activity2, str, str2, map));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra("referrer", str2);
        intent.putExtra("auto_trigger", z2);
        intent.putExtra("deeplink_url", string);
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtra("extra_query_params_bundle", bundle2);
        intent.addFlags(262144);
        intent.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        context.startActivity(intent);
    }

    public void f() {
        if (this.f20794c) {
            Context context = (Context) this.f20795d;
            k9.e eVar = (k9.e) this.f20798g;
            Activity activity = (Activity) context;
            if (eVar == null) {
                throw new IllegalStateException("hsdpLoadingPanel cannot be null when loading panel is enabled.");
            }
            eVar.t();
            if (((h) this.f20799h) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks((h) this.f20799h);
                this.f20799h = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    public void g() throws PackageManager.NameNotFoundException {
        Resources resourcesForApplication;
        Drawable drawable;
        boolean z2;
        int i4;
        if (this.f20794c) {
            Context context = (Context) this.f20795d;
            k9.e eVar = (k9.e) this.f20798g;
            Activity activity = (Activity) context;
            if (eVar == null) {
                throw new IllegalStateException("hsdpLoadingPanel cannot be null when enabling loading panel.");
            }
            if (((View) eVar.f25508d) == null) {
                if (((h) this.f20799h) != null) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks((h) this.f20799h);
                }
                this.f20799h = new h(this, activity);
                activity.getApplication().registerActivityLifecycleCallbacks((h) this.f20799h);
                Activity activity2 = (Activity) eVar.f25506b;
                Log.i("HsdpLoadingPanel", "try to showLoading");
                if (((View) eVar.f25508d) != null) {
                    return;
                }
                Log.i("HsdpLoadingPanel", "showLoading");
                View viewInflate = LayoutInflater.from(activity2).inflate(R.layout.sdk_loading_panel, (ViewGroup) null);
                if (viewInflate == null) {
                    Log.e("HsdpLoadingPanel", "Failed to inflate loading panel layout.");
                    return;
                }
                eVar.f25508d = viewInflate;
                ((HsdpLoadingPanelContainer) viewInflate).setOnConfigurationChangedListener(new a0(eVar, 6));
                View viewFindViewById = viewInflate.findViewById(R.id.hsdp_service_prism_with_loading_indicator);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                try {
                    resourcesForApplication = activity2.getPackageManager().getResourcesForApplication("com.android.vending");
                } catch (Exception e10) {
                    Log.e("HsdpLoadingPanel", "Error getting resources for com.android.vending", e10);
                    resourcesForApplication = null;
                }
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.play_prism);
                if (imageView != null) {
                    if (resourcesForApplication != null) {
                        try {
                            int identifier = resourcesForApplication.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");
                            if (identifier != 0) {
                                imageView.setImageDrawable(resourcesForApplication.getDrawable(identifier, activity2.getTheme()));
                                Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon as drawable from com.android.vending.");
                            } else {
                                try {
                                    imageView.setImageResource(R.drawable.logo_play_prism_24dp);
                                    Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                                } catch (RuntimeException e11) {
                                    Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from local resources.", e11);
                                    Log.e("HsdpLoadingPanel", "Failed to load Play Prism icon.");
                                    eVar.f25508d = null;
                                    return;
                                }
                            }
                        } catch (RuntimeException e12) {
                            Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from com.android.vending.", e12);
                        }
                    } else {
                        imageView.setImageResource(R.drawable.logo_play_prism_24dp);
                        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                    }
                }
                ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.sdk_dismiss_button);
                if (imageButton != null) {
                    int color = activity2.getColor(eVar.v() ? R.color.dismiss_icon_grey_500 : R.color.dismiss_icon_grey_700);
                    if (resourcesForApplication != null) {
                        try {
                            int identifier2 = resourcesForApplication.getIdentifier(eVar.v() ? "grey_500" : "grey_700", "color", "com.android.vending");
                            if (identifier2 != 0) {
                                color = resourcesForApplication.getColor(identifier2, activity2.getTheme());
                            } else {
                                Log.w("HsdpLoadingPanel", "Could not load grey_500/grey_700 color from com.android.vending, falling back to local resources.");
                            }
                            int identifier3 = resourcesForApplication.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");
                            if (identifier3 != 0) {
                                drawable = resourcesForApplication.getDrawable(identifier3, activity2.getTheme());
                                z2 = true;
                                i4 = color;
                            } else {
                                Log.w("HsdpLoadingPanel", "Drawable resource 'gs_close_rond100_vd_theme_24' not found in com.android.vending");
                                i4 = color;
                                drawable = null;
                                z2 = false;
                            }
                        } catch (RuntimeException e13) {
                            Log.e("HsdpLoadingPanel", "Error loading dismiss icon from com.android.vending.", e13);
                        }
                    } else {
                        i4 = color;
                        drawable = null;
                        z2 = false;
                    }
                    if (drawable == null) {
                        drawable = x5.g(activity2, android.R.drawable.ic_menu_close_clear_cancel);
                        z2 = false;
                    }
                    if (drawable == null) {
                        Log.e("HsdpLoadingPanel", "Failed to load dismiss button.");
                        eVar.f25508d = null;
                        return;
                    } else {
                        drawable.setTint(i4);
                        imageButton.setImageDrawable(drawable);
                        imageButton.setOnClickListener(new n(eVar));
                        Log.i("HsdpLoadingPanel", "Successfully loaded and tinted dismiss icon from ".concat(true != z2 ? "local resources." : "com.android.vending."));
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.content_frame);
                if (frameLayout == null) {
                    Log.e("HsdpLoadingPanel", "content_frame not found in the layout.");
                } else {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadii(new float[]{l1.u(activity2, 28), l1.u(activity2, 28), l1.u(activity2, 28), l1.u(activity2, 28), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
                    gradientDrawable.setColor(activity2.getColor(eVar.v() ? R.color.background_dark : R.color.background_light));
                    frameLayout.setBackground(gradientDrawable);
                    frameLayout.setClipToOutline(true);
                }
                View viewFindViewById2 = viewInflate.findViewById(R.id.placeholder_loading);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
                try {
                    int iW = l1.w(activity2);
                    int dimensionPixelSize = activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);
                    layoutParams.height = Math.min(activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (l1.w(activity2) * 0.6f));
                    if (activity2.getResources().getConfiguration().screenWidthDp > 640) {
                        layoutParams.width = l1.u(activity2, 640);
                    }
                    layoutParams.gravity = 81;
                    Log.i("HsdpLoadingPanel", "screenHeight: " + iW + ", loadingUiHeight: " + dimensionPixelSize + ", wmParams.y: " + layoutParams.y);
                    ((WindowManager) eVar.f25507c).addView(viewInflate, layoutParams);
                    Log.i("HsdpLoadingPanel", "Successfully added view to WindowManager. loadingView size: " + viewInflate.getWidth() + "x" + viewInflate.getHeight());
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.content_frame);
                    if (frameLayout2 != null) {
                        Log.i("HsdpLoadingPanel", "contentFrame size: " + frameLayout2.getWidth() + "x" + frameLayout2.getHeight());
                    }
                } catch (RuntimeException e14) {
                    Log.e("HsdpLoadingPanel", "Error adding view to WindowManager", e14);
                    eVar.f25508d = null;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(kg.e eVar) {
        this.f20795d = (kotlin.jvm.internal.n) eVar;
        this.f20792a = true;
        this.f20793b = true;
        this.f20794c = true;
    }
}
