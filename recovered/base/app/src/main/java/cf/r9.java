package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r9 extends kotlin.jvm.internal.k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f4755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa f4757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(List list, String str, wa waVar, int i4) {
        super(2, kotlin.jvm.internal.l.class, "resolveDependency", "invokeSuspend$resolveDependency(Ljava/util/List;Ljava/lang/String;Lcom/mcdroid/repository/ModrinthPluginRepository;Lcom/mcdroid/repository/PluginDependency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f4754a = i4;
        switch (i4) {
            case 1:
                this.f4755b = list;
                this.f4756c = str;
                this.f4757d = waVar;
                super(2, kotlin.jvm.internal.l.class, "resolveDependency", "invokeSuspend$resolveDependency(Ljava/util/List;Ljava/lang/String;Lcom/mcdroid/repository/ModrinthPluginRepository;Lcom/mcdroid/repository/PluginDependency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                break;
            default:
                this.f4755b = list;
                this.f4756c = str;
                this.f4757d = waVar;
                break;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4754a) {
            case 0:
                String str = this.f4756c;
                wa waVar = this.f4757d;
                return t9.j(this.f4755b, str, waVar, (zd) obj, (ag.c) obj2);
            default:
                String str2 = this.f4756c;
                wa waVar2 = this.f4757d;
                return t9.j(this.f4755b, str2, waVar2, (zd) obj, (ag.c) obj2);
        }
    }
}
