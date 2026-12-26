package ga;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f22175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fa.e f22176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f22177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, fa.e eVar) {
        super(taskCompletionSource);
        this.f22175b = taskCompletionSource2;
        this.f22176c = eVar;
        this.f22177d = hVar;
    }

    @Override // ga.e
    public final void a() {
        synchronized (this.f22177d.f22186f) {
            try {
                h hVar = this.f22177d;
                TaskCompletionSource taskCompletionSource = this.f22175b;
                hVar.f22185e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new com.google.android.gms.internal.p000firebaseauthapi.f(13, hVar, taskCompletionSource));
                if (this.f22177d.f22190k.getAndIncrement() > 0) {
                    this.f22177d.f22182b.c("Already connected to the service.", new Object[0]);
                }
                h.b(this.f22177d, this.f22176c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
