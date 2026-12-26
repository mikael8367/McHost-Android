package nb;

import a6.o;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.n0;
import b2.j;
import b2.u;
import cf.c1;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.ed;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.t9;
import com.google.android.gms.internal.consent_sdk.a0;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.c7;
import com.google.android.gms.internal.consent_sdk.d7;
import com.google.android.gms.internal.consent_sdk.p;
import com.google.android.gms.internal.consent_sdk.y5;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.c0;
import com.google.android.gms.internal.p000firebaseauthapi.f0;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.internal.p000firebaseauthapi.k0;
import com.google.android.gms.internal.p000firebaseauthapi.l0;
import com.google.android.gms.internal.p000firebaseauthapi.m0;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.internal.p000firebaseauthapi.w;
import com.google.android.gms.internal.p000firebaseauthapi.y;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import d7.r;
import hb.i;
import hb.t;
import ic.v;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
import jb.d;
import jb.e;
import jb.f;
import jb.n;
import kb.a1;
import kb.d0;
import kb.e1;
import kb.h0;
import kb.h1;
import kb.i1;
import kb.j2;
import kb.k1;
import kb.l1;
import kb.q2;
import kb.s0;
import kb.t0;
import kb.u0;
import kb.v0;
import kb.w0;
import kb.y0;
import kb.z0;
import q1.q0;
import wf.m;
import wf.q;
import y.g;
import y.h;
import y.k;
import z.s;
import za.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements c7, c0 {
    public Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f28444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f28445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f28446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f28448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f28449f;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f28444a = obj;
        this.f28445b = obj2;
        this.f28446c = obj3;
        this.f28447d = obj4;
        this.f28448e = obj5;
        this.f28449f = obj6;
        this.C = obj7;
    }

    public static t0 a(t0 t0Var, f fVar, c cVar, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        s0 s0VarA = t0Var.a();
        String strC = ((d) fVar.f24929b).c();
        if (strC != null) {
            s0VarA.f25827e = new h1(strC);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        z zVar = (z) cVar.f28447d;
        if (map.isEmpty()) {
            e eVar = (e) ((AtomicMarkableReference) zVar.f6057b).getReference();
            synchronized (eVar) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(eVar.f24924a));
            }
        } else {
            e eVar2 = (e) ((AtomicMarkableReference) zVar.f6057b).getReference();
            synchronized (eVar2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar2.f24924a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strA = e.a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strA)) {
                    map2.put(strA, e.a(1024, (String) entry.getValue()));
                } else {
                    i4++;
                }
            }
            if (i4 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i4 + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List listI = i(mapUnmodifiableMap2);
        e eVar3 = (e) ((AtomicMarkableReference) ((z) cVar.f28448e).f6057b).getReference();
        synchronized (eVar3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(eVar3.f24924a));
        }
        List listI2 = i(mapUnmodifiableMap3);
        if (!listI.isEmpty() || !listI2.isEmpty()) {
            u0 u0VarA = t0Var.f25838c.a();
            u0VarA.f25850b = listI;
            u0VarA.f25851c = listI2;
            s0VarA.f25825c = u0VarA.a();
        }
        return s0VarA.a();
    }

    public static q2 b(t0 t0Var, c cVar) {
        List listA = ((ed) cVar.f28449f).a();
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < listA.size(); i4++) {
            n nVar = (n) listA.get(i4);
            nVar.getClass();
            i1 i1Var = new i1();
            jb.b bVar = (jb.b) nVar;
            String str = bVar.f24919e;
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            String str2 = bVar.f24916b;
            if (str2 == null) {
                throw new NullPointerException("Null rolloutId");
            }
            i1Var.f25673a = new k1(str2, str);
            String str3 = bVar.f24917c;
            if (str3 == null) {
                throw new NullPointerException("Null parameterKey");
            }
            i1Var.f25674b = str3;
            String str4 = bVar.f24918d;
            if (str4 == null) {
                throw new NullPointerException("Null parameterValue");
            }
            i1Var.f25675c = str4;
            i1Var.f25676d = bVar.f24920f;
            i1Var.f25677e = (byte) (i1Var.f25677e | 1);
            arrayList.add(i1Var.a());
        }
        if (arrayList.isEmpty()) {
            return t0Var;
        }
        s0 s0VarA = t0Var.a();
        s0VarA.f25828f = new l1(arrayList);
        return s0VarA.a();
    }

    public static String d(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i4 = bufferedInputStream.read(bArr);
                    if (i4 == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i4);
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            bufferedInputStream.close();
            throw th5;
        }
    }

    public static c e(Context context, hb.z zVar, c cVar, c10 c10Var, f fVar, c cVar2, com.google.android.gms.internal.p000firebaseauthapi.f fVar2, com.google.android.gms.internal.consent_sdk.d dVar, j7 j7Var, i iVar, ib.d dVar2) {
        t tVar = new t(context, zVar, c10Var, fVar2, dVar);
        a aVar = new a(cVar, dVar, iVar);
        lb.c cVar3 = ob.a.f28580b;
        r.b(context);
        return new c(tVar, aVar, new ob.a(new ob.c(r.a().c(new b7.a(ob.a.f28581c, ob.a.f28582d)).a("FIREBASE_CRASHLYTICS_REPORT", new a7.c("json"), ob.a.f28583e), dVar.b(), j7Var)), fVar, cVar2, zVar, dVar2);
    }

    public static List i(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                throw new NullPointerException("Null value");
            }
            arrayList.add(new h0(str, str2));
        }
        Collections.sort(arrayList, new j(3));
        return Collections.unmodifiableList(arrayList);
    }

    public static synchronized void l(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean m(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m(file2);
            }
        }
        return file.delete();
    }

    public static List n(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public void c(String str) {
        File file = new File((File) this.f28445b, str);
        if (file.exists() && m(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void f(y yVar) {
        String str = (String) this.f28446c;
        String str2 = (String) this.f28444a;
        List list = ((k0) yVar).f16559a.f16586a;
        if (list == null || list.isEmpty()) {
            ((c0) this.f28445b).zza("No users.");
            return;
        }
        m0 m0Var = (m0) list.get(0);
        l0 l0Var = m0Var.f16629f;
        List list2 = l0Var != null ? l0Var.f16586a : null;
        if (list2 != null && !list2.isEmpty()) {
            if (TextUtils.isEmpty(str2)) {
                ((com.google.android.gms.internal.p000firebaseauthapi.s0) list2.get(0)).f16794e = str;
            } else {
                for (int i4 = 0; i4 < list2.size(); i4++) {
                    if (((com.google.android.gms.internal.p000firebaseauthapi.s0) list2.get(i4)).f16793d.equals(str2)) {
                        ((com.google.android.gms.internal.p000firebaseauthapi.s0) list2.get(i4)).f16794e = str;
                        break;
                    }
                }
            }
        }
        m0Var.j = ((Boolean) this.f28447d).booleanValue();
        m0Var.f16633k = (za.z) this.f28448e;
        ((bc0) this.f28449f).l((p0) this.C, m0Var);
    }

    public ApplicationExitInfo g(String str, List list, Predicate predicate) {
        long jLastModified = ((a) this.f28445b).f28440b.h(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoE = u.e(it.next());
            if (applicationExitInfoE.getTimestamp() >= jLastModified && predicate.test(applicationExitInfoE)) {
                return applicationExitInfoE;
            }
        }
        return null;
    }

    public File h(String str, String str2) {
        File file = new File((File) this.f28447d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void j(int i4, int i10, int i11, ArrayList arrayList, t9 t9Var, boolean z2, boolean z8, boolean z10) throws Throwable {
        Throwable th2;
        ArrayList arrayList2;
        int i12;
        int i13;
        ArrayList arrayList3 = (ArrayList) this.f28448e;
        ArrayList arrayList4 = (ArrayList) this.f28447d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.f28446c;
        ArrayList arrayList5 = (ArrayList) this.C;
        ArrayList arrayList6 = (ArrayList) this.f28449f;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28444a;
        s sVar = (s) this.f28445b;
        j0 j0Var = ((k) t9Var.f13174i).f36294d;
        this.f28445b = j0Var;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = size;
            y.r rVar = (y.r) arrayList.get(i14);
            int i16 = i14;
            ArrayList arrayList7 = arrayList5;
            int i17 = 0;
            for (int size2 = rVar.f36328b.size(); i17 < size2; size2 = size2) {
                ((q0) rVar.f36328b.get(i17)).F();
                i17++;
            }
            i14 = i16 + 1;
            size = i15;
            arrayList5 = arrayList7;
        }
        ArrayList arrayList8 = arrayList5;
        if (linkedHashMap.isEmpty()) {
            linkedHashMap.clear();
            this.f28445b = z.e.f36816b;
            return;
        }
        int i18 = z2 ? i11 : i10;
        if (z2) {
            c1.a(0, i4);
        } else {
            c1.a(i4, 0);
        }
        boolean z11 = z8 || !z10;
        linkedHashSet.addAll(linkedHashMap.keySet());
        int size3 = arrayList.size();
        int i19 = 0;
        while (i19 < size3) {
            int i20 = i19;
            y.r rVar2 = (y.r) arrayList.get(i19);
            boolean z12 = z11;
            Object obj = rVar2.j;
            int i21 = size3;
            List list = rVar2.f36328b;
            linkedHashSet.remove(obj);
            int size4 = list.size();
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            for (int i22 = 0; i22 < size4; i22++) {
                ((q0) list.get(i22)).F();
            }
            linkedHashMap.remove(rVar2.j);
            i19 = i20 + 1;
            z11 = z12;
            size3 = i21;
            linkedHashSet = linkedHashSet2;
        }
        LinkedHashSet linkedHashSet3 = linkedHashSet;
        boolean z13 = z11;
        if (!z13 || sVar == null) {
            th2 = null;
        } else {
            int i23 = 1;
            if (arrayList4.size() > 1) {
                q.X(arrayList4, new h(sVar, i23));
            }
            if (arrayList4.size() > 0) {
                y.r rVar3 = (y.r) arrayList4.get(0);
                int i24 = 0 - rVar3.f36340o;
                g gVar = (g) wf.z.m0(rVar3.j, linkedHashMap);
                long jA = rVar3.a(0);
                if (rVar3.f36329c) {
                    int i25 = m2.i.f28111c;
                    c1.a((int) (jA >> 32), i24);
                } else {
                    int i26 = m2.i.f28111c;
                    c1.a(i24, (int) (jA & 4294967295L));
                }
                gVar.getClass();
                throw null;
            }
            th2 = null;
            if (arrayList3.size() > 1) {
                i13 = 0;
                q.X(arrayList3, new h(sVar, i13));
            } else {
                i13 = 0;
            }
            if (arrayList3.size() > 0) {
                y.r rVar4 = (y.r) arrayList3.get(i13);
                int i27 = rVar4.f36340o;
                g gVar2 = (g) wf.z.m0(rVar4.j, linkedHashMap);
                long jA2 = rVar4.a(i13);
                if (rVar4.f36329c) {
                    int i28 = m2.i.f28111c;
                    c1.a((int) (jA2 >> 32), i18);
                } else {
                    int i29 = m2.i.f28111c;
                    c1.a(i18, (int) (jA2 & 4294967295L));
                }
                gVar2.getClass();
                throw null;
            }
        }
        for (Object obj2 : linkedHashSet3) {
            int iA = j0Var.a(obj2);
            if (iA != -1) {
                t9Var.d(iA).f36342q = true;
                ((g) wf.z.m0(obj2, linkedHashMap)).getClass();
                throw th2;
            }
            linkedHashMap.remove(obj2);
        }
        int i30 = 1;
        if (arrayList6.size() > 1) {
            q.X(arrayList6, new y.i(j0Var, i30));
        }
        int size5 = arrayList6.size();
        int i31 = 0;
        for (int i32 = 0; i32 < size5; i32++) {
            y.r rVar5 = (y.r) arrayList6.get(i32);
            i31 += rVar5.f36340o;
            rVar5.c(z8 ? ((y.r) m.k0(arrayList)).f36338m - i31 : 0 - i31, i10, i11);
            if (z13) {
                p(rVar5);
                throw th2;
            }
        }
        if (arrayList8.size() > 1) {
            arrayList2 = arrayList8;
            q.X(arrayList2, new y.i(j0Var, 0));
        } else {
            arrayList2 = arrayList8;
        }
        int size6 = arrayList2.size();
        int i33 = 0;
        for (int i34 = 0; i34 < size6; i34++) {
            y.r rVar6 = (y.r) arrayList2.get(i34);
            if (z8) {
                y.r rVar7 = (y.r) m.t0(arrayList);
                i12 = rVar7.f36338m + rVar7.f36340o + i33;
            } else {
                i12 = i18 + i33;
            }
            i33 += rVar6.f36340o;
            rVar6.c(i12, i10, i11);
            if (z13) {
                p(rVar6);
                throw th2;
            }
        }
        kotlin.jvm.internal.m.f(arrayList6, "<this>");
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList2);
        arrayList4.clear();
        arrayList3.clear();
        arrayList6.clear();
        arrayList2.clear();
        linkedHashSet3.clear();
    }

    public void k(Throwable th2, Thread thread, String str, final jb.c cVar, boolean z2) {
        final boolean zEquals = str.equals("crash");
        t tVar = (t) this.f28444a;
        long j = cVar.f24922b;
        Context context = tVar.f23335a;
        int i4 = context.getResources().getConfiguration().orientation;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = tVar.f23338d;
        Stack stack = new Stack();
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        v vVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            vVar = new v(th3.getLocalizedMessage(), th3.getClass().getName(), fVar.d(th3.getStackTrace()), vVar, 10);
        }
        v vVar2 = vVar;
        s0 s0Var = new s0();
        s0Var.f25824b = str;
        s0Var.f25823a = j;
        s0Var.f25829g = (byte) (s0Var.f25829g | 1);
        j2 j2VarD = eb.d.f20845b.d(context);
        int i10 = ((e1) j2VarD).f25626c;
        Boolean boolValueOf = i10 > 0 ? Boolean.valueOf(i10 != 100) : null;
        ArrayList arrayListC = eb.d.c(context);
        byte b10 = (byte) 1;
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) vVar2.f23815d;
        String name = thread.getName();
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        byte b11 = (byte) 1;
        List listD = t.d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        if (b11 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if (b11 == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
        }
        arrayList.add(new a1(name, 4, listD));
        if (z2) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrD = fVar.d(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        throw new NullPointerException("Null name");
                    }
                    List listD2 = t.d(stackTraceElementArrD, 0);
                    if (listD2 == null) {
                        throw new NullPointerException("Null frames");
                    }
                    if (b11 != 1) {
                        StringBuilder sb3 = new StringBuilder();
                        if (b11 == 0) {
                            sb3.append(" importance");
                        }
                        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb3));
                    }
                    arrayList.add(new a1(name2, 0, listD2));
                }
                it = it;
                fVar = fVar;
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        y0 y0VarC = t.c(vVar2, 0);
        z0 z0VarE = t.e();
        List listA = tVar.a();
        if (listA == null) {
            throw new NullPointerException("Null binaries");
        }
        w0 w0Var = new w0(listUnmodifiableList, y0VarC, null, null, z0VarE, listA);
        if (b10 != 1) {
            StringBuilder sb4 = new StringBuilder();
            if (b10 == 0) {
                sb4.append(" uiOrientation");
            }
            throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb4));
        }
        s0Var.f25825c = new v0(w0Var, null, null, boolValueOf, j2VarD, arrayListC, i4);
        s0Var.f25826d = tVar.b(i4);
        t0 t0VarA = s0Var.a();
        Map map = cVar.f24923c;
        f fVar2 = (f) this.f28447d;
        c cVar2 = (c) this.f28448e;
        final q2 q2VarB = b(a(t0VarA, fVar2, cVar2, map), cVar2);
        if (z2) {
            ((a) this.f28445b).e(q2VarB, cVar.f24921a, zEquals);
        } else {
            ((ib.d) this.C).f23722b.a(new Runnable() { // from class: hb.d0
                @Override // java.lang.Runnable
                public final void run() {
                    nb.c cVar3 = this.f23264a;
                    cVar3.getClass();
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                    }
                    ((nb.a) cVar3.f28445b).e(q2VarB, cVar.f24921a, zEquals);
                }
            });
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:? -> B:37:0x0132). Please report as a decompilation issue!!! */
    public Task o(String str, Executor executor) {
        ArrayBlockingQueue arrayBlockingQueue;
        TaskCompletionSource taskCompletionSource;
        ArrayList arrayListC = ((a) this.f28445b).c();
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i4 = 0;
        while (i4 < size) {
            int i10 = i4 + 1;
            File file = (File) arrayListC.get(i4);
            try {
                lb.c cVar = a.f28436g;
                String strF = a.f(file);
                cVar.getClass();
                arrayList.add(new hb.a(lb.c.j(strF), file.getName(), file));
            } catch (IOException e10) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
            i4 = i10;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj = arrayList.get(i11);
            i11++;
            hb.a aVar = (hb.a) obj;
            if (str == null || str.equals(aVar.f23250b)) {
                ob.a aVar2 = (ob.a) this.f28446c;
                d0 d0Var = aVar.f23249a;
                if (d0Var.f25600f == null || d0Var.f25601g == null) {
                    hb.y yVarB = ((hb.z) this.f28449f).b(true);
                    d0 d0Var2 = aVar.f23249a;
                    String str2 = yVarB.f23358a;
                    kb.c0 c0VarA = d0Var2.a();
                    c0VarA.f25571e = str2;
                    d0 d0VarA = c0VarA.a();
                    String str3 = yVarB.f23359b;
                    kb.c0 c0VarA2 = d0VarA.a();
                    c0VarA2.f25572f = str3;
                    aVar = new hb.a(c0VarA2.a(), aVar.f23250b, aVar.f23251c);
                }
                boolean z2 = str != null;
                ob.c cVar2 = aVar2.f28584a;
                ArrayBlockingQueue arrayBlockingQueue2 = cVar2.f28594f;
                synchronized (arrayBlockingQueue2) {
                    try {
                        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                        if (z2) {
                            ((AtomicInteger) cVar2.f28597i.f16542b).getAndIncrement();
                            if (cVar2.f28594f.size() < cVar2.f28593e) {
                                eb.d dVar = eb.d.f20844a;
                                dVar.b("Enqueueing report: " + aVar.f23250b);
                                dVar.b("Queue size: " + cVar2.f28594f.size());
                                arrayBlockingQueue = arrayBlockingQueue2;
                                try {
                                    taskCompletionSource = taskCompletionSource2;
                                    cVar2.f28595g.execute(new n0(13, cVar2, aVar, taskCompletionSource2, false));
                                    dVar.b("Closing task for report: " + aVar.f23250b);
                                    taskCompletionSource.trySetResult(aVar);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                taskCompletionSource = taskCompletionSource2;
                                cVar2.a();
                                String str4 = "Dropping report due to queue being full: " + aVar.f23250b;
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    Log.d("FirebaseCrashlytics", str4, null);
                                }
                                ((AtomicInteger) cVar2.f28597i.f16543c).getAndIncrement();
                                taskCompletionSource.trySetResult(aVar);
                            }
                        } else {
                            taskCompletionSource = taskCompletionSource2;
                            cVar2.b(aVar, taskCompletionSource);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        arrayBlockingQueue = arrayBlockingQueue2;
                        throw th;
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new o(this, 20)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }

    public void p(y.r rVar) {
        ((g) wf.z.m0(rVar.j, (LinkedHashMap) this.f28444a)).getClass();
        throw null;
    }

    public void q(v7.n nVar, c0 c0Var) {
        w8.z.h(nVar);
        if (((za.a) nVar.f34146d) != null) {
            r().f34994f = ((za.a) nVar.f34146d).D;
        }
        w wVar = (w) this.f28445b;
        b8.H(wVar.i("/getOobConfirmationCode", (String) this.f28444a), nVar, c0Var, new com.google.android.gms.internal.p000firebaseauthapi.n0(), (we.d) wVar.f12058c);
    }

    public we.d r() {
        if (((we.d) this.C) == null) {
            ra.e eVar = (ra.e) this.f28449f;
            String strK = ((r9) this.f28448e).k();
            eVar.a();
            this.C = new we.d(eVar.f31526a, eVar, strK);
        }
        return (we.d) this.C;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        ((c0) this.f28445b).zza(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public Object zzb() {
        Application application = (Application) ((d7) this.f28444a).zzb();
        return new com.google.android.gms.internal.consent_sdk.m(application, (com.google.android.gms.internal.consent_sdk.u) ((b7) this.f28446c).zzb(), (com.google.android.gms.internal.consent_sdk.h) ((d7) this.f28447d).zzb(), (com.google.android.gms.internal.consent_sdk.r) ((y5) this.f28448e).f16148b, (p) this.f28449f, (a0) ((d7) this.C).zzb());
    }

    public c(ra.e eVar, r9 r9Var) {
        this.f28449f = eVar;
        eVar.a();
        String str = eVar.f31528c.f31540a;
        this.f28444a = str;
        eVar.a();
        eVar.f31528c.getClass();
        this.f28448e = r9Var;
        this.f28447d = null;
        this.f28445b = null;
        this.f28446c = null;
        String strX = b8.X("firebear.secureToken");
        if (TextUtils.isEmpty(strX)) {
            q.e eVar2 = f0.f16408a;
            synchronized (eVar2) {
                if (eVar2.get(str) != null) {
                    throw new ClassCastException();
                }
            }
            strX = "https://securetoken.googleapis.com/v1";
        } else {
            Log.e("LocalClient", "Found hermetic configuration for secureToken URL: " + strX);
        }
        if (((w) this.f28447d) == null) {
            this.f28447d = new w(strX, r());
        }
        String strX2 = b8.X("firebear.identityToolkit");
        if (TextUtils.isEmpty(strX2)) {
            f0.b(str);
            strX2 = "https://www.googleapis.com/identitytoolkit/v3/relyingparty";
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkit URL: " + strX2);
        }
        if (((w) this.f28445b) == null) {
            this.f28445b = new w(strX2, r());
        }
        String strX3 = b8.X("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(strX3)) {
            q.e eVar3 = f0.f16408a;
            synchronized (eVar3) {
                if (eVar3.get(str) != null) {
                    throw new ClassCastException();
                }
            }
            strX3 = "https://identitytoolkit.googleapis.com/v2";
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkitV2 URL: " + strX3);
        }
        if (((w) this.f28446c) == null) {
            this.f28446c = new w(strX3, r());
        }
        ((x) eVar.b(x.class)).getClass();
        q.e eVar4 = f0.f16409b;
        synchronized (eVar4) {
            try {
                if (eVar4.containsKey(str)) {
                    ((List) eVar4.get(str)).add(new WeakReference(this));
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new WeakReference(this));
                    eVar4.put(str, arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public c(i7 i7Var, c0 c0Var, String str, String str2, Boolean bool, za.z zVar, bc0 bc0Var, p0 p0Var) {
        this.f28445b = c0Var;
        this.f28444a = str;
        this.f28446c = str2;
        this.f28447d = bool;
        this.f28448e = zVar;
        this.f28449f = bc0Var;
        this.C = p0Var;
    }

    public c() {
        this.f28444a = new LinkedHashMap();
        this.f28446c = new LinkedHashSet();
        this.f28447d = new ArrayList();
        this.f28448e = new ArrayList();
        this.f28449f = new ArrayList();
        this.C = new ArrayList();
    }

    public c(Context context) {
        String string;
        String strReplaceAll;
        String str = ((e1) eb.d.f20845b.d(context)).f25624a;
        this.f28444a = str;
        File filesDir = context.getFilesDir();
        this.f28445b = filesDir;
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            if (str.length() > 40) {
                strReplaceAll = hb.f.i(str);
            } else {
                strReplaceAll = str.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb2.append(strReplaceAll);
            string = sb2.toString();
        } else {
            string = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, string);
        l(file);
        this.f28446c = file;
        File file2 = new File(file, "open-sessions");
        l(file2);
        this.f28447d = file2;
        File file3 = new File(file, "reports");
        l(file3);
        this.f28448e = file3;
        File file4 = new File(file, "priority-reports");
        l(file4);
        this.f28449f = file4;
        File file5 = new File(file, "native-reports");
        l(file5);
        this.C = file5;
    }

    public c(String str, c cVar, ib.d dVar) {
        this.f28447d = new z(this, false);
        this.f28448e = new z(this, true);
        this.f28449f = new ed(1);
        this.C = new AtomicMarkableReference(null, false);
        this.f28444a = str;
        this.f28445b = new jb.h(cVar);
        this.f28446c = dVar;
    }
}
