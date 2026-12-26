package b4;

import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.ads.fj0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o f1977b = new o(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1978a;

    public /* synthetic */ o(int i4) {
        this.f1978a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r18v4 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th2;
        pe.a aVar;
        HashSet hashSet;
        Iterator it;
        pe.a aVar2;
        Boolean bool;
        HashSet hashSet2;
        View view;
        String str;
        String strD;
        switch (this.f1978a) {
            case 0:
                try {
                    int i4 = a3.g.f167a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (j.c()) {
                        j.a().d();
                        break;
                    }
                    return;
                } finally {
                    int i10 = a3.g.f167a;
                    Trace.endSection();
                }
            case 1:
            case 2:
                return;
            case 3:
                pe.a aVar3 = pe.a.f29928g;
                aVar3.getClass();
                aVar3.f29933b.clear();
                Iterator it2 = Collections.unmodifiableCollection(le.c.f26636c.f26638b).iterator();
                while (it2.hasNext()) {
                    ((je.j) it2.next()).getClass();
                }
                aVar3.f29937f = System.nanoTime();
                j7 j7Var = aVar3.f29934c;
                j7 j7Var2 = aVar3.f29936e;
                fj0 fj0Var = aVar3.f29935d;
                HashMap map = (HashMap) fj0Var.D;
                HashMap map2 = (HashMap) fj0Var.f8028b;
                HashSet hashSet3 = (HashSet) fj0Var.f8031e;
                HashMap map3 = (HashMap) fj0Var.f8030d;
                HashSet hashSet4 = (HashSet) fj0Var.f8032f;
                HashSet hashSet5 = (HashSet) fj0Var.C;
                le.c cVar = le.c.f26636c;
                if (cVar != null) {
                    Iterator it3 = Collections.unmodifiableCollection(cVar.f26638b).iterator();
                    while (it3.hasNext()) {
                        je.j jVar = (je.j) it3.next();
                        View view2 = (View) jVar.f25006d.get();
                        if (!jVar.f25008f || jVar.f25009g) {
                            it = it3;
                            aVar2 = aVar3;
                            fj0Var = fj0Var;
                            fj0Var = fj0Var;
                            it3 = it;
                            aVar3 = aVar2;
                        } else {
                            String str2 = jVar.f25010h;
                            if (view2 != null) {
                                it = it3;
                                if (view2.isAttachedToWindow()) {
                                    WeakHashMap weakHashMap = (WeakHashMap) fj0Var.E;
                                    if (view2.hasWindowFocus()) {
                                        weakHashMap.remove(view2);
                                        bool = Boolean.FALSE;
                                    } else {
                                        if (weakHashMap.containsKey(view2)) {
                                            bool = (Boolean) weakHashMap.get(view2);
                                        } else {
                                            Boolean bool2 = Boolean.FALSE;
                                            weakHashMap.put(view2, bool2);
                                            bool = bool2;
                                        }
                                        if (bool.booleanValue()) {
                                            str = "noWindowFocus";
                                        } else {
                                            hashSet2 = new HashSet();
                                            view = view2;
                                            while (true) {
                                                if (view == null) {
                                                    aVar2 = aVar3;
                                                    hashSet3.addAll(hashSet2);
                                                    str = null;
                                                } else {
                                                    strD = we.c.d(view);
                                                    if (strD != null) {
                                                        str = strD;
                                                    } else {
                                                        hashSet2.add(view);
                                                        Object parent = view.getParent();
                                                        aVar3 = aVar3;
                                                        view = parent instanceof View ? (View) parent : null;
                                                    }
                                                }
                                            }
                                        }
                                        aVar2 = aVar3;
                                    }
                                    if (bool.booleanValue()) {
                                        str = "noWindowFocus";
                                    } else {
                                        hashSet2 = new HashSet();
                                        view = view2;
                                        while (true) {
                                            if (view == null) {
                                                aVar2 = aVar3;
                                                hashSet3.addAll(hashSet2);
                                                str = null;
                                            } else {
                                                strD = we.c.d(view);
                                                if (strD != null) {
                                                    str = strD;
                                                } else {
                                                    hashSet2.add(view);
                                                    Object parent2 = view.getParent();
                                                    aVar3 = aVar3;
                                                    if (parent2 instanceof View) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar2 = aVar3;
                                } else {
                                    aVar2 = aVar3;
                                    str = "notAttached";
                                    fj0Var = fj0Var;
                                }
                                if (str == null) {
                                    hashSet4.add(str2);
                                    map2.put(view2, str2);
                                    Iterator it4 = jVar.f25005c.iterator();
                                    if (it4.hasNext()) {
                                        throw f0.l(it4);
                                    }
                                } else if (str != "noWindowFocus") {
                                    hashSet5.add(str2);
                                    map3.put(str2, view2);
                                    map.put(str2, str);
                                }
                                fj0Var = fj0Var;
                                it3 = it;
                                aVar3 = aVar2;
                            } else {
                                hashSet5.add(str2);
                                map.put(str2, "noAdView");
                                it3 = it3;
                            }
                        }
                    }
                }
                pe.a aVar4 = aVar3;
                fj0 fj0Var2 = fj0Var;
                long jNanoTime = System.nanoTime();
                q5.j jVar2 = (q5.j) j7Var.f16543c;
                if (hashSet5.size() > 0) {
                    Iterator it5 = hashSet5.iterator();
                    while (it5.hasNext()) {
                        String str3 = (String) it5.next();
                        HashSet hashSet6 = hashSet5;
                        JSONObject jSONObjectJ = jVar2.j(null);
                        View view3 = (View) map3.get(str3);
                        r8.i iVar = (r8.i) j7Var.f16542b;
                        Iterator it6 = it5;
                        String str4 = (String) map.get(str3);
                        if (str4 != null) {
                            JSONObject jSONObjectB = iVar.b(view3);
                            try {
                                jSONObjectB.put("adSessionId", str3);
                            } catch (JSONException e10) {
                                Log.e("OMIDLIB", "Error with setting ad session id", e10);
                            }
                            try {
                                jSONObjectB.put("notVisibleReason", str4);
                            } catch (JSONException e11) {
                                Log.e("OMIDLIB", "Error with setting not visible reason", e11);
                            }
                            oe.b.c(jSONObjectJ, jSONObjectB);
                        } else {
                            j7Var = j7Var;
                        }
                        oe.b.d(jSONObjectJ);
                        HashSet hashSet7 = hashSet4;
                        HashSet hashSet8 = new HashSet();
                        hashSet8.add(str3);
                        k9.e eVar = (k9.e) j7Var2.f16543c;
                        HashMap map4 = map3;
                        qe.c cVar2 = new qe.c(j7Var2, hashSet8, jSONObjectJ, jNanoTime, 0);
                        cVar2.f30483a = eVar;
                        ((ArrayDeque) eVar.f25507c).add(cVar2);
                        if (((qe.a) eVar.f25508d) == null) {
                            eVar.b();
                        }
                        hashSet4 = hashSet7;
                        map3 = map4;
                        hashSet5 = hashSet6;
                        j7Var = j7Var;
                        it5 = it6;
                        break;
                    }
                }
                HashMap map5 = map3;
                HashSet hashSet9 = hashSet4;
                HashSet hashSet10 = hashSet5;
                Throwable th3 = null;
                if (hashSet9.size() > 0) {
                    JSONObject jSONObjectJ2 = jVar2.j(null);
                    jVar2.getClass();
                    ArrayList arrayList = new ArrayList();
                    le.c cVar3 = le.c.f26636c;
                    if (cVar3 != null) {
                        Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(cVar3.f26638b);
                        IdentityHashMap identityHashMap = new IdentityHashMap((collectionUnmodifiableCollection.size() * 2) + 3);
                        Iterator it7 = collectionUnmodifiableCollection.iterator();
                        while (it7.hasNext()) {
                            View view4 = (View) ((je.j) it7.next()).f25006d.get();
                            if (view4 != null && view4.isAttachedToWindow() && view4.isShown()) {
                                Object r18 = view4;
                                while (true) {
                                    if (r18 == null) {
                                        Throwable th4 = th3;
                                        View rootView = view4.getRootView();
                                        if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                            identityHashMap.put(rootView, rootView);
                                            float z2 = rootView.getZ();
                                            int size = arrayList.size();
                                            while (true) {
                                                if (size > 0) {
                                                    hashSet = hashSet9;
                                                    if (((View) arrayList.get(size - 1)).getZ() > z2) {
                                                        size--;
                                                        hashSet9 = hashSet;
                                                    }
                                                } else {
                                                    hashSet = hashSet9;
                                                }
                                            }
                                            arrayList.add(size, rootView);
                                            th3 = th4;
                                            hashSet9 = hashSet;
                                        }
                                        th3 = th4;
                                    }
                                    if (((View) r18).getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    }
                                    Throwable th5 = th3;
                                    Object parent3 = ((View) r18).getParent();
                                    r18 = parent3 instanceof View ? (View) parent3 : th5;
                                    th3 = th5;
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    HashSet hashSet11 = hashSet9;
                    th2 = th3;
                    int size2 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        aVar4.a((View) obj, (r8.i) jVar2.f30337b, jSONObjectJ2, false);
                    }
                    aVar = aVar4;
                    oe.b.d(jSONObjectJ2);
                    k9.e eVar2 = (k9.e) j7Var2.f16543c;
                    qe.c cVar4 = new qe.c(j7Var2, hashSet11, jSONObjectJ2, jNanoTime, 1);
                    hashSet9 = hashSet11;
                    cVar4.f30483a = eVar2;
                    ((ArrayDeque) eVar2.f25507c).add(cVar4);
                    if (((qe.a) eVar2.f25508d) == null) {
                        eVar2.b();
                    }
                } else {
                    th2 = null;
                    aVar = aVar4;
                    k9.e eVar3 = (k9.e) j7Var2.f16543c;
                    qe.b bVar = new qe.b(j7Var2);
                    bVar.f30483a = eVar3;
                    ((ArrayDeque) eVar3.f25507c).add(bVar);
                    if (((qe.a) eVar3.f25508d) == null) {
                        eVar3.b();
                    }
                }
                map2.clear();
                ((HashMap) fj0Var2.f8029c).clear();
                map5.clear();
                hashSet3.clear();
                hashSet9.clear();
                hashSet10.clear();
                map.clear();
                fj0Var2.f8027a = false;
                long jNanoTime2 = System.nanoTime() - aVar.f29937f;
                ArrayList arrayList2 = aVar.f29932a;
                if (arrayList2.size() > 0) {
                    Iterator it8 = arrayList2.iterator();
                    if (it8.hasNext()) {
                        if (it8.next() != null) {
                            throw new ClassCastException();
                        }
                        TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                        throw th2;
                    }
                    return;
                }
                return;
            default:
                Handler handler = pe.a.f29930i;
                if (handler != null) {
                    handler.post(pe.a.j);
                    pe.a.f29930i.postDelayed(pe.a.f29931k, 200L);
                    return;
                }
                return;
        }
    }

    private final /* synthetic */ void a() {
    }

    private final void b() {
    }
}
