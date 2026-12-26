package t1;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import cf.l3;
import cf.pj;
import com.fatfrog.mchost.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f32707a = new LinkedHashMap();

    public static final xg.f1 a(Context context) {
        xg.f1 f1Var;
        LinkedHashMap linkedHashMap = f32707a;
        synchronized (linkedHashMap) {
            try {
                Object objX = linkedHashMap.get(context);
                if (objX == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    wg.h hVarC = pj.c(-1, 6, null);
                    objX = xg.k.x(new d6.f(new af.t1(contentResolver, uriFor, new r2(hVarC, l3.t(Looper.getMainLooper())), hVarC, context, (ag.c) null, 12)), ug.e0.d(), xg.z0.a(3), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, objX);
                }
                f1Var = (xg.f1) objX;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f1Var;
    }

    public static final l0.r b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof l0.r) {
            return (l0.r) tag;
        }
        return null;
    }
}
