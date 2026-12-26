package a8;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f281c;

    public b(String str, int i4) {
        this.f279a = i4;
        switch (i4) {
            case 1:
                this.f281c = str;
                this.f280b = new AtomicInteger(1);
                break;
            case 2:
                this.f280b = Executors.defaultThreadFactory();
                this.f281c = str;
                break;
            default:
                this.f281c = str;
                this.f280b = new AtomicInteger(1);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f279a) {
            case 0:
                int andIncrement = ((AtomicInteger) this.f280b).getAndIncrement();
                int length = String.valueOf(andIncrement).length();
                String str = this.f281c;
                StringBuilder sb2 = new StringBuilder(a4.a.c(12, length, str));
                sb2.append("AdWorker(");
                sb2.append(str);
                sb2.append(") #");
                sb2.append(andIncrement);
                return new Thread(runnable, sb2.toString());
            case 1:
                int andIncrement2 = ((AtomicInteger) this.f280b).getAndIncrement();
                int length2 = String.valueOf(andIncrement2).length();
                String str2 = this.f281c;
                StringBuilder sb3 = new StringBuilder(a4.a.c(12, length2, str2));
                sb3.append("AdWorker(");
                sb3.append(str2);
                sb3.append(") #");
                sb3.append(andIncrement2);
                return new Thread(runnable, sb3.toString());
            default:
                Thread threadNewThread = ((ThreadFactory) this.f280b).newThread(new c9.a(0, runnable));
                threadNewThread.setName(this.f281c);
                return threadNewThread;
        }
    }
}
