package cf;

import com.mcdroid.service.ServerProcess;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ok extends cg.c {
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ qk E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f4532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ServerProcess f4533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xe.g f4534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4535f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(qk qkVar, cg.c cVar) {
        super(cVar);
        this.E = qkVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return qk.a(this.E, null, false, null, this);
    }
}
