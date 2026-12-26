package z7;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.internal.ads.lx;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f37038a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f37039b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37040c;

    public w(Context context) {
        this.f37040c = context;
    }

    public final void a() {
        ul ulVar = yl.f15006gc;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            d0 d0Var = u7.k.C.f33309c;
            HashMap mapP = d0.P((String) rVar.f34169c.a(yl.f15088lc));
            for (String str : mapP.keySet()) {
                synchronized (this) {
                    try {
                        HashMap map = this.f37038a;
                        if (!map.containsKey(str)) {
                            SharedPreferences defaultSharedPreferences = Objects.equals(str, "__default__") ? PreferenceManager.getDefaultSharedPreferences(this.f37040c) : this.f37040c.getSharedPreferences(str, 0);
                            lx lxVar = new lx(this, str);
                            map.put(str, lxVar);
                            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(lxVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            v vVar = new v(mapP);
            synchronized (this) {
                this.f37039b.add(vVar);
            }
        }
    }
}
