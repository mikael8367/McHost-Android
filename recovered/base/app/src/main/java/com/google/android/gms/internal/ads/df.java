package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class df implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ df f7260b = new df(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7261a;

    public /* synthetic */ df(int i4) {
        this.f7261a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:201:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x017d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        Point point;
        HashSet hashSet;
        HashMap map;
        HashSet hashSet2;
        KeyguardManager keyguardManager;
        WeakHashMap weakHashMap;
        HashSet hashSet3;
        Iterator it;
        Activity activity;
        Boolean bool;
        String str;
        ArrayList arrayList;
        int size;
        int i4;
        nv0 nv0Var;
        View view;
        bw0 bw0Var;
        switch (this.f7261a) {
            case 0:
                try {
                    ef.f7637c = MessageDigest.getInstance("MD5");
                    countDownLatch = ef.f7640f;
                } catch (NoSuchAlgorithmException unused) {
                    countDownLatch = ef.f7640f;
                } catch (Throwable th2) {
                    ef.f7640f.countDown();
                    throw th2;
                }
                countDownLatch.countDown();
                return;
            case 1:
                return;
            case 2:
                List list = zw.f15795l;
                tt.k("Pinged SB successfully.");
                return;
            case 3:
                Looper.myLooper().quit();
                return;
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                if (aw0.f6349b != null) {
                    point = new Point(0, 0);
                    aw0.f6349b.getDefaultDisplay().getRealSize(point);
                } else {
                    point = null;
                }
                if (point != null) {
                    aw0.f6350c = point;
                    return;
                }
                return;
            case 8:
                cw0 cw0Var = cw0.f7018g;
                uj0 uj0Var = cw0Var.f7025d;
                bc0 bc0Var = cw0Var.f7026e;
                cw0Var.f7023b.clear();
                for (uu0 uu0Var : Collections.unmodifiableCollection(kv0.f9925c.f9927b)) {
                }
                cw0Var.f7027f = System.nanoTime();
                HashMap map2 = (HashMap) uj0Var.D;
                HashSet hashSet4 = (HashSet) uj0Var.f13601f;
                HashMap map3 = (HashMap) uj0Var.f13598c;
                HashMap map4 = (HashMap) uj0Var.f13597b;
                HashSet hashSet5 = (HashSet) uj0Var.f13600e;
                HashSet hashSet6 = (HashSet) uj0Var.E;
                HashSet<String> hashSet7 = (HashSet) uj0Var.C;
                HashMap map5 = (HashMap) uj0Var.f13599d;
                WeakHashMap weakHashMap2 = (WeakHashMap) uj0Var.F;
                kv0 kv0Var = kv0.f9925c;
                if (kv0Var != null) {
                    Iterator it2 = Collections.unmodifiableCollection(kv0Var.f9927b).iterator();
                    while (it2.hasNext()) {
                        uu0 uu0Var2 = (uu0) it2.next();
                        View view2 = (View) uu0Var2.f13688c.get();
                        String str2 = uu0Var2.f13692g;
                        bc0Var = bc0Var;
                        if (!uu0Var2.f13690e || uu0Var2.f13691f) {
                            weakHashMap = weakHashMap2;
                            hashSet3 = hashSet6;
                            it = it2;
                            it2 = it;
                            weakHashMap2 = weakHashMap;
                            hashSet6 = hashSet3;
                        } else if (view2 != null) {
                            Context context = view2.getContext();
                            it = it2;
                            while (true) {
                                if (!(context instanceof ContextWrapper)) {
                                    activity = null;
                                } else if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            boolean zIsInPictureInPictureMode = activity != null ? activity.isInPictureInPictureMode() : false;
                            if (zIsInPictureInPictureMode) {
                                hashSet6.add(str2);
                            }
                            boolean z2 = zIsInPictureInPictureMode;
                            if (view2.isAttachedToWindow()) {
                                if (view2.hasWindowFocus()) {
                                    weakHashMap2.remove(view2);
                                    bool = Boolean.FALSE;
                                } else if (weakHashMap2.containsKey(view2)) {
                                    bool = (Boolean) weakHashMap2.get(view2);
                                } else {
                                    bool = Boolean.FALSE;
                                    weakHashMap2.put(view2, bool);
                                }
                                if (!bool.booleanValue() || z2) {
                                    HashSet hashSet8 = new HashSet();
                                    weakHashMap = weakHashMap2;
                                    View view3 = view2;
                                    while (true) {
                                        if (view3 == null) {
                                            hashSet3 = hashSet6;
                                            hashSet5.addAll(hashSet8);
                                            str = null;
                                        } else {
                                            String strH = iz.h(view3);
                                            if (strH != null) {
                                                str = strH;
                                            } else {
                                                hashSet8.add(view3);
                                                Object parent = view3.getParent();
                                                hashSet6 = hashSet6;
                                                view3 = parent instanceof View ? (View) parent : null;
                                            }
                                        }
                                    }
                                    if (str == null) {
                                        hashSet4.add(str2);
                                        map4.put(view2, str2);
                                        arrayList = uu0Var2.f13687b.f11409a;
                                        size = arrayList.size();
                                        i4 = 0;
                                        while (i4 < size) {
                                            Object obj = arrayList.get(i4);
                                            i4++;
                                            nv0Var = (nv0) obj;
                                            view = (View) nv0Var.f11007a.get();
                                            if (view == null) {
                                                bw0Var = (bw0) map3.get(view);
                                                if (bw0Var != null) {
                                                    bw0Var.f6685b.add(str2);
                                                } else {
                                                    map3.put(view, new bw0(nv0Var, str2));
                                                }
                                            }
                                        }
                                    } else if (str != "noWindowFocus") {
                                        hashSet7.add(str2);
                                        map5.put(str2, view2);
                                        map2.put(str2, str);
                                    }
                                    it2 = it;
                                    weakHashMap2 = weakHashMap;
                                    hashSet6 = hashSet3;
                                } else {
                                    weakHashMap = weakHashMap2;
                                    str = "noWindowFocus";
                                }
                            } else {
                                str = "notAttached";
                                weakHashMap = weakHashMap2;
                            }
                            hashSet3 = hashSet6;
                            if (str == null) {
                                hashSet4.add(str2);
                                map4.put(view2, str2);
                                arrayList = uu0Var2.f13687b.f11409a;
                                size = arrayList.size();
                                i4 = 0;
                                while (i4 < size) {
                                    Object obj2 = arrayList.get(i4);
                                    i4++;
                                    nv0Var = (nv0) obj2;
                                    view = (View) nv0Var.f11007a.get();
                                    if (view == null) {
                                        bw0Var = (bw0) map3.get(view);
                                        if (bw0Var != null) {
                                            bw0Var.f6685b.add(str2);
                                        } else {
                                            map3.put(view, new bw0(nv0Var, str2));
                                        }
                                    }
                                }
                            } else if (str != "noWindowFocus") {
                                hashSet7.add(str2);
                                map5.put(str2, view2);
                                map2.put(str2, str);
                            }
                            it2 = it;
                            weakHashMap2 = weakHashMap;
                            hashSet6 = hashSet3;
                        } else {
                            hashSet7.add(str2);
                            map2.put(str2, "noAdView");
                            weakHashMap2 = weakHashMap2;
                        }
                    }
                }
                bc0 bc0Var2 = bc0Var;
                HashSet hashSet9 = hashSet6;
                u50 u50Var = cw0Var.f7024c;
                long jNanoTime = System.nanoTime();
                fl0 fl0Var = (fl0) u50Var.f13492c;
                if (hashSet7.size() > 0) {
                    for (String str3 : hashSet7) {
                        long j = jNanoTime;
                        JSONObject jSONObjectG = fl0Var.g(null);
                        View view4 = (View) map5.get(str3);
                        sq0 sq0Var = (sq0) u50Var.f13491b;
                        String str4 = (String) map2.get(str3);
                        if (str4 != null) {
                            JSONObject jSONObjectA = sq0Var.a(view4);
                            try {
                                jSONObjectA.put("adSessionId", str3);
                            } catch (JSONException e10) {
                                bp1.r("Error with setting ad session id", e10);
                            }
                            try {
                                jSONObjectA.put("notVisibleReason", str4);
                            } catch (JSONException e11) {
                                bp1.r("Error with setting not visible reason", e11);
                            }
                            aw0.c(jSONObjectG, jSONObjectA);
                        } else {
                            u50Var = u50Var;
                        }
                        aw0.d(jSONObjectG);
                        HashSet hashSet10 = hashSet5;
                        HashSet hashSet11 = new HashSet();
                        hashSet11.add(str3);
                        bc0Var2.getClass();
                        HashMap map6 = map4;
                        HashSet hashSet12 = hashSet7;
                        fl0 fl0Var2 = fl0Var;
                        bc0 bc0Var3 = bc0Var2;
                        HashMap map7 = map5;
                        fw0 fw0Var = new fw0(bc0Var3, hashSet11, jSONObjectG, j, 0);
                        ju0 ju0Var = (ju0) bc0Var3.f6536c;
                        fw0Var.f7442a = ju0Var;
                        ArrayDeque arrayDeque = (ArrayDeque) ju0Var.f9495c;
                        arrayDeque.add(fw0Var);
                        if (((dw0) ju0Var.f9496d) == null) {
                            dw0 dw0Var = (dw0) arrayDeque.poll();
                            ju0Var.f9496d = dw0Var;
                            if (dw0Var != null) {
                                dw0Var.executeOnExecutor((ThreadPoolExecutor) ju0Var.f9494b, new Object[0]);
                            }
                        }
                        map4 = map6;
                        hashSet5 = hashSet10;
                        fl0Var = fl0Var2;
                        u50Var = u50Var;
                        hashSet7 = hashSet12;
                        jNanoTime = j;
                        map5 = map7;
                        bc0Var2 = bc0Var3;
                        break;
                    }
                }
                fl0 fl0Var3 = fl0Var;
                HashSet hashSet13 = hashSet5;
                bc0 bc0Var4 = bc0Var2;
                HashMap map8 = map5;
                long j10 = jNanoTime;
                HashMap map9 = map4;
                HashSet hashSet14 = hashSet7;
                if (hashSet4.size() > 0) {
                    JSONObject jSONObjectG2 = fl0Var3.g(null);
                    ArrayList arrayList2 = new ArrayList();
                    kv0 kv0Var2 = kv0.f9925c;
                    if (kv0Var2 != null) {
                        Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(kv0Var2.f9927b);
                        int size2 = collectionUnmodifiableCollection.size();
                        IdentityHashMap identityHashMap = new IdentityHashMap(size2 + size2 + 3);
                        Iterator it3 = collectionUnmodifiableCollection.iterator();
                        while (it3.hasNext()) {
                            View view5 = (View) ((uu0) it3.next()).f13688c.get();
                            if (view5 != null && view5.isAttachedToWindow() && view5.isShown()) {
                                View view6 = view5;
                                while (true) {
                                    if (view6 == null) {
                                        HashSet hashSet15 = hashSet14;
                                        HashMap map10 = map9;
                                        View rootView = view5.getRootView();
                                        if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                            identityHashMap.put(rootView, rootView);
                                            float z8 = rootView.getZ();
                                            int size3 = arrayList2.size();
                                            while (size3 > 0) {
                                                float f10 = z8;
                                                int i10 = size3 - 1;
                                                if (((View) arrayList2.get(i10)).getZ() > f10) {
                                                    size3 = i10;
                                                    z8 = f10;
                                                } else {
                                                    arrayList2.add(size3, rootView);
                                                }
                                            }
                                            arrayList2.add(size3, rootView);
                                        }
                                        map9 = map10;
                                        hashSet14 = hashSet15;
                                    }
                                    if (view6.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    }
                                    hashSet14 = hashSet14;
                                    Object parent2 = view6.getParent();
                                    map9 = map9;
                                    view6 = parent2 instanceof View ? (View) parent2 : null;
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    hashSet = hashSet14;
                    map = map9;
                    int size4 = arrayList2.size();
                    for (int i11 = 0; i11 < size4; i11++) {
                        cw0Var.a((View) arrayList2.get(i11), (sq0) fl0Var3.f8039b, jSONObjectG2, false);
                    }
                    aw0.d(jSONObjectG2);
                    bc0Var4.getClass();
                    hashSet2 = hashSet4;
                    fw0 fw0Var2 = new fw0(bc0Var4, hashSet2, jSONObjectG2, j10, 1);
                    ju0 ju0Var2 = (ju0) bc0Var4.f6536c;
                    fw0Var2.f7442a = ju0Var2;
                    ArrayDeque arrayDeque2 = (ArrayDeque) ju0Var2.f9495c;
                    arrayDeque2.add(fw0Var2);
                    if (((dw0) ju0Var2.f9496d) == null) {
                        dw0 dw0Var2 = (dw0) arrayDeque2.poll();
                        ju0Var2.f9496d = dw0Var2;
                        if (dw0Var2 != null) {
                            dw0Var2.executeOnExecutor((ThreadPoolExecutor) ju0Var2.f9494b, new Object[0]);
                        }
                    }
                } else {
                    hashSet = hashSet14;
                    map = map9;
                    hashSet2 = hashSet4;
                    bc0Var4.getClass();
                    ew0 ew0Var = new ew0(bc0Var4);
                    ju0 ju0Var3 = (ju0) bc0Var4.f6536c;
                    ew0Var.f7442a = ju0Var3;
                    ArrayDeque arrayDeque3 = (ArrayDeque) ju0Var3.f9495c;
                    arrayDeque3.add(ew0Var);
                    if (((dw0) ju0Var3.f9496d) == null) {
                        dw0 dw0Var3 = (dw0) arrayDeque3.poll();
                        ju0Var3.f9496d = dw0Var3;
                        if (dw0Var3 != null) {
                            dw0Var3.executeOnExecutor((ThreadPoolExecutor) ju0Var3.f9494b, new Object[0]);
                        }
                    }
                }
                map.clear();
                map3.clear();
                map8.clear();
                hashSet13.clear();
                hashSet2.clear();
                hashSet.clear();
                map2.clear();
                uj0Var.f13596a = false;
                hashSet9.clear();
                long jNanoTime2 = System.nanoTime() - cw0Var.f7027f;
                ArrayList arrayList3 = cw0Var.f7022a;
                if (arrayList3.size() > 0) {
                    Iterator it4 = arrayList3.iterator();
                    if (it4.hasNext()) {
                        if (it4.next() != null) {
                            throw new ClassCastException();
                        }
                        TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                        throw null;
                    }
                }
                sv0 sv0Var = sv0.f12945d;
                Context context2 = (Context) sv0Var.f12946a.get();
                if (context2 == null || (keyguardManager = (KeyguardManager) context2.getSystemService("keyguard")) == null) {
                    return;
                }
                boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
                sv0Var.a(sv0Var.f12947b, zIsDeviceLocked);
                sv0Var.f12948c = zIsDeviceLocked;
                return;
            case 9:
                Handler handler = cw0.f7020i;
                if (handler != null) {
                    handler.post(cw0.j);
                    cw0.f7020i.postDelayed(cw0.f7021k, 200L);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final /* synthetic */ void a() {
    }

    private final /* synthetic */ void b() {
    }

    private final /* synthetic */ void c() {
    }

    private final /* synthetic */ void d() {
    }

    private final void e() {
    }
}
