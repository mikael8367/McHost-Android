package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mb extends kotlin.jvm.internal.a implements kg.e {
    public mb(z6 z6Var) {
        super(2, 0, z6.class, z6Var, "modVersionsByHash", "modVersionsByHash(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z6) this.receiver).f((List) obj, "sha512", (ag.c) obj2);
    }
}
