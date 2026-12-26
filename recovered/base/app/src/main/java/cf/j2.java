package cf;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 extends cg.i implements kg.e {
    public final /* synthetic */ File C;
    public final /* synthetic */ v2 D;
    public final /* synthetic */ Mutex E;
    public final /* synthetic */ kotlin.jvm.internal.b0 F;
    public final /* synthetic */ kotlin.jvm.internal.a0 G;
    public final /* synthetic */ kg.h H;
    public final /* synthetic */ long I;
    public final /* synthetic */ Map J;
    public final /* synthetic */ File K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f4019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dh.d f4020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f4021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Set f4022f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(List list, dh.d dVar, Map map, Set set, File file, v2 v2Var, Mutex mutex, kotlin.jvm.internal.b0 b0Var, kotlin.jvm.internal.a0 a0Var, kg.h hVar, long j, Map map2, File file2, ag.c cVar) {
        super(2, cVar);
        this.f4019c = list;
        this.f4020d = dVar;
        this.f4021e = map;
        this.f4022f = set;
        this.C = file;
        this.D = v2Var;
        this.E = mutex;
        this.F = b0Var;
        this.G = a0Var;
        this.H = hVar;
        this.I = j;
        this.J = map2;
        this.K = file2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        j2 j2Var = new j2(this.f4019c, this.f4020d, this.f4021e, this.f4022f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, cVar);
        j2Var.f4018b = obj;
        return j2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ug.c0 c0Var = (ug.c0) this.f4018b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f4017a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        List list = this.f4019c;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = list;
            arrayList.add(ug.e0.g(c0Var, null, new i2(this.f4020d, this.f4021e, (h0) it.next(), this.f4022f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, list2, this.J, this.K, null), 3));
            it = it;
            list = list2;
        }
        this.f4018b = null;
        this.f4017a = 1;
        Object objH = ug.e0.h(arrayList, this);
        return objH == aVar ? aVar : objH;
    }
}
