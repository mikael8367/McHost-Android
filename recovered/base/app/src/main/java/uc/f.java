package uc;

import a6.o;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import d7.q;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import mc.j;
import mc.v;
import wc.c0;
import wc.e0;
import wc.f0;
import wc.g0;
import wc.h;
import wc.l;
import wc.r0;
import wc.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements lc.b {
    public static final oc.a N = oc.a.d();
    public static final f O = new f();
    public bc.b C;
    public a D;
    public Context F;
    public mc.a G;
    public d H;
    public lc.c I;
    public h J;
    public String K;
    public String L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f33412a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ra.e f33415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kc.b f33416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public cc.d f33417f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f33413b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f33414c = new AtomicBoolean(false);
    public boolean M = false;
    public final ThreadPoolExecutor E = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public f() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f33412a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static String a(g0 g0Var) {
        if (g0Var.c()) {
            r0 r0VarD = g0Var.d();
            long jV = r0VarD.v();
            Locale locale = Locale.ENGLISH;
            return l.c.j("trace metric: ", r0VarD.getName(), " (duration: ", new DecimalFormat("#.####").format(jV / 1000.0d), "ms)");
        }
        if (g0Var.e()) {
            c0 c0VarF = g0Var.f();
            long jC = c0VarF.K() ? c0VarF.C() : 0L;
            String strValueOf = c0VarF.G() ? String.valueOf(c0VarF.x()) : "UNKNOWN";
            Locale locale2 = Locale.ENGLISH;
            return l.c.n(a4.a.l("network request trace: ", c0VarF.getUrl(), " (responseCode: ", strValueOf, ", responseTime: "), new DecimalFormat("#.####").format(jC / 1000.0d), "ms)");
        }
        if (!g0Var.b()) {
            return "log";
        }
        u uVarG = g0Var.g();
        Locale locale3 = Locale.ENGLISH;
        boolean zP = uVarG.p();
        int iM = uVarG.m();
        int iL = uVarG.l();
        StringBuilder sb2 = new StringBuilder("gauges (hasMetadata: ");
        sb2.append(zP);
        sb2.append(", cpuGaugeCount: ");
        sb2.append(iM);
        sb2.append(", memoryGaugeCount: ");
        return l.c.f(iL, ")", sb2);
    }

    public final void b(f0 f0Var) {
        if (f0Var.c()) {
            this.I.b("_fstec");
        } else if (f0Var.e()) {
            this.I.b("_fsntc");
        }
    }

    public final void c(r0 r0Var, l lVar) {
        this.E.execute(new b4.l(12, this, r0Var, lVar));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0311  */
    /* JADX WARN: Code duplicated, block: B:142:0x034b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0355  */
    /* JADX WARN: Code duplicated, block: B:147:0x0370  */
    /* JADX WARN: Code duplicated, block: B:156:0x038b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0391  */
    /* JADX WARN: Code duplicated, block: B:162:0x039d A[Catch: all -> 0x03a5, TryCatch #0 {all -> 0x03a5, blocks: (B:160:0x0399, B:162:0x039d, B:165:0x03a8), top: B:231:0x0399 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:177:0x040d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0415  */
    /* JADX WARN: Code duplicated, block: B:183:0x041d  */
    /* JADX WARN: Code duplicated, block: B:185:0x042b  */
    /* JADX WARN: Code duplicated, block: B:190:0x044c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0477  */
    /* JADX WARN: Code duplicated, block: B:202:0x0485  */
    /* JADX WARN: Code duplicated, block: B:204:0x048d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0493  */
    /* JADX WARN: Code duplicated, block: B:207:0x049a  */
    /* JADX WARN: Code duplicated, block: B:209:0x049d  */
    /* JADX WARN: Code duplicated, block: B:211:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:213:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:216:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:218:0x051a  */
    /* JADX WARN: Code duplicated, block: B:221:0x052f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0539  */
    /* JADX WARN: Code duplicated, block: B:224:0x0552  */
    /* JADX WARN: Code duplicated, block: B:227:0x055b  */
    /* JADX WARN: Code duplicated, block: B:228:0x056d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0399 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:215:0x04d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:216:0x04f3, please report this as an issue */
    public final void d(e0 e0Var, l lVar) {
        d dVar;
        boolean z2;
        boolean zB;
        mc.a aVar;
        j jVar;
        vc.d dVar2;
        vc.d dVarB;
        mc.e eVar;
        vc.d dVar3;
        vc.d dVarB2;
        double dDoubleValue;
        v vVar;
        double dDoubleValue2;
        oc.a aVar2;
        a aVar3;
        oc.a aVar4;
        we.d dVar4;
        a7.f fVar;
        String name;
        String str;
        String str2;
        boolean z8 = true;
        if (!this.f33414c.get()) {
            ConcurrentHashMap concurrentHashMap = this.f33412a;
            Integer num = (Integer) concurrentHashMap.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
            int iIntValue = num.intValue();
            Integer num2 = (Integer) concurrentHashMap.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
            int iIntValue2 = num2.intValue();
            Integer num3 = (Integer) concurrentHashMap.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
            int iIntValue3 = num3.intValue();
            if (e0Var.c() && iIntValue > 0) {
                concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            } else if (e0Var.e() && iIntValue2 > 0) {
                concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            } else {
                if (!e0Var.b() || iIntValue3 <= 0) {
                    N.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", a(e0Var), num, num2, num3);
                    return;
                }
                concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
            }
            N.b("Transport is not initialized yet, %s will be queued for to be dispatched later", a(e0Var));
            this.f33413b.add(new b(e0Var, lVar));
            return;
        }
        oc.a aVar5 = N;
        if (this.G.o() && (!this.J.h() || this.M)) {
            try {
                str2 = (String) Tasks.await(((cc.c) this.f33417f).c(), 60000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                aVar5.c("Task to retrieve Installation Id is interrupted: %s", e10.getMessage());
                str2 = null;
            } catch (ExecutionException e11) {
                aVar5.c("Unable to retrieve Installation Id: %s", e11.getMessage());
                str2 = null;
            } catch (TimeoutException e12) {
                aVar5.c("Task to retrieve Installation Id is timed out: %s", e12.getMessage());
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                aVar5.f("Firebase Installation Id is empty, contact Firebase Support for debugging.");
            } else {
                this.J.l(str2);
            }
        }
        h hVar = this.J;
        hVar.m(lVar);
        if (e0Var.c() || e0Var.e()) {
            hVar = (h) hVar.mo53clone();
            if (this.f33416e == null && this.f33414c.get()) {
                oc.a aVar6 = kc.b.f25902d;
                this.f33416e = (kc.b) ra.e.d().b(kc.b.class);
            }
            kc.b bVar = this.f33416e;
            hVar.i(bVar != null ? new HashMap(bVar.f25903a) : Collections.EMPTY_MAP);
        }
        e0Var.h(hVar);
        f0 f0Var = (f0) e0Var.build();
        if (!this.G.o()) {
            N.e("Performance collection is not enabled, dropping %s", a(f0Var));
        } else if (f0Var.l().p()) {
            Context context = this.F;
            Pattern pattern = qc.e.f30465a;
            ArrayList arrayList = new ArrayList();
            if (f0Var.c()) {
                arrayList.add(new qc.d(f0Var.d()));
            }
            if (f0Var.e()) {
                arrayList.add(new qc.c(f0Var.f(), context));
            }
            if (f0Var.m()) {
                arrayList.add(new qc.a(f0Var.l()));
            }
            if (f0Var.b()) {
                arrayList.add(new qc.b(f0Var.g()));
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        if (!((qc.e) obj).a()) {
                        }
                    } else {
                        d dVar5 = this.H;
                        dVar5.getClass();
                        double dDoubleValue3 = 1.0d;
                        if (f0Var.c()) {
                            mc.a aVar7 = dVar5.f33405a;
                            aVar7.getClass();
                            synchronized (v.class) {
                                try {
                                    if (v.f28164h == null) {
                                        v.f28164h = new v();
                                    }
                                    vVar = v.f28164h;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            RemoteConfigManager remoteConfigManager = aVar7.f28141a;
                            vVar.getClass();
                            vc.d dVar6 = remoteConfigManager.getDouble("fpr_vc_trace_sampling_rate");
                            if (dVar6.b() && mc.a.p(((Double) dVar6.a()).doubleValue())) {
                                aVar7.f28143c.e("com.google.firebase.perf.TraceSamplingRate", ((Double) dVar6.a()).doubleValue());
                                dDoubleValue2 = ((Double) dVar6.a()).doubleValue();
                            } else {
                                vc.d dVarB3 = aVar7.b(vVar);
                                if (dVarB3.b() && mc.a.p(((Double) dVarB3.a()).doubleValue())) {
                                    dDoubleValue2 = ((Double) dVarB3.a()).doubleValue();
                                } else {
                                    dDoubleValue2 = aVar7.f28141a.isLastFetchFailed() ? 0.001d : 1.0d;
                                }
                            }
                            if (dVar5.f33406b >= dDoubleValue2 && !d.a(f0Var.d().w())) {
                                b(f0Var);
                                N.e("Event dropped due to device sampling - %s", a(f0Var));
                            } else if (!f0Var.c() && f0Var.d().getName().startsWith("_st_") && f0Var.d().q()) {
                                mc.a aVar8 = dVar5.f33405a;
                                aVar8.getClass();
                                synchronized (mc.e.class) {
                                    try {
                                        if (mc.e.f28147h == null) {
                                            mc.e.f28147h = new mc.e();
                                        }
                                        eVar = mc.e.f28147h;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                vc.d dVarI = aVar8.i(eVar);
                                if (dVarI.b()) {
                                    dDoubleValue = ((Double) dVarI.a()).doubleValue() / 100.0d;
                                    if (!mc.a.p(dDoubleValue)) {
                                        dVar3 = aVar8.f28141a.getDouble("fpr_vc_fragment_sampling_rate");
                                        if (dVar3.b() || !mc.a.p(((Double) dVar3.a()).doubleValue())) {
                                            dVarB2 = aVar8.b(eVar);
                                            if (dVarB2.b() || !mc.a.p(((Double) dVarB2.a()).doubleValue())) {
                                                dDoubleValue = 0.0d;
                                            } else {
                                                dDoubleValue = ((Double) dVarB2.a()).doubleValue();
                                            }
                                        } else {
                                            aVar8.f28143c.e("com.google.firebase.perf.FragmentSamplingRate", ((Double) dVar3.a()).doubleValue());
                                            dDoubleValue = ((Double) dVar3.a()).doubleValue();
                                        }
                                    }
                                } else {
                                    dVar3 = aVar8.f28141a.getDouble("fpr_vc_fragment_sampling_rate");
                                    if (dVar3.b()) {
                                        dVarB2 = aVar8.b(eVar);
                                        if (dVarB2.b()) {
                                            dDoubleValue = 0.0d;
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                    } else {
                                        dVarB2 = aVar8.b(eVar);
                                        if (dVarB2.b()) {
                                            dDoubleValue = 0.0d;
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                    }
                                }
                                if (dVar5.f33407c >= dDoubleValue && !d.a(f0Var.d().w())) {
                                    b(f0Var);
                                    N.e("Event dropped due to device sampling - %s", a(f0Var));
                                } else {
                                    if (f0Var.e()) {
                                        aVar = dVar5.f33405a;
                                        aVar.getClass();
                                        synchronized (j.class) {
                                            if (j.f28152h == null) {
                                                j.f28152h = new j();
                                            }
                                            jVar = j.f28152h;
                                            RemoteConfigManager remoteConfigManager2 = aVar.f28141a;
                                            jVar.getClass();
                                            dVar2 = remoteConfigManager2.getDouble("fpr_vc_network_request_sampling_rate");
                                            if (dVar2.b()) {
                                                dVarB = aVar.b(jVar);
                                                if (!dVarB.b()) {
                                                    if (aVar.f28141a.isLastFetchFailed()) {
                                                        dDoubleValue3 = 0.001d;
                                                    }
                                                } else if (aVar.f28141a.isLastFetchFailed()) {
                                                    dDoubleValue3 = 0.001d;
                                                }
                                            } else {
                                                dVarB = aVar.b(jVar);
                                                if (!dVarB.b()) {
                                                    if (aVar.f28141a.isLastFetchFailed()) {
                                                        dDoubleValue3 = 0.001d;
                                                    }
                                                } else if (aVar.f28141a.isLastFetchFailed()) {
                                                    dDoubleValue3 = 0.001d;
                                                }
                                            }
                                            if (dVar5.f33406b >= dDoubleValue3) {
                                                b(f0Var);
                                                N.e("Event dropped due to device sampling - %s", a(f0Var));
                                            }
                                        }
                                    }
                                    dVar = this.H;
                                    dVar.getClass();
                                    if (f0Var.c()) {
                                        if (f0Var.e()) {
                                            zB = dVar.f33409e.b();
                                        } else if (f0Var.c()) {
                                            zB = dVar.f33408d.b();
                                        } else {
                                            z2 = true;
                                        }
                                        z2 = !zB;
                                    } else {
                                        if (f0Var.e()) {
                                            zB = dVar.f33409e.b();
                                        } else if (f0Var.c()) {
                                            zB = dVar.f33408d.b();
                                        } else {
                                            z2 = true;
                                        }
                                        z2 = !zB;
                                    }
                                    if (z2) {
                                        b(f0Var);
                                        N.e("Rate limited (per device) - %s", a(f0Var));
                                    }
                                }
                            } else {
                                if (f0Var.e()) {
                                    aVar = dVar5.f33405a;
                                    aVar.getClass();
                                    synchronized (j.class) {
                                        try {
                                            if (j.f28152h == null) {
                                                j.f28152h = new j();
                                            }
                                            jVar = j.f28152h;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    RemoteConfigManager remoteConfigManager3 = aVar.f28141a;
                                    jVar.getClass();
                                    dVar2 = remoteConfigManager3.getDouble("fpr_vc_network_request_sampling_rate");
                                    if (dVar2.b() || !mc.a.p(((Double) dVar2.a()).doubleValue())) {
                                        dVarB = aVar.b(jVar);
                                        if (!dVarB.b() && mc.a.p(((Double) dVarB.a()).doubleValue())) {
                                            dDoubleValue3 = ((Double) dVarB.a()).doubleValue();
                                        } else if (aVar.f28141a.isLastFetchFailed()) {
                                            dDoubleValue3 = 0.001d;
                                        }
                                    } else {
                                        aVar.f28143c.e("com.google.firebase.perf.NetworkRequestSamplingRate", ((Double) dVar2.a()).doubleValue());
                                        dDoubleValue3 = ((Double) dVar2.a()).doubleValue();
                                    }
                                    if (dVar5.f33406b >= dDoubleValue3 && !d.a(f0Var.f().y())) {
                                        b(f0Var);
                                        N.e("Event dropped due to device sampling - %s", a(f0Var));
                                    }
                                }
                                dVar = this.H;
                                dVar.getClass();
                                if ((f0Var.c() || (!(f0Var.d().getName().equals("_fs") || f0Var.d().getName().equals("_bs")) || f0Var.d().r() <= 0)) && !f0Var.b()) {
                                    if (f0Var.e()) {
                                        zB = dVar.f33409e.b();
                                    } else if (f0Var.c()) {
                                        zB = dVar.f33408d.b();
                                    } else {
                                        z2 = true;
                                    }
                                    z2 = !zB;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    b(f0Var);
                                    N.e("Rate limited (per device) - %s", a(f0Var));
                                }
                            }
                        } else if (!f0Var.c()) {
                            if (f0Var.e()) {
                                aVar = dVar5.f33405a;
                                aVar.getClass();
                                synchronized (j.class) {
                                    if (j.f28152h == null) {
                                        j.f28152h = new j();
                                    }
                                    jVar = j.f28152h;
                                    RemoteConfigManager remoteConfigManager4 = aVar.f28141a;
                                    jVar.getClass();
                                    dVar2 = remoteConfigManager4.getDouble("fpr_vc_network_request_sampling_rate");
                                    if (dVar2.b()) {
                                        dVarB = aVar.b(jVar);
                                        if (!dVarB.b()) {
                                            if (aVar.f28141a.isLastFetchFailed()) {
                                                dDoubleValue3 = 0.001d;
                                            }
                                        } else if (aVar.f28141a.isLastFetchFailed()) {
                                            dDoubleValue3 = 0.001d;
                                        }
                                    } else {
                                        dVarB = aVar.b(jVar);
                                        if (!dVarB.b()) {
                                            if (aVar.f28141a.isLastFetchFailed()) {
                                                dDoubleValue3 = 0.001d;
                                            }
                                        } else if (aVar.f28141a.isLastFetchFailed()) {
                                            dDoubleValue3 = 0.001d;
                                        }
                                    }
                                    if (dVar5.f33406b >= dDoubleValue3) {
                                        b(f0Var);
                                        N.e("Event dropped due to device sampling - %s", a(f0Var));
                                    }
                                }
                            }
                            dVar = this.H;
                            dVar.getClass();
                            if (f0Var.c()) {
                                if (f0Var.e()) {
                                    zB = dVar.f33409e.b();
                                } else if (f0Var.c()) {
                                    zB = dVar.f33408d.b();
                                } else {
                                    z2 = true;
                                }
                                z2 = !zB;
                            } else {
                                if (f0Var.e()) {
                                    zB = dVar.f33409e.b();
                                } else if (f0Var.c()) {
                                    zB = dVar.f33408d.b();
                                } else {
                                    z2 = true;
                                }
                                z2 = !zB;
                            }
                            if (z2) {
                                b(f0Var);
                                N.e("Rate limited (per device) - %s", a(f0Var));
                            }
                        } else {
                            if (f0Var.e()) {
                                aVar = dVar5.f33405a;
                                aVar.getClass();
                                synchronized (j.class) {
                                    if (j.f28152h == null) {
                                        j.f28152h = new j();
                                    }
                                    jVar = j.f28152h;
                                    RemoteConfigManager remoteConfigManager5 = aVar.f28141a;
                                    jVar.getClass();
                                    dVar2 = remoteConfigManager5.getDouble("fpr_vc_network_request_sampling_rate");
                                    if (dVar2.b()) {
                                        dVarB = aVar.b(jVar);
                                        if (!dVarB.b()) {
                                            if (aVar.f28141a.isLastFetchFailed()) {
                                                dDoubleValue3 = 0.001d;
                                            }
                                        } else if (aVar.f28141a.isLastFetchFailed()) {
                                            dDoubleValue3 = 0.001d;
                                        }
                                    } else {
                                        dVarB = aVar.b(jVar);
                                        if (!dVarB.b()) {
                                            if (aVar.f28141a.isLastFetchFailed()) {
                                                dDoubleValue3 = 0.001d;
                                            }
                                        } else if (aVar.f28141a.isLastFetchFailed()) {
                                            dDoubleValue3 = 0.001d;
                                        }
                                    }
                                    if (dVar5.f33406b >= dDoubleValue3) {
                                        b(f0Var);
                                        N.e("Event dropped due to device sampling - %s", a(f0Var));
                                    }
                                }
                            }
                            dVar = this.H;
                            dVar.getClass();
                            if (f0Var.c()) {
                                if (f0Var.e()) {
                                    zB = dVar.f33409e.b();
                                } else if (f0Var.c()) {
                                    zB = dVar.f33408d.b();
                                } else {
                                    z2 = true;
                                }
                                z2 = !zB;
                            } else {
                                if (f0Var.e()) {
                                    zB = dVar.f33409e.b();
                                } else if (f0Var.c()) {
                                    zB = dVar.f33408d.b();
                                } else {
                                    z2 = true;
                                }
                                z2 = !zB;
                            }
                            if (z2) {
                                b(f0Var);
                                N.e("Rate limited (per device) - %s", a(f0Var));
                            }
                        }
                    }
                    if (z8) {
                        aVar2 = N;
                        if (f0Var.c()) {
                            String strA = a(f0Var);
                            name = f0Var.d().getName();
                            if (name.startsWith("_st_")) {
                                str = d9.a.i(this.L, this.K) + "/troubleshooting/trace/SCREEN_TRACE/" + name + "?utm_source=perf-android-sdk&utm_medium=android-ide";
                            } else {
                                str = d9.a.i(this.L, this.K) + "/troubleshooting/trace/DURATION_TRACE/" + name + "?utm_source=perf-android-sdk&utm_medium=android-ide";
                            }
                            aVar2.e("Logging %s. In a minute, visit the Firebase console to view your data: %s", strA, str);
                        } else {
                            aVar2.e("Logging %s", a(f0Var));
                        }
                        aVar3 = this.D;
                        aVar4 = a.f33390d;
                        if (aVar3.f33393c == null) {
                            fVar = (a7.f) aVar3.f33392b.get();
                            if (fVar != null) {
                                aVar3.f33393c = ((q) fVar).a(aVar3.f33391a, new a7.c("proto"), new lb.a(14));
                            } else {
                                aVar4.f("Flg TransportFactory is not available at the moment");
                            }
                        }
                        dVar4 = aVar3.f33393c;
                        if (dVar4 != null) {
                            dVar4.r(new a7.a(f0Var, a7.d.f270a, null), new o(8));
                        } else {
                            aVar4.f("Unable to dispatch event because Flg Transport is not available");
                        }
                        SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
                    }
                }
            }
            oc.a.d().a("No validators found for PerfMetric.");
            N.g("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", a(f0Var));
        } else {
            N.g("App Instance ID is null or empty, dropping %s", a(f0Var));
        }
        z8 = false;
        if (z8) {
            aVar2 = N;
            if (f0Var.c()) {
                String strA2 = a(f0Var);
                name = f0Var.d().getName();
                if (name.startsWith("_st_")) {
                    str = d9.a.i(this.L, this.K) + "/troubleshooting/trace/SCREEN_TRACE/" + name + "?utm_source=perf-android-sdk&utm_medium=android-ide";
                } else {
                    str = d9.a.i(this.L, this.K) + "/troubleshooting/trace/DURATION_TRACE/" + name + "?utm_source=perf-android-sdk&utm_medium=android-ide";
                }
                aVar2.e("Logging %s. In a minute, visit the Firebase console to view your data: %s", strA2, str);
            } else {
                aVar2.e("Logging %s", a(f0Var));
            }
            aVar3 = this.D;
            aVar4 = a.f33390d;
            if (aVar3.f33393c == null) {
                fVar = (a7.f) aVar3.f33392b.get();
                if (fVar != null) {
                    aVar3.f33393c = ((q) fVar).a(aVar3.f33391a, new a7.c("proto"), new lb.a(14));
                } else {
                    aVar4.f("Flg TransportFactory is not available at the moment");
                }
            }
            dVar4 = aVar3.f33393c;
            if (dVar4 != null) {
                dVar4.r(new a7.a(f0Var, a7.d.f270a, null), new o(8));
            } else {
                aVar4.f("Unable to dispatch event because Flg Transport is not available");
            }
            SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
        }
    }

    @Override // lc.b
    public final void onUpdateAppState(l lVar) {
        this.M = lVar == l.FOREGROUND;
        if (this.f33414c.get()) {
            this.E.execute(new e(this, 0));
        }
    }
}
