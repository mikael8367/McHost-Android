package hb;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.StatFs;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.cm;
import com.google.android.gms.internal.ads.ed;
import com.google.android.gms.internal.ads.qa;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import kb.d1;
import kb.e1;
import kb.f0;
import kb.g0;
import kb.k0;
import kb.l0;
import kb.m0;
import kb.m1;
import kb.n0;
import kb.o0;
import kb.o1;
import kb.p1;
import kb.q0;
import kb.q1;
import kb.r1;
import kb.s0;
import kb.s1;
import kb.t0;
import kb.t2;
import kb.u2;
import kb.v0;
import kb.w0;
import kb.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final g f23291r = new g(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Charset f23292s = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f23294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f23295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nb.c f23296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ib.d f23297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f23298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final nb.c f23299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c10 f23300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jb.f f23301i;
    public final eb.b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final fb.a f23302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f23303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final nb.c f23304m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f23305n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TaskCompletionSource f23306o = new TaskCompletionSource();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TaskCompletionSource f23307p = new TaskCompletionSource();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TaskCompletionSource f23308q = new TaskCompletionSource();

    public n(Context context, z zVar, v vVar, nb.c cVar, com.google.android.gms.internal.p000firebaseauthapi.f fVar, c10 c10Var, nb.c cVar2, jb.f fVar2, nb.c cVar3, eb.b bVar, fb.a aVar, i iVar, ib.d dVar) {
        new AtomicBoolean(false);
        this.f23293a = context;
        this.f23298f = zVar;
        this.f23294b = vVar;
        this.f23299g = cVar;
        this.f23295c = fVar;
        this.f23300h = c10Var;
        this.f23296d = cVar2;
        this.f23301i = fVar2;
        this.j = bVar;
        this.f23302k = aVar;
        this.f23303l = iVar;
        this.f23304m = cVar3;
        this.f23297e = dVar;
    }

    public static Task a(n nVar) {
        Task taskCall;
        nVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : nb.c.n(((File) nVar.f23299g.f28446c).listFiles(f23291r))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    taskCall = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    taskCall = Tasks.call(new ScheduledThreadPoolExecutor(1), new m(nVar, j));
                }
                arrayList.add(taskCall);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0643  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [int] */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r33v0, types: [boolean] */
    public final void b(boolean z2, com.google.android.gms.internal.consent_sdk.d dVar, boolean z8) throws Throwable {
        Context context;
        nb.c cVar;
        ArrayList arrayList;
        int i4;
        Throwable th2;
        boolean z10;
        String str;
        String strSubstring;
        boolean z11;
        String[] list;
        List listB;
        String strD;
        List listUnmodifiableList;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        eb.b bVar = this.j;
        String str2 = "activity";
        Context context2 = this.f23293a;
        nb.c cVar2 = this.f23299g;
        ib.d.a();
        final nb.c cVar3 = this.f23304m;
        ArrayList arrayList2 = new ArrayList(((nb.a) cVar3.f28445b).d());
        if (arrayList2.size() <= z2) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z2 == true ? 1 : 0);
        int i10 = 4;
        if (z8 && dVar.b().f29897b.f8191b) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                List historicalProcessExitReasons = ((ActivityManager) context2.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    jb.f fVar = new jb.f(cVar2);
                    fVar.f24929b = jb.f.f24927c;
                    if (str3 != null) {
                        fVar.f24929b = new jb.m(cVar2.h(str3, "userlog"));
                    }
                    ib.d dVar2 = this.f23297e;
                    jb.h hVar = new jb.h(cVar2);
                    nb.c cVar4 = new nb.c(str3, cVar2, dVar2);
                    ((jb.e) ((AtomicMarkableReference) ((com.google.android.gms.common.api.internal.z) cVar4.f28447d).f6057b).getReference()).c(hVar.c(str3, false));
                    ((jb.e) ((AtomicMarkableReference) ((com.google.android.gms.common.api.internal.z) cVar4.f28448e).f6057b).getReference()).c(hVar.c(str3, true));
                    ((AtomicMarkableReference) cVar4.C).set(hVar.d(str3), false);
                    ed edVar = (ed) cVar4.f28449f;
                    File fileH = cVar2.h(str3, "rollouts-state");
                    if (!fileH.exists() || fileH.length() == 0) {
                        cVar = cVar2;
                        arrayList = arrayList2;
                        jb.h.g(fileH, "The file has a length of zero for session: " + str3);
                        listB = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(fileH);
                            try {
                                try {
                                    arrayList = arrayList2;
                                    try {
                                        listB = jb.h.b(f.j(fileInputStream2));
                                        cVar = cVar2;
                                        try {
                                            String str4 = "Loaded rollouts state:\n" + listB + "\nfor session " + str3;
                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                Log.d("FirebaseCrashlytics", str4, null);
                                            }
                                            f.b(fileInputStream2, "Failed to close rollouts state file.");
                                        } catch (Exception e10) {
                                            e = e10;
                                            Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                            jb.h.f(fileH);
                                            f.b(fileInputStream2, "Failed to close rollouts state file.");
                                            listB = Collections.EMPTY_LIST;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        cVar = cVar2;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    cVar = cVar2;
                                    arrayList = arrayList2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream = fileInputStream2;
                                f.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            cVar = cVar2;
                            arrayList = arrayList2;
                            fileInputStream2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = null;
                            f.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    edVar.b(listB);
                    final int i12 = 0;
                    ApplicationExitInfo applicationExitInfoG = cVar3.g(str3, historicalProcessExitReasons, new Predicate() { // from class: hb.b0
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
                            switch (i12) {
                                case 0:
                                    return applicationExitInfo.getReason() == 6;
                                default:
                                    return (applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM")) || (applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL);
                            }
                        }
                    });
                    if (applicationExitInfoG == null) {
                        String strH = l.c.h("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strH, null);
                        }
                        str2 = "activity";
                        context = context2;
                    } else {
                        t tVar = (t) cVar3.f28444a;
                        try {
                            InputStream traceInputStream = applicationExitInfoG.getTraceInputStream();
                            strD = traceInputStream != null ? nb.c.d(traceInputStream) : null;
                        } catch (IOException e14) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + applicationExitInfoG.toString() + " Error: " + e14, null);
                        }
                        kb.e0 e0Var = new kb.e0();
                        e0Var.f25618d = applicationExitInfoG.getImportance();
                        e0Var.j = (byte) (e0Var.j | 4);
                        String processName = applicationExitInfoG.getProcessName();
                        if (processName == null) {
                            throw new NullPointerException("Null processName");
                        }
                        e0Var.f25616b = processName;
                        e0Var.f25617c = applicationExitInfoG.getReason();
                        e0Var.j = (byte) (e0Var.j | 2);
                        e0Var.f25621g = applicationExitInfoG.getTimestamp();
                        e0Var.j = (byte) (e0Var.j | 32);
                        e0Var.f25615a = applicationExitInfoG.getPid();
                        e0Var.j = (byte) (e0Var.j | 1);
                        e0Var.f25619e = applicationExitInfoG.getPss();
                        e0Var.j = (byte) (e0Var.j | 8);
                        e0Var.f25620f = applicationExitInfoG.getRss();
                        e0Var.j = (byte) (e0Var.j | 16);
                        e0Var.f25622h = strD;
                        f0 f0VarA = e0Var.a();
                        int i13 = tVar.f23335a.getResources().getConfiguration().orientation;
                        s0 s0Var = new s0();
                        s0Var.f25824b = "anr";
                        long j = f0VarA.f25637g;
                        s0Var.f25823a = j;
                        s0Var.f25829g = (byte) (s0Var.f25829g | 1);
                        c10 c10Var = tVar.f23337c;
                        if (!tVar.f23339e.b().f29897b.f8192c || ((ArrayList) c10Var.f6747c).size() <= 0) {
                            context = context2;
                            listUnmodifiableList = null;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) c10Var.f6747c;
                            int size = arrayList4.size();
                            int i14 = 0;
                            while (i14 < size) {
                                Object obj = arrayList4.get(i14);
                                int i15 = i14 + 1;
                                int i16 = size;
                                c cVar5 = (c) obj;
                                String str5 = cVar5.f23256a;
                                if (str5 == null) {
                                    throw new NullPointerException("Null libraryName");
                                }
                                ArrayList arrayList5 = arrayList4;
                                String str6 = cVar5.f23257b;
                                if (str6 == null) {
                                    throw new NullPointerException("Null arch");
                                }
                                String str7 = cVar5.f23258c;
                                if (str7 == null) {
                                    throw new NullPointerException("Null buildId");
                                }
                                arrayList3.add(new g0(str6, str5, str7));
                                size = i16;
                                i14 = i15;
                                arrayList4 = arrayList5;
                                context2 = context2;
                            }
                            context = context2;
                            listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                        }
                        kb.e0 e0Var2 = new kb.e0();
                        e0Var2.f25618d = f0VarA.f25634d;
                        byte b10 = (byte) (e0Var2.j | 4);
                        e0Var2.j = b10;
                        String str8 = f0VarA.f25632b;
                        if (str8 == null) {
                            throw new NullPointerException("Null processName");
                        }
                        e0Var2.f25616b = str8;
                        e0Var2.f25617c = f0VarA.f25633c;
                        e0Var2.f25621g = j;
                        e0Var2.f25615a = f0VarA.f25631a;
                        e0Var2.f25619e = f0VarA.f25635e;
                        e0Var2.f25620f = f0VarA.f25636f;
                        e0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b10 | 2)) | 32)) | 1)) | 8)) | 16);
                        e0Var2.f25622h = f0VarA.f25638h;
                        e0Var2.f25623i = listUnmodifiableList;
                        f0 f0VarA2 = e0Var2.a();
                        Boolean boolValueOf = Boolean.valueOf(f0VarA2.f25634d != 100);
                        String processName2 = f0VarA2.f25632b;
                        int i17 = f0VarA2.f25631a;
                        int i18 = f0VarA2.f25634d;
                        kotlin.jvm.internal.m.f(processName2, "processName");
                        if ((8 & 4) != 0) {
                            i18 = 0;
                        }
                        d1 d1Var = new d1();
                        d1Var.f25607a = processName2;
                        d1Var.f25608b = i17;
                        byte b11 = (byte) (d1Var.f25611e | 1);
                        d1Var.f25609c = i18;
                        d1Var.f25610d = false;
                        d1Var.f25611e = (byte) (((byte) (b11 | 2)) | 4);
                        e1 e1VarA = d1Var.a();
                        byte b12 = (byte) 1;
                        z0 z0VarE = t.e();
                        List listA = tVar.a();
                        if (listA == null) {
                            throw new NullPointerException("Null binaries");
                        }
                        w0 w0Var = new w0(null, null, f0VarA2, null, z0VarE, listA);
                        if (b12 != 1) {
                            StringBuilder sb2 = new StringBuilder();
                            if (b12 == 0) {
                                sb2.append(" uiOrientation");
                            }
                            throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
                        }
                        s0Var.f25825c = new v0(w0Var, null, null, boolValueOf, e1VarA, null, i13);
                        s0Var.f25826d = tVar.b(i13);
                        t0 t0VarA = s0Var.a();
                        String strH2 = l.c.h("Persisting anr for session ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strH2, null);
                        }
                        ((nb.a) cVar3.f28445b).e(nb.c.b(nb.c.a(t0VarA, fVar, cVar4, Collections.EMPTY_MAP), cVar4), str3, true);
                    }
                    i4 = 2;
                } else {
                    str2 = "activity";
                    context = context2;
                    cVar = cVar2;
                    arrayList = arrayList2;
                    String strH3 = l.c.h("No ApplicationExitInfo available. Session: ", str3);
                    i4 = 2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        th2 = null;
                        Log.v("FirebaseCrashlytics", strH3, null);
                    }
                }
                th2 = null;
            } else {
                str2 = "activity";
                context = context2;
                cVar = cVar2;
                arrayList = arrayList2;
                th2 = null;
                i4 = 2;
                String strE = l.c.e(i11, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strE, null);
                }
            }
        } else {
            str2 = "activity";
            context = context2;
            cVar = cVar2;
            arrayList = arrayList2;
            i4 = 2;
            th2 = null;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z8 && bVar.c(str3)) {
            String strH4 = l.c.h("Finalizing native report for session ", str3);
            if (Log.isLoggable("FirebaseCrashlytics", i4)) {
                Log.v("FirebaseCrashlytics", strH4, th2);
            }
            bVar.a(str3).getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, th2);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, th2);
            Log.w("FirebaseCrashlytics", "No native core present", th2);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(str2);
            g gVar = new g(2);
            cVar.getClass();
            File file = new File((File) cVar.f28447d, str3);
            file.mkdirs();
            List list2 = (List) nb.c.n(file.listFiles(gVar)).stream().map(new j(0)).filter(new ci.f(1)).collect(Collectors.toList());
            List historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            Optional optionalFindFirst = list2.stream().findFirst();
            if (!optionalFindFirst.isPresent()) {
                final int i19 = 1;
                optionalFindFirst = cVar3.g(str3, historicalProcessExitReasons2, new Predicate() { // from class: hb.b0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj2;
                        switch (i19) {
                            case 0:
                                return applicationExitInfo.getReason() == 6;
                            default:
                                return (applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM")) || (applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL);
                        }
                    }
                }) != null ? Optional.of(7) : Optional.empty();
                Objects.requireNonNull(optionalFindFirst);
            }
            optionalFindFirst.ifPresent(new Consumer() { // from class: hb.c0
                @Override // java.util.function.Consumer
                public final void accept(Object obj2) {
                    String str9 = str3;
                    nb.a aVar = (nb.a) cVar3.f28445b;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (((byte) 1) != 1) {
                        throw new IllegalStateException("Missing required properties: trigger");
                    }
                    k0 k0Var = new k0(new l0(iIntValue));
                    try {
                        nb.a.f28436g.getClass();
                        nb.a.g(aVar.f28440b.h(str9, "profiling-manager-info"), lb.c.f26604a.e(k0Var));
                    } catch (IOException e15) {
                        Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str9, e15);
                    }
                }
            });
        }
        if (z2 != 0) {
            z10 = false;
            str = (String) arrayList.get(0);
        } else {
            z10 = false;
            this.f23303l.a(null);
            str = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        nb.a aVar = (nb.a) cVar3.f28445b;
        nb.c cVar6 = aVar.f28440b;
        cVar6.c(".com.google.firebase.crashlytics");
        cVar6.c(".com.google.firebase.crashlytics-ndk");
        if (!((String) cVar6.f28444a).isEmpty()) {
            cVar6.c(".com.google.firebase.crashlytics.files.v1");
            final String str9 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) cVar6.f28445b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: nb.b
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str10) {
                    return str10.startsWith(str9);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z10; r10 < length; r10++) {
                    cVar6.c(list[r10]);
                }
            }
        }
        NavigableSet<String> navigableSetD = aVar.d();
        if (str != null) {
            navigableSetD.remove(str);
        }
        if (navigableSetD.size() > 8) {
            while (navigableSetD.size() > 8) {
                String str10 = (String) navigableSetD.last();
                String strH5 = l.c.h("Removing session over cap: ", str10);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strH5, null);
                }
                nb.c.m(new File((File) cVar6.f28447d, str10));
                navigableSetD.remove(str10);
            }
        }
        for (String str11 : navigableSetD) {
            String strH6 = l.c.h("Finalizing report for session ", str11);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strH6, null);
            }
            lb.c cVar7 = nb.a.f28436g;
            g gVar2 = nb.a.f28438i;
            File file3 = new File((File) cVar6.f28447d, str11);
            file3.mkdirs();
            List<File> listN = nb.c.n(file3.listFiles(gVar2));
            if (listN.isEmpty()) {
                String strO = s.f0.o("Session ", str11, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strO, null);
                }
            } else {
                Collections.sort(listN);
                ArrayList arrayList6 = new ArrayList();
                boolean z12 = z10;
                for (File file4 : listN) {
                    try {
                        String strF = nb.a.f(file4);
                        cVar7.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(strF));
                            try {
                                t0 t0VarE = lb.c.e(jsonReader);
                                jsonReader.close();
                                arrayList6.add(aVar.a(str11, t0VarE));
                                if (z12) {
                                    z11 = true;
                                } else {
                                    String name = file4.getName();
                                    if (name.startsWith("event") && name.endsWith("_")) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                }
                                z12 = z11;
                            } catch (Throwable th5) {
                                try {
                                    jsonReader.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                                throw th5;
                            }
                        } catch (IllegalStateException e15) {
                            throw new IOException(e15);
                        }
                    } catch (IOException e16) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e16);
                    }
                }
                if (arrayList6.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str11, null);
                } else {
                    String strD2 = new jb.h(cVar6).d(str11);
                    h hVar2 = aVar.f28442d.f23280b;
                    synchronized (hVar2) {
                        if (Objects.equals(hVar2.f23277b, str11)) {
                            strSubstring = hVar2.f23278c;
                        } else {
                            nb.c cVar8 = hVar2.f23276a;
                            g gVar3 = h.f23274d;
                            File file5 = new File((File) cVar8.f28447d, str11);
                            file5.mkdirs();
                            List listN2 = nb.c.n(file5.listFiles(gVar3));
                            if (listN2.isEmpty()) {
                                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
                                strSubstring = null;
                            } else {
                                strSubstring = ((File) Collections.min(listN2, h.f23275e)).getName().substring(i10);
                            }
                        }
                    }
                    File fileH2 = cVar6.h(str11, "report");
                    try {
                        String strF2 = nb.a.f(fileH2);
                        cVar7.getClass();
                        kb.d0 d0VarJ = lb.c.j(strF2);
                        kb.c0 c0VarA = d0VarJ.a();
                        t2 t2Var = d0VarJ.f25604k;
                        if (t2Var != null) {
                            try {
                                m0 m0VarA = t2Var.a();
                                m0VarA.f25723e = Long.valueOf(jCurrentTimeMillis);
                                m0VarA.f25724f = z12;
                                try {
                                    m0VarA.f25730m = (byte) (m0VarA.f25730m | 2);
                                    if (strD2 != null) {
                                        m0VarA.f25726h = new o1(strD2);
                                    }
                                    c0VarA.j = m0VarA.a();
                                } catch (IOException e17) {
                                    e = e17;
                                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileH2, e);
                                    nb.c.m(new File((File) cVar6.f28447d, str11));
                                    z10 = false;
                                    i10 = 4;
                                }
                            } catch (IOException e18) {
                                e = e18;
                            }
                        }
                        kb.d0 d0VarA = c0VarA.a();
                        kb.c0 c0VarA2 = d0VarA.a();
                        c0VarA2.f25573g = strSubstring;
                        t2 t2Var2 = d0VarA.f25604k;
                        if (t2Var2 != null) {
                            m0 m0VarA2 = t2Var2.a();
                            m0VarA2.f25721c = strSubstring;
                            c0VarA2.j = m0VarA2.a();
                        }
                        kb.d0 d0VarA2 = c0VarA2.a();
                        t2 t2Var3 = d0VarA2.f25604k;
                        if (t2Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        kb.c0 c0VarA3 = d0VarA2.a();
                        m0 m0VarA3 = t2Var3.a();
                        m0VarA3.f25728k = arrayList6;
                        c0VarA3.j = m0VarA3.a();
                        kb.d0 d0VarA3 = c0VarA3.a();
                        t2 t2Var4 = d0VarA3.f25604k;
                        if (t2Var4 != null) {
                            String str12 = "appQualitySessionId: " + strSubstring;
                            try {
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    try {
                                        Log.d("FirebaseCrashlytics", str12, null);
                                    } catch (IOException e19) {
                                        e = e19;
                                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileH2, e);
                                    }
                                }
                                nb.a.g(z12 ? new File((File) cVar6.f28449f, ((n0) t2Var4).f25742b) : new File((File) cVar6.f28448e, ((n0) t2Var4).f25742b), lb.c.f26604a.e(d0VarA3));
                            } catch (IOException e20) {
                                e = e20;
                                Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileH2, e);
                            }
                        }
                        e = e19;
                    } catch (IOException e21) {
                        e = e21;
                    }
                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileH2, e);
                }
                nb.c.m(new File((File) cVar6.f28447d, str11));
                z10 = false;
                i10 = 4;
            }
            nb.c.m(new File((File) cVar6.f28447d, str11));
            z10 = false;
            i10 = 4;
        }
        r9 r9Var = aVar.f28441c.b().f29896a;
        ArrayList arrayListC = aVar.c();
        int size2 = arrayListC.size();
        if (size2 <= 4) {
            return;
        }
        Iterator it = arrayListC.subList(4, size2).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public final void c(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        int i4;
        Integer num;
        Map mapUnmodifiableMap;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strH = l.c.h("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strH, null);
        }
        Locale locale = Locale.US;
        z zVar = this.f23298f;
        c10 c10Var = this.f23300h;
        q1 q1Var = new q1(zVar.f23364c, (String) c10Var.f6750f, (String) c10Var.C, zVar.c().f23252a, com.google.android.recaptcha.internal.a.a(((String) c10Var.f6748d) != null ? 4 : 1), (j7) c10Var.D);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        s1 s1Var = new s1(f.h());
        Context context = this.f23293a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        e eVar = e.f23268a;
        String str7 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str7)) {
            e eVar2 = (e) e.f23269b.get(str7.toLowerCase(locale));
            if (eVar2 != null) {
                eVar = eVar2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int iOrdinal = eVar.ordinal();
        String str8 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jA = f.a(context);
        boolean zG = f.g();
        int iD = f.d();
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        this.j.d(str, jCurrentTimeMillis, new p1(q1Var, s1Var, new r1(iOrdinal, iAvailableProcessors, jA, blockCount, zG, iD)));
        if (!bool.booleanValue() || str == null) {
            str2 = str6;
            str3 = str9;
            str4 = str10;
            i4 = 4;
        } else {
            nb.c cVar = this.f23296d;
            synchronized (((String) cVar.f28444a)) {
                cVar.f28444a = str;
                jb.e eVar3 = (jb.e) ((AtomicMarkableReference) ((com.google.android.gms.common.api.internal.z) cVar.f28447d).f6057b).getReference();
                synchronized (eVar3) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar3.f24924a));
                }
                str3 = str9;
                str2 = str6;
                str4 = str10;
                i4 = 4;
                ((ib.d) cVar.f28446c).f23722b.a(new i7.a(cVar, str, mapUnmodifiableMap, ((ed) cVar.f28449f).a(), 1));
            }
        }
        jb.f fVar = this.f23301i;
        ((jb.d) fVar.f24929b).a();
        fVar.f24929b = jb.f.f24927c;
        if (str != null) {
            fVar.f24929b = new jb.m(((nb.c) fVar.f24928a).h(str, "userlog"));
        }
        this.f23303l.a(str);
        nb.c cVar2 = this.f23304m;
        t tVar = (t) cVar2.f28444a;
        Charset charset = u2.f25857a;
        kb.c0 c0Var = new kb.c0();
        c0Var.f25567a = "20.1.1";
        c10 c10Var2 = tVar.f23337c;
        String str11 = (String) c10Var2.E;
        if (str11 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        c0Var.f25568b = str11;
        z zVar2 = tVar.f23336b;
        String str12 = zVar2.c().f23252a;
        if (str12 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        c0Var.f25570d = str12;
        c0Var.f25571e = zVar2.c().f23253b;
        c0Var.f25572f = zVar2.c().f23254c;
        String str13 = (String) c10Var2.f6750f;
        if (str13 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        c0Var.f25574h = str13;
        String str14 = (String) c10Var2.C;
        if (str14 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        c0Var.f25575i = str14;
        c0Var.f25569c = i4;
        c0Var.f25578m = (byte) (c0Var.f25578m | 1);
        m0 m0Var = new m0();
        m0Var.f25724f = false;
        byte b10 = (byte) (m0Var.f25730m | 2);
        m0Var.f25722d = jCurrentTimeMillis;
        m0Var.f25730m = (byte) (b10 | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        m0Var.f25720b = str;
        String str15 = t.f23334g;
        if (str15 == null) {
            throw new NullPointerException("Null generator");
        }
        m0Var.f25719a = str15;
        String str16 = zVar2.f23364c;
        if (str16 == null) {
            throw new NullPointerException("Null identifier");
        }
        String str17 = zVar2.c().f23252a;
        j7 j7Var = (j7) c10Var2.D;
        if (((cm) j7Var.f16543c) == null) {
            j7Var.f16543c = new cm(j7Var);
        }
        cm cmVar = (cm) j7Var.f16543c;
        String str18 = cmVar.f6917a;
        if (cmVar == null) {
            j7Var.f16543c = new cm(j7Var);
        }
        m0Var.f25725g = new o0(str16, str13, str14, str17, str18, ((cm) j7Var.f16543c).f6918b);
        m1 m1Var = new m1();
        m1Var.f25731a = 3;
        m1Var.f25735e = (byte) (m1Var.f25735e | 1);
        if (str5 == null) {
            throw new NullPointerException("Null version");
        }
        m1Var.f25732b = str5;
        if (str2 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        m1Var.f25733c = str2;
        m1Var.f25734d = f.h();
        m1Var.f25735e = (byte) (m1Var.f25735e | 2);
        m0Var.f25727i = m1Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str7) && (num = (Integer) t.f23333f.get(str7.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jA2 = f.a(tVar.f23335a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zG2 = f.g();
        int iD2 = f.d();
        q0 q0Var = new q0();
        q0Var.f25783a = iIntValue;
        byte b11 = (byte) (q0Var.j | 1);
        q0Var.j = b11;
        if (str8 == 0) {
            throw new NullPointerException("Null model");
        }
        q0Var.f25784b = str8;
        q0Var.f25785c = iAvailableProcessors2;
        q0Var.f25786d = jA2;
        q0Var.f25787e = blockCount2;
        q0Var.f25788f = zG2;
        q0Var.f25789g = iD2;
        q0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b11 | 2)) | 4)) | 8)) | 16)) | 32);
        String str19 = str3;
        if (str19 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        q0Var.f25790h = str19;
        String str20 = str4;
        if (str20 == null) {
            throw new NullPointerException("Null modelClass");
        }
        q0Var.f25791i = str20;
        m0Var.j = q0Var.a();
        m0Var.f25729l = 3;
        m0Var.f25730m = (byte) (m0Var.f25730m | 4);
        c0Var.j = m0Var.a();
        kb.d0 d0VarA = c0Var.a();
        nb.c cVar3 = ((nb.a) cVar2.f28445b).f28440b;
        t2 t2Var = d0VarA.f25604k;
        if (t2Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str21 = ((n0) t2Var).f25742b;
        try {
            nb.a.f28436g.getClass();
            nb.a.g(cVar3.h(str21, "report"), lb.c.f26604a.e(d0VarA));
            File fileH = cVar3.h(str21, "start-time");
            long j = ((n0) t2Var).f25744d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileH), nb.a.f28434e);
            try {
                outputStreamWriter.write("");
                fileH.setLastModified(j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th2) {
                try {
                    outputStreamWriter.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            String strH2 = l.c.h("Could not persist report for session ", str21);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strH2, e10);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [hb.k] */
    public final void d(final String str) {
        ExecutorService executorService = this.f23297e.f23722b.f23717a;
        ProfilingManager profilingManagerC = qa.c(this.f23293a.getSystemService(qa.d()));
        Object[] objArr = {com.google.android.gms.internal.ads.n0.d().build(), com.google.android.gms.internal.ads.n0.h().build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i4 = 0; i4 < 2; i4++) {
            Object obj = objArr[i4];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManagerC.addProfilingTriggers(Collections.unmodifiableList(arrayList));
        profilingManagerC.registerForAllProfilingResults(executorService, new Consumer() { // from class: hb.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                String str2;
                n nVar = this.f23282a;
                String str3 = str;
                int triggerType = ((ProfilingResult) obj2).getTriggerType();
                if (triggerType == 8) {
                    str2 = "trigger-type-anomaly";
                } else {
                    str2 = triggerType == 7 ? "trigger-type-oom" : "trigger-type-unknown";
                }
                try {
                    if (nVar.f23299g.h(str3, str2).createNewFile()) {
                        return;
                    }
                    String str4 = "Trigger file " + str2 + " exists for session: " + str3;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str4, null);
                    }
                } catch (IOException unused) {
                    Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
                }
            }
        });
    }

    public final boolean e(com.google.android.gms.internal.consent_sdk.d dVar) throws Throwable {
        ib.d.a();
        u uVar = this.f23305n;
        if (uVar != null && uVar.f23344e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            b(true, dVar, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    public final String f() {
        NavigableSet navigableSetD = ((nb.a) this.f23304m.f28445b).d();
        if (navigableSetD.isEmpty()) {
            return null;
        }
        return (String) navigableSetD.first();
    }

    public final String g() throws IOException {
        InputStream resourceAsStream;
        Context context = this.f23293a;
        int iE = f.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = iE == 0 ? null : context.getResources().getString(iE);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(f23292s), 0);
        }
        ClassLoader classLoader = n.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i4 = resourceAsStream.read(bArr);
                    if (i4 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String strEncodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return strEncodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, i4);
                    try {
                        resourceAsStream.close();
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
            resourceAsStream.close();
            throw th5;
        }
    }

    public final void h() {
        try {
            String strG = g();
            if (strG != null) {
                try {
                    ((com.google.android.gms.common.api.internal.z) this.f23296d.f28448e).m("com.crashlytics.version-control-info", strG);
                } catch (IllegalArgumentException e10) {
                    Context context = this.f23293a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e10;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e11) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e11);
        }
    }

    public final void i(Task task) {
        Task task2;
        Task taskA;
        TaskCompletionSource taskCompletionSource = this.f23306o;
        nb.c cVar = ((nb.a) this.f23304m.f28445b).f28440b;
        if (nb.c.n(((File) cVar.f28448e).listFiles()).isEmpty() && nb.c.n(((File) cVar.f28449f).listFiles()).isEmpty() && nb.c.n(((File) cVar.C).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        eb.d dVar = eb.d.f20844a;
        dVar.e("Crash reports are available to be sent.");
        v vVar = this.f23294b;
        if (vVar.a()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            taskA = Tasks.forResult(Boolean.TRUE);
        } else {
            dVar.b("Automatic data collection is disabled.");
            dVar.e("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (vVar.f23350f) {
                task2 = ((TaskCompletionSource) vVar.f23351g).getTask();
            }
            Task taskOnSuccessTask = task2.onSuccessTask(new zb.d(21));
            dVar.b("Waiting for send/deleteUnsentReports to be called.");
            taskA = ib.a.a(taskOnSuccessTask, this.f23307p.getTask());
        }
        taskA.onSuccessTask(this.f23297e.f23721a, new j7(8, this, task));
    }
}
