package u8;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.a0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import q.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f33339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f33340i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f33342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.consent_sdk.a f33343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f33344d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f33346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f33347g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f33341a = new u(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Messenger f33345e = new Messenger(new n(this, Looper.getMainLooper()));

    public c(Context context) {
        this.f33342b = context;
        this.f33343c = new com.google.android.gms.internal.consent_sdk.a(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a8.b("fcm-rpc-timeout-executor", 2));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f33344d = scheduledThreadPoolExecutor;
    }

    public final void a(Bundle bundle, String str) {
        u uVar = this.f33341a;
        synchronized (uVar) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) uVar.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.setResult(bundle);
                    return;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21);
                sb2.append("Missing callback for ");
                sb2.append(str);
                Log.w("Rpc", sb2.toString());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    public final Task b(Bundle bundle) {
        String string;
        Context context;
        synchronized (c.class) {
            int i4 = f33339h;
            f33339h = i4 + 1;
            string = Integer.toString(i4);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        u uVar = this.f33341a;
        synchronized (uVar) {
            uVar.put(string, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f33343c.m() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.f33342b;
        synchronized (c.class) {
            try {
                if (f33340i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f33340i = PendingIntent.getBroadcast(context2, 0, intent2, o9.e.f28578a);
                }
                intent.putExtra("app", f33340i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        intent.putExtra("kid", a4.a.j(new StringBuilder(String.valueOf(string).length() + 5), "|ID|", string, "|"));
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f33345e);
        if (this.f33346f != null || this.f33347g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f33346f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f33347g.f33352a.send(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f33343c.m() == 2) {
                    context = this.f33342b;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                } else {
                    this.f33342b.startService(intent);
                }
            }
        } else if (this.f33343c.m() == 2) {
            context = this.f33342b;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            this.f33342b.startService(intent);
        }
        taskCompletionSource.getTask().addOnCompleteListener(d.f33348b, new k9.e(15, this, string, this.f33344d.schedule(new a0(taskCompletionSource, 21), 30L, TimeUnit.SECONDS)));
        return taskCompletionSource.getTask();
    }
}
