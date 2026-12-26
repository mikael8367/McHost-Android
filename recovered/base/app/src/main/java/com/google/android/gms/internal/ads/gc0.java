package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gc0 implements lb0, x80 {
    public final hq0 C;
    public final a8.a D;
    public final rq0 E;
    public boolean F = false;
    public boolean G = false;
    public boolean H = true;
    public final rs I;
    public final ss J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final us f8244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s70 f8245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l80 f8246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i70 f8247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u90 f8248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f8249f;

    public gc0(rs rsVar, ss ssVar, us usVar, s70 s70Var, l80 l80Var, i70 i70Var, u90 u90Var, Context context, hq0 hq0Var, a8.a aVar, rq0 rq0Var) {
        this.I = rsVar;
        this.J = ssVar;
        this.f8244a = usVar;
        this.f8245b = s70Var;
        this.f8246c = l80Var;
        this.f8247d = i70Var;
        this.f8248e = u90Var;
        this.f8249f = context;
        this.C = hq0Var;
        this.D = aVar;
        this.E = rq0Var;
    }

    public static final HashMap x(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[Catch: RemoteException -> 0x0036, JSONException -> 0x0054, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0054, blocks: (B:46:0x00bb, B:48:0x00d4), top: B:68:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:78:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00d2 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.lb0
    public final void b(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ArrayList arrayList;
        ClassLoader classLoader;
        int size;
        int i4;
        Object obj2;
        e9.a aVarA;
        try {
            e9.b bVar = new e9.b(view);
            JSONObject jSONObject = this.C.f8745j0;
            boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15161q2)).booleanValue();
            ss ssVar = this.J;
            rs rsVar = this.I;
            us usVar = this.f8244a;
            boolean z2 = true;
            if (zBooleanValue && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15179r2)).booleanValue() && next.equals("3010")) {
                                Object objG1 = null;
                                if (usVar != null) {
                                    try {
                                        aVarA = usVar.a();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else if (rsVar != null) {
                                    aVarA = rsVar.i4();
                                } else {
                                    aVarA = ssVar != null ? ssVar.g() : null;
                                }
                                if (aVarA != null) {
                                    objG1 = e9.b.G1(aVarA);
                                }
                                if (objG1 != null) {
                                    cls = objG1.getClass();
                                    arrayList = new ArrayList();
                                    kb.a2.p(jSONArrayOptJSONArray, arrayList);
                                    z7.d0 d0Var = u7.k.C.f33309c;
                                    classLoader = this.f8249f.getClassLoader();
                                    size = arrayList.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size) {
                                            obj2 = arrayList.get(i4);
                                            i4++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    arrayList = new ArrayList();
                                    kb.a2.p(jSONArrayOptJSONArray, arrayList);
                                    z7.d0 d0Var2 = u7.k.C.f33309c;
                                    classLoader = this.f8249f.getClassLoader();
                                    size = arrayList.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size) {
                                            obj2 = arrayList.get(i4);
                                            i4++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z2 = false;
                        break;
                    }
                }
            }
            this.H = z2;
            HashMap mapX = x(map);
            HashMap mapX2 = x(map2);
            if (usVar != null) {
                usVar.d1(bVar, new e9.b(mapX), new e9.b(mapX2));
                return;
            }
            if (rsVar != null) {
                e9.b bVar2 = new e9.b(mapX);
                e9.b bVar3 = new e9.b(mapX2);
                Parcel parcelG1 = rsVar.g1();
                vh.e(parcelG1, bVar);
                vh.e(parcelG1, bVar2);
                vh.e(parcelG1, bVar3);
                rsVar.G1(parcelG1, 22);
                Parcel parcelG2 = rsVar.g1();
                vh.e(parcelG2, bVar);
                rsVar.G1(parcelG2, 12);
                return;
            }
            if (ssVar != null) {
                e9.b bVar4 = new e9.b(mapX);
                e9.b bVar5 = new e9.b(mapX2);
                Parcel parcelG3 = ssVar.g1();
                vh.e(parcelG3, bVar);
                vh.e(parcelG3, bVar4);
                vh.e(parcelG3, bVar5);
                ssVar.G1(parcelG3, 22);
                Parcel parcelG4 = ssVar.g1();
                vh.e(parcelG4, bVar);
                ssVar.G1(parcelG4, 10);
            }
        } catch (RemoteException e10) {
            int i10 = z7.z.f37050b;
            a8.m.g("Failed to call trackView", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final JSONObject d(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void f(v7.l1 l1Var) {
        int i4 = z7.z.f37050b;
        a8.m.f("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final int g() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void h(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType) {
        if (this.G && this.C.L) {
            return;
        }
        y(view);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void j(View view) {
        try {
            e9.b bVar = new e9.b(view);
            us usVar = this.f8244a;
            if (usVar != null) {
                usVar.U1(bVar);
                return;
            }
            rs rsVar = this.I;
            if (rsVar != null) {
                Parcel parcelG1 = rsVar.g1();
                vh.e(parcelG1, bVar);
                rsVar.G1(parcelG1, 16);
            } else {
                ss ssVar = this.J;
                if (ssVar != null) {
                    Parcel parcelG2 = ssVar.g1();
                    vh.e(parcelG2, bVar);
                    ssVar.G1(parcelG2, 14);
                }
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to call untrackView", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final JSONObject l(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void m(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType, int i4) {
        if (!this.G) {
            int i10 = z7.z.f37050b;
            a8.m.f("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.C.L) {
            y(view2);
        } else {
            int i11 = z7.z.f37050b;
            a8.m.f("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void o(v7.j1 j1Var) {
        int i4 = z7.z.f37050b;
        a8.m.f("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void s() {
        try {
            us usVar = this.f8244a;
            if (usVar != null) {
                usVar.L2();
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to call destroy", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void t(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            boolean z2 = this.F;
            hq0 hq0Var = this.C;
            if (!z2) {
                this.F = u7.k.C.f33320o.d(this.f8249f, this.D.f274a, hq0Var.C.toString(), this.E.f12493g);
            }
            if (this.H) {
                us usVar = this.f8244a;
                s70 s70Var = this.f8245b;
                if (usVar != null) {
                    if (hq0Var.D0) {
                        if (usVar.i()) {
                            return;
                        }
                        usVar.b0();
                        s70Var.c();
                        return;
                    }
                    if (usVar.i() && hq0Var.f8737e == 4) {
                        this.f8246c.c();
                        return;
                    } else {
                        usVar.b0();
                        s70Var.c();
                        return;
                    }
                }
                rs rsVar = this.I;
                if (rsVar != null) {
                    Parcel parcelZ1 = rsVar.z1(rsVar.g1(), 13);
                    ClassLoader classLoader = vh.f13893a;
                    boolean z8 = parcelZ1.readInt() != 0;
                    parcelZ1.recycle();
                    if (!z8) {
                        rsVar.G1(rsVar.g1(), 10);
                        s70Var.c();
                        return;
                    }
                }
                ss ssVar = this.J;
                if (ssVar != null) {
                    Parcel parcelZ2 = ssVar.z1(ssVar.g1(), 11);
                    ClassLoader classLoader2 = vh.f13893a;
                    boolean z10 = parcelZ2.readInt() != 0;
                    parcelZ2.recycle();
                    if (z10) {
                        return;
                    }
                    ssVar.G1(ssVar.g1(), 8);
                    s70Var.c();
                }
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to call recordImpression", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean u(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void w() {
        try {
            us usVar = this.f8244a;
            if (usVar == null || !usVar.i()) {
                return;
            }
            hq0 hq0Var = this.C;
            if (hq0Var.f8737e != 4 && !hq0Var.D0) {
                return;
            }
            usVar.b0();
            this.f8245b.c();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to report impression from an adapter", e10);
        }
    }

    public final void y(View view) {
        try {
            us usVar = this.f8244a;
            u90 u90Var = this.f8248e;
            i70 i70Var = this.f8247d;
            if (usVar != null && !usVar.Z0()) {
                usVar.E(new e9.b(view));
                i70Var.u();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue()) {
                    u90Var.w();
                    return;
                }
                return;
            }
            rs rsVar = this.I;
            if (rsVar != null) {
                Parcel parcelZ1 = rsVar.z1(rsVar.g1(), 14);
                ClassLoader classLoader = vh.f13893a;
                boolean z2 = parcelZ1.readInt() != 0;
                parcelZ1.recycle();
                if (!z2) {
                    e9.b bVar = new e9.b(view);
                    Parcel parcelG1 = rsVar.g1();
                    vh.e(parcelG1, bVar);
                    rsVar.G1(parcelG1, 11);
                    i70Var.u();
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue()) {
                        u90Var.w();
                        return;
                    }
                    return;
                }
            }
            ss ssVar = this.J;
            if (ssVar != null) {
                Parcel parcelZ2 = ssVar.z1(ssVar.g1(), 12);
                ClassLoader classLoader2 = vh.f13893a;
                boolean z8 = parcelZ2.readInt() != 0;
                parcelZ2.recycle();
                if (z8) {
                    return;
                }
                e9.b bVar2 = new e9.b(view);
                Parcel parcelG2 = ssVar.g1();
                vh.e(parcelG2, bVar2);
                ssVar.G1(parcelG2, 9);
                i70Var.u();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue()) {
                    u90Var.w();
                }
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Failed to call handleClick", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzg() {
        this.G = true;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean zzh() {
        return this.C.L;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void k() {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzn() {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void c(View view) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void e(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void n(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void r(cp cpVar) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzd(String str) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void v(View view, MotionEvent motionEvent) {
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
    }
}
