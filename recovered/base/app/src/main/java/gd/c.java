package gd;

import af.k2;
import android.os.Build;
import android.util.Log;
import cf.jd;
import cf.n5;
import cf.th;
import dd.k1;
import dd.p;
import dd.y;
import java.util.Map;
import kotlinx.coroutines.sync.Mutex;
import ug.e0;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sg.i f22238h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f22239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cc.d f22240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dd.b f22241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f22242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f22243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dh.b f22244f;

    static {
        tg.g gVar = tg.a.f33001b;
        f22237g = (int) tg.a.h(th.O(24, tg.c.HOURS), tg.c.SECONDS);
        f22238h = new sg.i("com/google/firebase/sessions//");
    }

    public c(k1 timeProvider, cc.d firebaseInstallationsApi, dd.b appInfo, d configsFetcher, m settingsCache) {
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(firebaseInstallationsApi, "firebaseInstallationsApi");
        kotlin.jvm.internal.m.f(appInfo, "appInfo");
        kotlin.jvm.internal.m.f(configsFetcher, "configsFetcher");
        kotlin.jvm.internal.m.f(settingsCache, "settingsCache");
        this.f22239a = timeProvider;
        this.f22240b = firebaseInstallationsApi;
        this.f22241c = appInfo;
        this.f22242d = configsFetcher;
        this.f22243e = settingsCache;
        this.f22244f = new dh.b();
    }

    @Override // gd.n
    public final Boolean a() {
        return this.f22243e.a().f22248a;
    }

    @Override // gd.n
    public final tg.a b() {
        Integer num = this.f22243e.a().f22250c;
        if (num == null) {
            return null;
        }
        tg.g gVar = tg.a.f33001b;
        return new tg.a(th.O(num.intValue(), tg.c.SECONDS));
    }

    @Override // gd.n
    public final Double c() {
        return this.f22243e.a().f22249b;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a2 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:21:0x004c, B:43:0x0098, B:45:0x00a2, B:48:0x00ab, B:35:0x0079, B:37:0x007f, B:40:0x0088), top: B:59:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab A[Catch: all -> 0x0050, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:21:0x004c, B:43:0x0098, B:45:0x00a2, B:48:0x00ab, B:35:0x0079, B:37:0x007f, B:40:0x0088), top: B:59:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00ab, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    @Override // gd.n
    public final Object d(ag.c cVar) throws Throwable {
        b bVar;
        Mutex mutex;
        Mutex mutex2;
        String str;
        Object objP;
        Mutex mutex3;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f22236d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f22236d = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, (cg.c) cVar);
            }
        } else {
            bVar = new b(this, (cg.c) cVar);
        }
        Object objA = bVar.f22234b;
        Object obj = bg.a.f2840a;
        ?? r7 = bVar.f22236d;
        m mVar = this.f22243e;
        int i10 = 2;
        Object obj2 = r.f34459a;
        ag.c cVar2 = null;
        try {
            if (r7 == 0) {
                n5.y(objA);
                Mutex mutex4 = this.f22244f;
                if (!mutex4.k() && !mVar.b()) {
                    return obj2;
                }
                bVar.f22233a = mutex4;
                bVar.f22236d = 1;
                if (mutex4.I(bVar) != obj) {
                    mutex2 = mutex4;
                }
                return obj;
            }
            if (r7 == 1) {
                mutex2 = bVar.f22233a;
                n5.y(objA);
            } else {
                if (r7 == 2) {
                    mutex2 = bVar.f22233a;
                    n5.y(objA);
                    str = ((y) objA).f19717a;
                    if (str.equals("")) {
                        Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                        mutex2.Q(null);
                        return obj2;
                    }
                    vf.g gVar = new vf.g("X-Crashlytics-Installation-ID", str);
                    String str2 = Build.MANUFACTURER + Build.MODEL;
                    sg.i iVar = f22238h;
                    vf.g gVar2 = new vf.g("X-Crashlytics-Device-Model", iVar.f(str2, ""));
                    String INCREMENTAL = Build.VERSION.INCREMENTAL;
                    kotlin.jvm.internal.m.e(INCREMENTAL, "INCREMENTAL");
                    vf.g gVar3 = new vf.g("X-Crashlytics-OS-Build-Version", iVar.f(INCREMENTAL, ""));
                    String RELEASE = Build.VERSION.RELEASE;
                    kotlin.jvm.internal.m.e(RELEASE, "RELEASE");
                    vf.g gVar4 = new vf.g("X-Crashlytics-OS-Display-Version", iVar.f(RELEASE, ""));
                    this.f22241c.getClass();
                    Map mapP0 = z.p0(gVar, gVar2, gVar3, gVar4, new vf.g("X-Crashlytics-API-Client-Version", "3.0.8"));
                    Log.d("FirebaseSessions", "Fetching settings from server.");
                    d dVar = this.f22242d;
                    e5.a aVar = new e5.a(this, cVar2, 7);
                    jd jdVar = new jd(i10, cVar2, 1);
                    bVar.f22233a = mutex2;
                    bVar.f22236d = 3;
                    objP = e0.P(dVar.f22246b, new k2(dVar, mapP0, aVar, jdVar, null, 24), bVar);
                    if (objP != obj) {
                        objP = obj2;
                    }
                    if (objP != obj) {
                        mutex3 = mutex2;
                    }
                    return obj;
                }
                if (r7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = bVar.f22233a;
                try {
                    n5.y(objA);
                    mutex3 = mutex;
                } catch (Throwable th2) {
                    th = th2;
                    mutex.Q(null);
                    throw th;
                }
            }
            mutex3.Q(null);
            return obj2;
            if (!mVar.b()) {
                Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                mutex2.Q(null);
                return obj2;
            }
            p pVar = y.f19716c;
            cc.d dVar2 = this.f22240b;
            bVar.f22233a = mutex2;
            bVar.f22236d = 2;
            objA = pVar.a(dVar2, bVar);
            if (objA != obj) {
                str = ((y) objA).f19717a;
                if (str.equals("")) {
                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    mutex2.Q(null);
                    return obj2;
                }
                vf.g gVar5 = new vf.g("X-Crashlytics-Installation-ID", str);
                String str3 = Build.MANUFACTURER + Build.MODEL;
                sg.i iVar2 = f22238h;
                vf.g gVar6 = new vf.g("X-Crashlytics-Device-Model", iVar2.f(str3, ""));
                String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
                kotlin.jvm.internal.m.e(INCREMENTAL2, "INCREMENTAL");
                vf.g gVar7 = new vf.g("X-Crashlytics-OS-Build-Version", iVar2.f(INCREMENTAL2, ""));
                String RELEASE2 = Build.VERSION.RELEASE;
                kotlin.jvm.internal.m.e(RELEASE2, "RELEASE");
                vf.g gVar8 = new vf.g("X-Crashlytics-OS-Display-Version", iVar2.f(RELEASE2, ""));
                this.f22241c.getClass();
                Map mapP1 = z.p0(gVar5, gVar6, gVar7, gVar8, new vf.g("X-Crashlytics-API-Client-Version", "3.0.8"));
                Log.d("FirebaseSessions", "Fetching settings from server.");
                d dVar3 = this.f22242d;
                e5.a aVar2 = new e5.a(this, cVar2, 7);
                jd jdVar2 = new jd(i10, cVar2, 1);
                bVar.f22233a = mutex2;
                bVar.f22236d = 3;
                objP = e0.P(dVar3.f22246b, new k2(dVar3, mapP1, aVar2, jdVar2, null, 24), bVar);
                if (objP != obj) {
                    objP = obj2;
                }
                if (objP != obj) {
                    mutex3 = mutex2;
                    mutex3.Q(null);
                    return obj2;
                }
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            mutex = r7;
        }
    }
}
