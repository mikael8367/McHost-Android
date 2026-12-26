package cf;

import android.content.Context;
import com.mcdroid.repository.DriveBackupWorker;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DriveBackupWorker f4975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(DriveBackupWorker driveBackupWorker, cg.c cVar) {
        super(cVar);
        this.f4975e = driveBackupWorker;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4974d = obj;
        this.f4976f |= Integer.MIN_VALUE;
        return this.f4975e.doWork(this);
    }
}
