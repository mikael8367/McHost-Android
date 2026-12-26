package ef;

import com.android.billingclient.api.Purchase;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends cg.c {
    public int C;
    public long D;
    public /* synthetic */ Object E;
    public final /* synthetic */ z1 F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Purchase f21162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f21163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f21166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21167f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(z1 z1Var, ag.c cVar) {
        super(cVar);
        this.F = z1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return z1.a(this.F, null, this);
    }
}
