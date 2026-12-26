package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import cf.jg;
import cf.rc;
import cf.sj;
import cf.t5;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import ug.c2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static final e0 Companion = new e0();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private d5.a autoCloser;
    private a configuration;
    private b0 connectionManager;
    private ug.c0 coroutineScope;
    private Executor internalQueryExecutor;
    private j internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends a0> mCallbacks;
    protected volatile h5.a mDatabase;
    private ag.h transactionContext;
    private final a5.a closeBarrier = new a5.a(new h0(0, this, m0.class, "onClosed", "onClosed()V", 0, 0));
    private final ThreadLocal<ag.h> suspendingTransactionContext = new ThreadLocal<>();
    private final Map<qg.c, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    public static final void access$onClosed(m0 m0Var) throws Exception {
        ug.c0 c0Var = m0Var.coroutineScope;
        if (c0Var == null) {
            kotlin.jvm.internal.m.l("coroutineScope");
            throw null;
        }
        ug.e0.j(c0Var, null);
        p pVar = m0Var.getInvalidationTracker().f1647i;
        if (pVar != null && pVar.f1716e.compareAndSet(false, true)) {
            j jVar = pVar.f1713b;
            zu observer = pVar.f1720i;
            kotlin.jvm.internal.m.f(observer, "observer");
            ReentrantLock reentrantLock = jVar.f1643e;
            reentrantLock.lock();
            try {
                w wVar = (w) jVar.f1642d.remove(observer);
                reentrantLock.unlock();
                if (wVar != null) {
                    m1 m1Var = jVar.f1641c;
                    int[] tableIds = wVar.f1759b;
                    m1Var.getClass();
                    kotlin.jvm.internal.m.f(tableIds, "tableIds");
                    if (m1Var.f1698h.b(tableIds)) {
                        jg.z(new i(jVar, null, 0));
                    }
                }
                try {
                    f fVar = pVar.f1718g;
                    if (fVar != null) {
                        fVar.a4(pVar.j, pVar.f1717f);
                    }
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
                }
                pVar.f1714c.unbindService(pVar.f1721k);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        b0 b0Var = m0Var.connectionManager;
        if (b0Var == null) {
            kotlin.jvm.internal.m.l("connectionManager");
            throw null;
        }
        b0Var.f1570f.close();
        h5.c cVar = b0Var.f1571g;
        if (cVar != null) {
            cVar.close();
        }
    }

    public static /* synthetic */ Cursor query$default(m0 m0Var, h5.e eVar, CancellationSignal cancellationSignal, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i4 & 2) != 0) {
            cancellationSignal = null;
        }
        return m0Var.query(eVar, cancellationSignal);
    }

    public final Object a(kg.a aVar) {
        if (inCompatibilityMode()) {
            beginTransaction();
            try {
                Object objInvoke = aVar.invoke();
                setTransactionSuccessful();
                return objInvoke;
            } finally {
                endTransaction();
            }
        }
        c0 c0Var = new c0(0, aVar);
        assertNotMainThread();
        assertNotSuspendingTransaction();
        ag.h hVar = getSuspendingTransactionContext().get();
        if (hVar == null) {
            hVar = ag.i.f965a;
        }
        return jg.z(new a0.j(hVar, this, c0Var, null, 20));
    }

    public final void addTypeConverter$room_runtime(qg.c kclass, Object converter) {
        kotlin.jvm.internal.m.f(kclass, "kclass");
        kotlin.jvm.internal.m.f(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inCompatibilityMode() || inTransaction()) {
            return;
        }
        ag.h hVar = this.suspendingTransactionContext.get();
        if ((hVar != null ? (y0) hVar.get(y0.f1765b) : null) != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        h5.a aVarM = getOpenHelper().M();
        if (!aVarM.g()) {
            j invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            jg.z(new i(invalidationTracker, null, 1));
        }
        if (aVarM.a0()) {
            aVarM.G();
        } else {
            aVarM.j();
        }
    }

    public void close() throws Exception {
        a5.a aVar = this.closeBarrier;
        synchronized (aVar) {
            if (aVar.f181c.compareAndSet(false, true)) {
                while (aVar.f180b.get() != 0) {
                }
                aVar.f179a.invoke();
            }
        }
    }

    public h5.f compileStatement(String sql) {
        kotlin.jvm.internal.m.f(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().M().r(sql);
    }

    public List<c5.a> createAutoMigrations(Map<qg.c, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.m.f(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(wf.a0.j0(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(rc.o((qg.c) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final b0 createConnectionManager$room_runtime(a configuration) {
        s0 s0Var;
        kotlin.jvm.internal.m.f(configuration, "configuration");
        try {
            t0 t0VarCreateOpenDelegate = createOpenDelegate();
            kotlin.jvm.internal.m.d(t0VarCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            s0Var = (s0) t0VarCreateOpenDelegate;
        } catch (vf.f unused) {
            s0Var = null;
        }
        if (s0Var == null) {
            return new b0(configuration, new af.i(this, 3), new i0(2, this, p0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 0));
        }
        return new b0(configuration, s0Var, new i0(2, this, p0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, 1));
    }

    public abstract j createInvalidationTracker();

    public t0 createOpenDelegate() {
        throw new vf.f();
    }

    public h5.c createOpenHelper(a config) {
        kotlin.jvm.internal.m.f(config, "config");
        throw new vf.f();
    }

    public void endTransaction() {
        getOpenHelper().M().P();
        if (inTransaction()) {
            return;
        }
        j invalidationTracker = getInvalidationTracker();
        invalidationTracker.f1641c.e(invalidationTracker.f1644f, invalidationTracker.f1645g);
    }

    public List getAutoMigrations(Map map) {
        return wf.t.f35060a;
    }

    public final a5.a getCloseBarrier$room_runtime() {
        return this.closeBarrier;
    }

    public final ug.c0 getCoroutineScope() {
        ug.c0 c0Var = this.coroutineScope;
        if (c0Var != null) {
            return c0Var;
        }
        kotlin.jvm.internal.m.l("coroutineScope");
        throw null;
    }

    public final g5.b getDriver() {
        a aVar = this.configuration;
        if (aVar == null) {
            kotlin.jvm.internal.m.l("configuration");
            throw null;
        }
        g5.b bVar = aVar.f1555t;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("No SQLiteDriver was configured with Room.");
    }

    public j getInvalidationTracker() {
        j jVar = this.internalTracker;
        if (jVar != null) {
            return jVar;
        }
        kotlin.jvm.internal.m.l("internalTracker");
        throw null;
    }

    public h5.c getOpenHelper() {
        b0 b0Var = this.connectionManager;
        if (b0Var == null) {
            kotlin.jvm.internal.m.l("connectionManager");
            throw null;
        }
        h5.c cVar = b0Var.f1571g;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final String getPath() {
        a aVar = this.configuration;
        if (aVar == null) {
            kotlin.jvm.internal.m.l("configuration");
            throw null;
        }
        String str = aVar.f1538b;
        if (str == null) {
            return null;
        }
        if (aVar != null) {
            return aVar.f1537a.getDatabasePath(str).getPath();
        }
        kotlin.jvm.internal.m.l("configuration");
        throw null;
    }

    public final ag.h getQueryContext() {
        ug.c0 c0Var = this.coroutineScope;
        if (c0Var != null) {
            return c0Var.getCoroutineContext();
        }
        kotlin.jvm.internal.m.l("coroutineScope");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.m.l("internalQueryExecutor");
        throw null;
    }

    public Set<qg.c> getRequiredAutoMigrationSpecClasses() {
        Set<Class> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(wf.n.T(requiredAutoMigrationSpecs, 10));
        for (Class cls : requiredAutoMigrationSpecs) {
            kotlin.jvm.internal.m.f(cls, "<this>");
            arrayList.add(kotlin.jvm.internal.d0.a(cls));
        }
        return wf.m.S0(arrayList);
    }

    public Set getRequiredAutoMigrationSpecs() {
        return wf.v.f35062a;
    }

    public Map<qg.c, List<qg.c>> getRequiredTypeConverterClasses() {
        Set<Map.Entry> setEntrySet = getRequiredTypeConverters().entrySet();
        int iJ0 = wf.a0.j0(wf.n.T(setEntrySet, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List<Class> list = (List) entry.getValue();
            kotlin.jvm.internal.m.f(cls, "<this>");
            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(cls);
            ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
            for (Class cls2 : list) {
                kotlin.jvm.internal.m.f(cls2, "<this>");
                arrayList.add(kotlin.jvm.internal.d0.a(cls2));
            }
            linkedHashMap.put(fVarA, arrayList);
        }
        return linkedHashMap;
    }

    public final Map<qg.c, List<qg.c>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    public Map getRequiredTypeConverters() {
        return wf.u.f35061a;
    }

    public final ThreadLocal<ag.h> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    public final ag.h getTransactionContext$room_runtime() {
        ag.h hVar = this.transactionContext;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.m.l("transactionContext");
        throw null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.m.l("internalTransactionExecutor");
        throw null;
    }

    public <T> T getTypeConverter(Class<T> klass) {
        kotlin.jvm.internal.m.f(klass, "klass");
        return (T) this.typeConverters.get(kotlin.jvm.internal.d0.a(klass));
    }

    public final boolean getUseTempTrackingTable$room_runtime() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        b0 b0Var = this.connectionManager;
        if (b0Var != null) {
            return b0Var.f1571g != null;
        }
        kotlin.jvm.internal.m.l("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().M().g();
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0070 A[LOOP:0: B:3:0x0038->B:16:0x0070, LOOP_END] */
    public void init(a configuration) {
        ag.h coroutineContext;
        boolean zContainsKey;
        int i4;
        int i10;
        kotlin.jvm.internal.m.f(configuration, "configuration");
        String str = configuration.f1538b;
        Intent intent = configuration.j;
        ag.h hVar = configuration.f1556u;
        this.configuration = configuration;
        this.useTempTrackingTable = configuration.f1557v;
        this.connectionManager = createConnectionManager$room_runtime(configuration);
        this.internalTracker = createInvalidationTracker();
        g0 g0Var = configuration.f1540d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<qg.c> requiredAutoMigrationSpecClasses = getRequiredAutoMigrationSpecClasses();
        List list = configuration.f1553r;
        int size = list.size();
        boolean[] zArr = new boolean[size];
        Iterator<qg.c> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i11 = -1;
            if (!it.hasNext()) {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (c5.a aVar : createAutoMigrations(linkedHashMap)) {
                    int i13 = aVar.f2967a;
                    int i14 = aVar.f2968b;
                    LinkedHashMap linkedHashMap2 = g0Var.f1618a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i13))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i13));
                        if (map == null) {
                            map = wf.u.f35061a;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(i14));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        g0Var.a(aVar);
                    }
                }
                Map<qg.c, List<qg.c>> requiredTypeConverterClassesMap$room_runtime = getRequiredTypeConverterClassesMap$room_runtime();
                List list2 = configuration.f1552q;
                boolean[] zArr2 = new boolean[list2.size()];
                for (Map.Entry<qg.c, List<qg.c>> entry : requiredTypeConverterClassesMap$room_runtime.entrySet()) {
                    qg.c key = entry.getKey();
                    for (qg.c cVar : entry.getValue()) {
                        int size3 = list2.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i15 = size3 - 1;
                            if (((kotlin.jvm.internal.f) cVar).d(list2.get(size3))) {
                                zArr2[size3] = true;
                                break;
                            } else {
                                if (i15 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i15;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + ((kotlin.jvm.internal.f) cVar).b() + ") for " + ((kotlin.jvm.internal.f) key).b() + " is missing in the database configuration.").toString());
                        }
                        addTypeConverter$room_runtime(cVar, list2.get(size3));
                    }
                }
                int size4 = list2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i16 = size4 - 1;
                        if (!zArr2[size4]) {
                            throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        }
                        if (i16 < 0) {
                            break;
                        } else {
                            size4 = i16;
                        }
                    }
                }
                h5.c cVar2 = null;
                if (hVar != null) {
                    ag.f fVar = hVar.get(ag.d.f964a);
                    kotlin.jvm.internal.m.d(fVar, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                    ug.y yVar = (ug.y) fVar;
                    Executor executorF = ug.e0.f(yVar);
                    this.internalQueryExecutor = executorF;
                    this.internalTransactionExecutor = new a1(executorF, 0);
                    this.coroutineScope = ug.e0.b(hVar.plus(new c2((ug.i1) hVar.get(ug.h1.f33558a))));
                    if (inCompatibilityMode()) {
                        ug.c0 c0Var = this.coroutineScope;
                        if (c0Var == null) {
                            kotlin.jvm.internal.m.l("coroutineScope");
                            throw null;
                        }
                        coroutineContext = c0Var.getCoroutineContext().plus(yVar.o0(1));
                    } else {
                        ug.c0 c0Var2 = this.coroutineScope;
                        if (c0Var2 == null) {
                            kotlin.jvm.internal.m.l("coroutineScope");
                            throw null;
                        }
                        coroutineContext = c0Var2.getCoroutineContext();
                    }
                    this.transactionContext = coroutineContext;
                } else {
                    this.internalQueryExecutor = configuration.f1544h;
                    this.internalTransactionExecutor = new a1(configuration.f1545i, 0);
                    Executor executor = this.internalQueryExecutor;
                    if (executor == null) {
                        kotlin.jvm.internal.m.l("internalQueryExecutor");
                        throw null;
                    }
                    zg.d dVarB = ug.e0.b(ug.e0.r(executor).plus(ug.e0.e()));
                    this.coroutineScope = dVarB;
                    ag.h hVar2 = dVarB.f37523a;
                    Executor executor2 = this.internalTransactionExecutor;
                    if (executor2 == null) {
                        kotlin.jvm.internal.m.l("internalTransactionExecutor");
                        throw null;
                    }
                    this.transactionContext = hVar2.plus(ug.e0.r(executor2));
                }
                this.allowMainThreadQueries = configuration.f1542f;
                b0 b0Var = this.connectionManager;
                if (b0Var == null) {
                    kotlin.jvm.internal.m.l("connectionManager");
                    throw null;
                }
                h5.c delegate = b0Var.f1571g;
                if (delegate == null) {
                    delegate = null;
                    break;
                }
                while (!(delegate instanceof d5.c)) {
                    if (!(delegate instanceof b)) {
                        delegate = null;
                        break;
                    }
                    delegate = ((b) delegate).getDelegate();
                }
                b0 b0Var2 = this.connectionManager;
                if (b0Var2 == null) {
                    kotlin.jvm.internal.m.l("connectionManager");
                    throw null;
                }
                h5.c delegate2 = b0Var2.f1571g;
                if (delegate2 != null) {
                    while (true) {
                        if (delegate2 instanceof d5.b) {
                            cVar2 = delegate2;
                            break;
                        } else if (!(delegate2 instanceof b)) {
                            break;
                        } else {
                            delegate2 = ((b) delegate2).getDelegate();
                        }
                    }
                }
                if (intent != null) {
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    j invalidationTracker = getInvalidationTracker();
                    Context context = configuration.f1537a;
                    invalidationTracker.getClass();
                    kotlin.jvm.internal.m.f(context, "context");
                    invalidationTracker.f1646h = intent;
                    invalidationTracker.f1647i = new p(context, str, invalidationTracker);
                    return;
                }
                return;
            }
            qg.c next = it.next();
            int size5 = list.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i17 = size5 - 1;
                    i4 = i11;
                    if (((kotlin.jvm.internal.f) next).d(list.get(size5))) {
                        zArr[size5] = true;
                        i10 = size5;
                        break;
                    } else if (i17 >= 0) {
                        size5 = i17;
                        i11 = i4;
                    }
                }
                if (i10 >= 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + ((kotlin.jvm.internal.f) next).b() + ") is missing in the database configuration.").toString());
                }
                linkedHashMap.put(next, list.get(i10));
            } else {
                i4 = -1;
            }
            i10 = i4;
            if (i10 >= 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + ((kotlin.jvm.internal.f) next).b() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, list.get(i10));
        }
    }

    public void internalInitInvalidationTracker(h5.a db2) {
        kotlin.jvm.internal.m.f(db2, "db");
        internalInitInvalidationTracker(new j5.a(db2));
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        b0 b0Var = this.connectionManager;
        if (b0Var == null) {
            kotlin.jvm.internal.m.l("connectionManager");
            throw null;
        }
        h5.a aVar = b0Var.f1572h;
        if (aVar != null) {
            return aVar.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal$room_runtime() {
        b0 b0Var = this.connectionManager;
        if (b0Var == null) {
            kotlin.jvm.internal.m.l("connectionManager");
            throw null;
        }
        h5.a aVar = b0Var.f1572h;
        if (aVar != null) {
            return aVar.isOpen();
        }
        return false;
    }

    public final void performClear(boolean z2, String... tableNames) {
        kotlin.jvm.internal.m.f(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        jg.z(new l0(this, z2, tableNames, null, 0));
    }

    public final Cursor query(h5.e query) {
        kotlin.jvm.internal.m.f(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(Runnable body) {
        kotlin.jvm.internal.m.f(body, "body");
        a(new af.y(body, 1));
    }

    public void setTransactionSuccessful() {
        getOpenHelper().M().E();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z2) {
        this.useTempTrackingTable = z2;
    }

    public final <R> Object useConnection(boolean z2, kg.e eVar, ag.c cVar) {
        b0 b0Var = this.connectionManager;
        if (b0Var != null) {
            return b0Var.f1570f.F(z2, eVar, cVar);
        }
        kotlin.jvm.internal.m.l("connectionManager");
        throw null;
    }

    public final void internalInitInvalidationTracker(g5.a connection) {
        kotlin.jvm.internal.m.f(connection, "connection");
        j invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        m1 m1Var = invalidationTracker.f1641c;
        m1Var.getClass();
        g5.c cVarJ0 = connection.j0("PRAGMA query_only");
        try {
            cVarJ0.c0();
            boolean zC = cVarJ0.C();
            t5.e(cVarJ0, null);
            if (!zC) {
                sj.f(connection, "PRAGMA temp_store = MEMORY");
                sj.f(connection, "PRAGMA recursive_triggers = 1");
                sj.f(connection, "DROP TABLE IF EXISTS room_table_modification_log");
                if (m1Var.f1694d) {
                    sj.f(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    sj.f(connection, sg.r.V("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                t tVar = m1Var.f1698h;
                ReentrantLock reentrantLock = tVar.f1739a;
                reentrantLock.lock();
                try {
                    tVar.f1742d = true;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            synchronized (invalidationTracker.j) {
                try {
                    p pVar = invalidationTracker.f1647i;
                    if (pVar != null) {
                        Intent intent = invalidationTracker.f1646h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        pVar.a(intent);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                t5.e(cVarJ0, th4);
                throw th5;
            }
        }
    }

    public Cursor query(String query, Object[] objArr) {
        kotlin.jvm.internal.m.f(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().M().K(new com.google.android.gms.internal.p000firebaseauthapi.f(14, query, objArr));
    }

    public <V> V runInTransaction(Callable<V> body) {
        kotlin.jvm.internal.m.f(body, "body");
        return (V) a(new af.y(body, 2));
    }

    public final <T> T getTypeConverter(qg.c klass) {
        kotlin.jvm.internal.m.f(klass, "klass");
        T t10 = (T) this.typeConverters.get(klass);
        kotlin.jvm.internal.m.d(t10, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t10;
    }

    public Cursor query(h5.e query, CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.m.f(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().M().U(query, cancellationSignal);
        }
        return getOpenHelper().M().K(query);
    }

    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    public static /* synthetic */ void getMDatabase$annotations() {
    }
}
