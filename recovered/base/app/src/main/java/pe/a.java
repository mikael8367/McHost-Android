package pe;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import b4.o;
import com.google.android.gms.internal.ads.fj0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import k9.e;
import oe.b;
import org.json.JSONException;
import org.json.JSONObject;
import r8.i;
import we.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f29928g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f29929h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f29930i = null;
    public static final o j = new o(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f29931k = new o(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29937f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29932a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f29933b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fj0 f29935d = new fj0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j7 f29934c = new j7(13);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j7 f29936e = new j7(new e(13), 20);

    public static void b() {
        if (f29930i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f29930i = handler;
            handler.post(j);
            f29930i.postDelayed(f29931k, 200L);
        }
    }

    public final void a(View view, i iVar, JSONObject jSONObject, boolean z2) {
        String str;
        if (c.d(view) == null) {
            fj0 fj0Var = this.f29935d;
            char c10 = ((HashSet) fj0Var.f8031e).contains(view) ? (char) 1 : fj0Var.f8027a ? (char) 2 : (char) 3;
            if (c10 == 3) {
                return;
            }
            JSONObject jSONObjectB = iVar.b(view);
            b.c(jSONObject, jSONObjectB);
            HashMap map = (HashMap) fj0Var.f8028b;
            if (map.size() == 0) {
                str = null;
            } else {
                String str2 = (String) map.get(view);
                if (str2 != null) {
                    map.remove(view);
                }
                str = str2;
            }
            boolean z8 = false;
            if (str != null) {
                try {
                    jSONObjectB.put("adSessionId", str);
                } catch (JSONException e10) {
                    Log.e("OMIDLIB", "Error with setting ad session id", e10);
                }
                WeakHashMap weakHashMap = (WeakHashMap) fj0Var.E;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z8 = true;
                }
                try {
                    jSONObjectB.put("hasWindowFocus", Boolean.valueOf(z8));
                } catch (JSONException e11) {
                    Log.e("OMIDLIB", "Error with setting has window focus", e11);
                }
                fj0Var.f8027a = true;
                return;
            }
            com.google.android.recaptcha.internal.a.s(((HashMap) fj0Var.f8029c).get(view));
            boolean z10 = c10 == 1;
            iVar.getClass();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (!z10) {
                    for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                        a(viewGroup.getChildAt(i4), iVar, jSONObjectB, z2);
                    }
                    return;
                }
                HashMap map2 = new HashMap();
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    ArrayList arrayList = (ArrayList) map2.get(Float.valueOf(childAt.getZ()));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map2.put(Float.valueOf(childAt.getZ()), arrayList);
                    }
                    arrayList.add(childAt);
                }
                ArrayList arrayList2 = new ArrayList(map2.keySet());
                Collections.sort(arrayList2);
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList2.get(i11);
                    i11++;
                    ArrayList arrayList3 = (ArrayList) map2.get((Float) obj);
                    int size2 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList3.get(i12);
                        i12++;
                        a((View) obj2, iVar, jSONObjectB, z2);
                    }
                }
            }
        }
    }
}
