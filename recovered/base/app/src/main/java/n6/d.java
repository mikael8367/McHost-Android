package n6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.profileinstaller.ProfileInstallReceiver;
import cf.j3;
import cf.l3;
import cf.t5;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.internal.ads.i41;
import com.google.android.gms.internal.ads.ww0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.p000firebaseauthapi.l;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.perf.metrics.Trace;
import dagger.hilt.android.components.ViewWithFragmentComponent;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.m;
import m2.n;
import org.json.JSONObject;
import p6.i;
import sh.b1;
import sh.f0;
import sh.g1;
import sh.h1;
import sh.n0;
import sh.r;
import sh.r0;
import sh.s0;
import t.o;
import t.x;
import t.y;
import v7.i2;
import v7.k2;
import wc.k0;
import wc.o0;
import wf.u;
import wf.z;
import x9.u0;
import x9.z3;
import za.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements org.chromium.net.c, o, ww0, ViewWithFragmentComponentBuilder, InitializationStatus, w3.c, u0, z4.b, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f28400a;

    public /* synthetic */ d(Object obj) {
        this.f28400a = obj;
    }

    public static final Double e(Double d10) {
        if (d10 != null) {
            double dDoubleValue = d10.doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && dDoubleValue >= 0.0d) {
                return d10;
            }
        }
        return null;
    }

    public static p6.o p(k6.h hVar, i iVar, b bVar, c cVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(iVar.f29677a.getResources(), cVar.f28398a);
        g6.f fVar = g6.f.f22070a;
        Map map = cVar.f28399b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z2 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = t6.e.f32838a;
        if (hVar != null && hVar.f25473g) {
            z2 = true;
        }
        return new p6.o(bitmapDrawable, iVar, fVar, bVar, str, zBooleanValue, z2);
    }

    public void a(sh.h hVar, n0 n0Var, uh.d dVar, HashSet hashSet, BitSet bitSet) {
        uh.d dVar2;
        n0 n0Var2 = n0Var;
        uh.d dVar3 = dVar;
        d dVar4 = this;
        BitSet bitSet2 = bitSet;
        sh.a aVar = (sh.a) dVar4.f28400a;
        int i4 = aVar.f32203b;
        int i10 = 0;
        if (hashSet.add(new sh.b(hVar, 0, n0Var2))) {
            if (hVar == null) {
                if (n0Var2 == null) {
                    dVar3.a(-2);
                    return;
                } else if (n0Var2.f()) {
                    dVar3.a(-1);
                    return;
                }
            }
            if (hVar instanceof r0) {
                if (n0Var2 == null) {
                    dVar3.a(-2);
                    return;
                }
                if (n0Var2.f()) {
                    dVar3.a(-1);
                    return;
                }
                if (n0Var2 != r.f32284e) {
                    boolean z2 = bitSet2.get(hVar.f32250c);
                    try {
                        bitSet2.clear(hVar.f32250c);
                        while (i10 < n0Var2.h()) {
                            dVar4.a((sh.h) ((ArrayList) aVar.f32204c).get(n0Var2.d(i10)), n0Var2.c(i10), dVar3, hashSet, bitSet2);
                            i10++;
                            dVar4 = this;
                            dVar3 = dVar;
                        }
                        if (z2) {
                            bitSet2.set(hVar.f32250c);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        if (z2) {
                            bitSet2.set(hVar.f32250c);
                        }
                        throw th2;
                    }
                }
            }
            int size = hVar.f32252e.size();
            int i11 = 0;
            while (i11 < size) {
                g1 g1VarC = hVar.c(i11);
                if (g1VarC.getClass() == s0.class) {
                    s0 s0Var = (s0) g1VarC;
                    if (!bitSet2.get(s0Var.f32246a.f32250c)) {
                        b1 b1VarI = b1.i(n0Var2, s0Var.f32287d.f32249b);
                        try {
                            bitSet2.set(((s0) g1VarC).f32246a.f32250c);
                            a(g1VarC.f32246a, b1VarI, dVar, hashSet, bitSet2);
                            bitSet2.clear(s0Var.f32246a.f32250c);
                        } catch (Throwable th3) {
                            bitSet2.clear(s0Var.f32246a.f32250c);
                            throw th3;
                        }
                    }
                } else if (g1VarC instanceof sh.i) {
                    a(g1VarC.f32246a, n0Var2, dVar, hashSet, bitSet2);
                } else if (g1VarC.b()) {
                    a(g1VarC.f32246a, n0Var, dVar, hashSet, bitSet);
                } else if (g1VarC.getClass() == h1.class) {
                    uh.d dVar5 = new uh.d(new int[0]);
                    dVar5.b(1, i4);
                    dVar.c(dVar5);
                } else {
                    uh.d dVarC = g1VarC.c();
                    if (dVarC != null) {
                        if (g1VarC instanceof f0) {
                            uh.d dVar6 = new uh.d(new int[0]);
                            dVar6.b(1, i4);
                            if (dVar6.e()) {
                                dVarC = null;
                            } else if (dVarC.e()) {
                                dVarC = new uh.d(dVar6);
                            } else {
                                if (dVar6.e()) {
                                    dVar2 = new uh.d(new int[0]);
                                } else {
                                    uh.d dVar7 = new uh.d(dVar6);
                                    ArrayList arrayList = dVarC.f33637a;
                                    if (!dVarC.e()) {
                                        int i12 = 0;
                                        int i13 = 0;
                                        while (i12 < dVar7.f33637a.size() && i13 < arrayList.size()) {
                                            uh.c cVar = (uh.c) dVar7.f33637a.get(i12);
                                            uh.c cVar2 = (uh.c) arrayList.get(i13);
                                            int i14 = cVar2.f33636b;
                                            int i15 = cVar.f33635a;
                                            if (i14 >= i15) {
                                                int i16 = cVar2.f33635a;
                                                int i17 = cVar.f33636b;
                                                if (i16 <= i17) {
                                                    uh.c cVar3 = i16 > i15 ? new uh.c(i15, i16 - 1) : null;
                                                    uh.c cVar4 = i14 < i17 ? new uh.c(i14 + 1, i17) : null;
                                                    if (cVar3 != null) {
                                                        if (cVar4 != null) {
                                                            dVar7.f33637a.set(i12, cVar3);
                                                            i12++;
                                                            dVar7.f33637a.add(i12, cVar4);
                                                        } else {
                                                            dVar7.f33637a.set(i12, cVar3);
                                                        }
                                                    } else if (cVar4 != null) {
                                                        dVar7.f33637a.set(i12, cVar4);
                                                    } else {
                                                        dVar7.f33637a.remove(i12);
                                                    }
                                                }
                                                i12++;
                                            }
                                            i13++;
                                        }
                                    }
                                    dVar2 = dVar7;
                                }
                                dVarC = dVar2;
                            }
                        }
                        dVar.c(dVarC);
                    }
                }
                i11++;
                n0Var2 = n0Var;
                bitSet2 = bitSet;
            }
        }
    }

    @Override // z4.b
    public void b() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
    public ViewWithFragmentComponent build() {
        j3.d((View) this.f28400a, View.class);
        return new ue.g();
    }

    @Override // z4.b
    public void c(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f28400a).setResultCode(i4);
    }

    @Override // x9.u0
    public /* synthetic */ void d(String str, int i4, Throwable th2, byte[] bArr, Map map) {
        ((z3) this.f28400a).B(str, i4, th2, bArr, map);
    }

    @Override // org.chromium.net.c
    public FileChannel f() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f28400a;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor);
    }

    @Override // w3.c
    public Object g(w3.b bVar) {
        return ((kg.c) this.f28400a).invoke(bVar);
    }

    @Override // t.o
    public x get(int i4) {
        return (y) this.f28400a;
    }

    @Override // com.google.android.gms.ads.initialization.InitializationStatus
    public Map getAdapterStatusMap() {
        HashMap map = new HashMap();
        Objects.requireNonNull((k2) this.f28400a);
        map.put("com.google.android.gms.ads.MobileAds", new i2());
        return map;
    }

    public wc.r0 h() {
        List listUnmodifiableList;
        o0 o0VarZ = wc.r0.z();
        o0VarZ.s(((Trace) this.f28400a).f18379d);
        o0VarZ.q(((Trace) this.f28400a).G.f34281a);
        Trace trace = (Trace) this.f28400a;
        o0VarZ.r(trace.G.c(trace.H));
        for (pc.d dVar : ((Trace) this.f28400a).f18380e.values()) {
            o0VarZ.o(dVar.f29918b.get(), dVar.f29917a);
        }
        ArrayList arrayList = ((Trace) this.f28400a).D;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                o0VarZ.l(new d((Trace) obj).h());
            }
        }
        o0VarZ.n(((Trace) this.f28400a).getAttributes());
        Trace trace2 = (Trace) this.f28400a;
        synchronized (trace2.C) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (sc.a aVar : trace2.C) {
                    if (aVar != null) {
                        arrayList2.add(aVar);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k0[] k0VarArrB = sc.a.b(listUnmodifiableList);
        if (k0VarArrB != null) {
            o0VarZ.h(Arrays.asList(k0VarArrB));
        }
        return (wc.r0) o0VarZ.build();
    }

    @Override // com.google.android.gms.internal.ads.ww0
    public void i(String str, long j, int i4) {
        ((u7.e) this.f28400a).D.e(i4, System.currentTimeMillis() - j, null, null, str);
    }

    @Override // com.google.android.gms.internal.ads.ww0
    public void j(int i4, long j) {
        ((u7.e) this.f28400a).D.b(i4, System.currentTimeMillis() - j);
    }

    public void k(byte b10) {
        ((Parcel) this.f28400a).writeByte(b10);
    }

    public void l(float f10) {
        ((Parcel) this.f28400a).writeFloat(f10);
    }

    public void m(long j) {
        long jB = n.b(j);
        byte b10 = 0;
        if (!m2.o.a(jB, 0L)) {
            if (m2.o.a(jB, 4294967296L)) {
                b10 = 1;
            } else if (m2.o.a(jB, 8589934592L)) {
                b10 = 2;
            }
        }
        k(b10);
        if (m2.o.a(n.b(j), 0L)) {
            return;
        }
        l(n.c(j));
    }

    /* JADX WARN: Code duplicated, block: B:105:0x015f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x014c A[PHI: r8 r17
      0x014c: PHI (r8v13 int) = (r8v10 int), (r8v12 int), (r8v15 int) binds: [B:92:0x0149, B:87:0x013d, B:81:0x012a] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r17v1 n6.c) = (r17v0 n6.c), (r17v0 n6.c), (r17v2 n6.c) binds: [B:92:0x0149, B:87:0x013d, B:81:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x0154  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public c n(i iVar, b bVar, q6.g gVar, q6.f fVar) {
        c cVarB;
        c cVar;
        int i4;
        ?? r10;
        boolean zEquals;
        c cVar2;
        if (iVar.f29689n.f29640a) {
            e eVar = (e) ((e6.i) this.f28400a).f20742c.getValue();
            if (eVar != null) {
                cVarB = eVar.f28401a.b(bVar);
                if (cVarB == null) {
                    a8.g gVar2 = eVar.f28402b;
                    synchronized (gVar2) {
                        try {
                            ArrayList arrayList = (ArrayList) ((LinkedHashMap) gVar2.f296c).get(bVar);
                            cVar2 = null;
                            if (arrayList != null) {
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    g gVar3 = (g) arrayList.get(i10);
                                    Bitmap bitmap = (Bitmap) gVar3.f28407b.get();
                                    c cVar3 = bitmap != null ? new c(bitmap, gVar3.f28408c) : null;
                                    if (cVar3 != null) {
                                        cVar2 = cVar3;
                                        break;
                                    }
                                }
                                int i11 = gVar2.f295b;
                                gVar2.f295b = i11 + 1;
                                if (i11 >= 10) {
                                    gVar2.b();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    cVarB = cVar2;
                }
            } else {
                cVarB = null;
            }
            if (cVarB != null) {
                Bitmap bitmap2 = cVarB.f28398a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (config != Bitmap.Config.HARDWARE || iVar.f29686k) {
                    Object obj = cVarB.f28399b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (!m.a(gVar, q6.g.f30362c)) {
                        String str = (String) bVar.f28397b.get("coil#transformation_size");
                        if (str != null) {
                            zEquals = str.equals(gVar.toString());
                        } else {
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            t5 t5Var = gVar.f30363a;
                            int i12 = t5Var instanceof q6.a ? ((q6.a) t5Var).f30352h : Integer.MAX_VALUE;
                            t5 t5Var2 = gVar.f30364b;
                            int i13 = t5Var2 instanceof q6.a ? ((q6.a) t5Var2).f30352h : Integer.MAX_VALUE;
                            double dF = d9.a.f(width, height, i12, i13, fVar);
                            boolean zA = t6.d.a(iVar);
                            if (zA) {
                                double d10 = dF > 1.0d ? 1.0d : dF;
                                cVar = null;
                                if (Math.abs(((double) i12) - (((double) width) * d10)) <= 1.0d || Math.abs(((double) i13) - (d10 * ((double) height))) <= 1.0d) {
                                    i4 = 1;
                                } else {
                                    i4 = 1;
                                    if ((dF == 1.0d && !zA) || (dF > 1.0d && zBooleanValue)) {
                                    }
                                }
                            } else {
                                cVar = null;
                                if (i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE) {
                                    i4 = 1;
                                } else {
                                    int iAbs = Math.abs(i12 - width);
                                    i4 = 1;
                                    if (iAbs > 1) {
                                        r10 = dF == 1.0d ? 0 : 0;
                                    }
                                }
                                if (i13 != Integer.MIN_VALUE && i13 != Integer.MAX_VALUE && Math.abs(i13 - height) > i4) {
                                    if (dF == 1.0d) {
                                    }
                                }
                            }
                            r10 = i4;
                        }
                    } else if (zBooleanValue) {
                        cVar = null;
                    } else {
                        i4 = 1;
                        cVar = null;
                        r10 = i4;
                    }
                    if (r10 != 0) {
                        return cVarB;
                    }
                    return cVar;
                }
                zEquals = false;
                cVar = null;
                r10 = zEquals;
                if (r10 != 0) {
                    return cVarB;
                }
                return cVar;
            }
        }
        return null;
    }

    public b o(i iVar, Object obj, p6.m mVar, e6.c cVar) {
        String strA;
        Map linkedHashMap;
        iVar.getClass();
        List list = iVar.f29682f;
        List list2 = ((e6.i) this.f28400a).f20745f.f20724c;
        int size = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                strA = null;
                break;
            }
            vf.g gVar = (vf.g) list2.get(i4);
            l6.b bVar = (l6.b) gVar.f34445a;
            if (((Class) gVar.f34446b).isAssignableFrom(obj.getClass())) {
                m.d(bVar, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                strA = bVar.a(obj, mVar);
                if (strA != null) {
                    break;
                }
            }
            i4++;
        }
        if (strA == null) {
            return null;
        }
        Map map = iVar.f29699x.f29718a;
        boolean zIsEmpty = map.isEmpty();
        u uVar = u.f35061a;
        if (zIsEmpty) {
            linkedHashMap = uVar;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
        }
        if (list.isEmpty() && linkedHashMap.isEmpty()) {
            return new b(strA, uVar);
        }
        LinkedHashMap linkedHashMapZ0 = z.z0(linkedHashMap);
        if (!list.isEmpty()) {
            if (list.size() > 0) {
                list.get(0).getClass();
                throw new ClassCastException();
            }
            linkedHashMapZ0.put("coil#transformation_size", mVar.f29706d.toString());
        }
        return new b(strA, linkedHashMapZ0);
    }

    public JSONObject q() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.f28400a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(hb.f.j(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e10) {
                        e = e10;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        hb.f.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    hb.f.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            hb.f.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            hb.f.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void r(i41 i41Var) {
        com.google.android.gms.common.api.internal.r rVar = (com.google.android.gms.common.api.internal.r) this.f28400a;
        rVar.getClass();
        String str = i41Var.f8916b;
        int i4 = i41Var.f8915a;
        if (!TextUtils.isEmpty(str)) {
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15172qd)).booleanValue()) {
                rVar.f6033b = str;
            }
        }
        switch (i4) {
            case 8152:
                rVar.f("onLMDOverlayOpened", new HashMap());
                break;
            case 8153:
                rVar.f("onLMDOverlayClicked", new HashMap());
                break;
            case 8155:
                rVar.f("onLMDOverlayClose", new HashMap());
                break;
            case 8157:
                rVar.f6033b = null;
                rVar.f6034c = null;
                rVar.f6032a = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap map = new HashMap();
                map.put("error", String.valueOf(i4));
                rVar.f("onLMDOverlayFailedToOpen", map);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        k kVar = (k) task.getResult();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(ra.e.e(((ab.d) this.f28400a).f334c));
        String str = kVar.f37080a;
        w8.z.h(str);
        firebaseAuth.getClass();
        w8.z.e(str);
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth.f18328e;
        ra.e eVar = firebaseAuth.f18324a;
        fVar.getClass();
        l lVar = new l(str, 4);
        lVar.e(eVar);
        return fVar.r(lVar);
    }

    @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
    public ViewWithFragmentComponentBuilder view(View view) {
        view.getClass();
        this.f28400a = view;
        return this;
    }

    public d(int i4) {
        switch (i4) {
            case 13:
                this.f28400a = new AtomicInteger(0);
                break;
            case 19:
                this.f28400a = new wf.k();
                break;
            default:
                this.f28400a = l3.t(Looper.getMainLooper());
                break;
        }
    }
}
