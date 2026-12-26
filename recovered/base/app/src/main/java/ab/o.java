package ab;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.h0;
import com.google.android.gms.internal.p000firebaseauthapi.w0;
import com.google.android.gms.internal.p000firebaseauthapi.y2;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y2 f365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f366d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Task f367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f368b;

    static {
        Object[] objArr = {"firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp"};
        w0 w0Var = h0.f16465b;
        for (int i4 = 0; i4 < 8; i4++) {
            if (objArr[i4] == null) {
                throw new NullPointerException(l.c.e(i4, "at index "));
            }
        }
        f365c = new y2(objArr, 8);
        o oVar = new o();
        oVar.f368b = 0L;
        f366d = oVar;
    }

    public static void a(Context context, Status status) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putInt("statusCode", status.f5938a);
        editorEdit.putString("statusMessage", status.f5939b);
        editorEdit.putLong("timestamp", System.currentTimeMillis());
        editorEdit.commit();
    }

    public static void b(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        y2 y2Var = f365c;
        int i4 = y2Var.f16970d;
        int i10 = 0;
        while (i10 < i4) {
            Object obj = y2Var.get(i10);
            i10++;
            editorEdit.remove((String) obj);
        }
        editorEdit.commit();
    }
}
