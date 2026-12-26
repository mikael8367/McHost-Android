package qf;

import com.google.android.gms.internal.p000firebaseauthapi.j7;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cg.i f30542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f30543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f30545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f30546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30547f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(j7 j7Var, cg.c cVar) {
        super(cVar);
        this.f30546e = j7Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30545d = obj;
        this.f30547f |= Integer.MIN_VALUE;
        return this.f30546e.h(null, false, null, this);
    }
}
